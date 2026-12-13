package com.example.mygoal.data.repository

import androidx.room.withTransaction
import com.example.mygoal.alarm.AlarmScheduler
import com.example.mygoal.data.db.AppDatabase
import com.example.mygoal.data.entity.PhaseEntity
import com.example.mygoal.data.entity.PhaseWithTopics
import com.example.mygoal.data.entity.ReminderEntity
import com.example.mygoal.data.entity.SubtopicEntity
import com.example.mygoal.data.entity.TopicEntity
import com.example.mygoal.data.seed.SampleRoadmap
import kotlinx.coroutines.flow.Flow

/** Snapshot of a deleted item so it can be restored with "Undo". */
sealed interface DeletedItem {
    val title: String
    val reminders: List<ReminderEntity>

    data class Topic(
        val topic: TopicEntity,
        val subtopics: List<SubtopicEntity>,
        override val reminders: List<ReminderEntity>,
    ) : DeletedItem {
        override val title: String get() = topic.title
    }

    data class Subtopic(
        val subtopic: SubtopicEntity,
        override val reminders: List<ReminderEntity>,
    ) : DeletedItem {
        override val title: String get() = subtopic.title
    }
}

class RoadmapRepository(
    private val db: AppDatabase,
    private val scheduler: AlarmScheduler,
) {
    private val dao = db.roadmapDao()
    private val reminderDao = db.reminderDao()

    val roadmap: Flow<List<PhaseWithTopics>> = dao.observeRoadmap()

    // ---------------------------------------------------------------- Phases

    suspend fun addPhase(title: String): Long = db.withTransaction {
        dao.insertPhase(PhaseEntity(title = title, position = dao.maxPhasePosition() + 1))
    }

    suspend fun renamePhase(id: Long, title: String) = dao.renamePhase(id, title)

    suspend fun updatePhaseNote(id: Long, note: String) = dao.updatePhaseNote(id, note)

    suspend fun deletePhase(id: Long) {
        db.withTransaction {
            reminderDao.getForPhase(id).forEach { scheduler.cancel(it.id) }
            dao.deletePhase(id)
        }
    }

    suspend fun movePhase(id: Long, delta: Int) {
        db.withTransaction {
            val reordered = dao.getPhases().moved(delta) { it.id == id } ?: return@withTransaction
            dao.updatePhases(reordered.mapIndexed { index, phase -> phase.copy(position = index) })
        }
    }

    // ---------------------------------------------------------------- Topics

    suspend fun addTopic(phaseId: Long, title: String): Long = db.withTransaction {
        dao.insertTopic(
            TopicEntity(phaseId = phaseId, title = title, position = dao.maxTopicPosition(phaseId) + 1),
        )
    }

    suspend fun renameTopic(id: Long, title: String) = dao.renameTopic(id, title)

    suspend fun updateTopicNote(id: Long, note: String) = dao.updateTopicNote(id, note)

    /** Checking a topic checks (or unchecks) all of its subtopics too. */
    suspend fun setTopicDone(id: Long, done: Boolean) {
        db.withTransaction {
            dao.setTopicDone(id, done)
            dao.setAllSubtopicsDone(id, done)
        }
    }

    suspend fun moveTopic(id: Long, delta: Int) {
        db.withTransaction {
            val topic = dao.getTopic(id) ?: return@withTransaction
            val reordered = dao.getTopics(topic.phaseId).moved(delta) { it.id == id }
                ?: return@withTransaction
            dao.updateTopics(reordered.mapIndexed { index, t -> t.copy(position = index) })
        }
    }

    suspend fun deleteTopic(id: Long): DeletedItem? = db.withTransaction {
        val topic = dao.getTopic(id) ?: return@withTransaction null
        val subtopics = dao.getSubtopics(id)
        val reminders = reminderDao.getForTopic(id)
        reminders.forEach { scheduler.cancel(it.id) }
        dao.deleteTopic(id)
        DeletedItem.Topic(topic, subtopics, reminders)
    }

    // ------------------------------------------------------------- Subtopics

    suspend fun addSubtopic(topicId: Long, title: String): Long = db.withTransaction {
        val id = dao.insertSubtopic(
            SubtopicEntity(topicId = topicId, title = title, position = dao.maxSubtopicPosition(topicId) + 1),
        )
        // A new open subtopic means the parent topic is no longer complete.
        dao.setTopicDone(topicId, false)
        id
    }

    suspend fun renameSubtopic(id: Long, title: String) = dao.renameSubtopic(id, title)

    suspend fun updateSubtopicNote(id: Long, note: String) = dao.updateSubtopicNote(id, note)

    /** Toggling a subtopic keeps its parent's checkbox in sync (done = every subtopic done). */
    suspend fun setSubtopicDone(id: Long, done: Boolean) {
        db.withTransaction {
            val subtopic = dao.getSubtopic(id) ?: return@withTransaction
            dao.setSubtopicDone(id, done)
            syncTopicWithSubtopics(subtopic.topicId)
        }
    }

    suspend fun moveSubtopic(id: Long, delta: Int) {
        db.withTransaction {
            val subtopic = dao.getSubtopic(id) ?: return@withTransaction
            val reordered = dao.getSubtopics(subtopic.topicId).moved(delta) { it.id == id }
                ?: return@withTransaction
            dao.updateSubtopics(reordered.mapIndexed { index, s -> s.copy(position = index) })
        }
    }

    suspend fun deleteSubtopic(id: Long): DeletedItem? = db.withTransaction {
        val subtopic = dao.getSubtopic(id) ?: return@withTransaction null
        val reminders = reminderDao.getForSubtopic(id)
        reminders.forEach { scheduler.cancel(it.id) }
        dao.deleteSubtopic(id)
        syncTopicWithSubtopics(subtopic.topicId)
        DeletedItem.Subtopic(subtopic, reminders)
    }

    // ---------------------------------------------------------------- Shared

    suspend fun restore(item: DeletedItem) {
        db.withTransaction {
            when (item) {
                is DeletedItem.Topic -> {
                    dao.insertTopic(item.topic)
                    dao.insertSubtopics(item.subtopics)
                }
                is DeletedItem.Subtopic -> {
                    dao.insertSubtopic(item.subtopic)
                    syncTopicWithSubtopics(item.subtopic.topicId)
                }
            }
            reminderDao.insertAll(item.reminders)
        }
        val now = System.currentTimeMillis()
        item.reminders.filter { it.enabled && it.triggerAt > now }.forEach(scheduler::schedule)
    }

    suspend fun loadSampleRoadmap() {
        db.withTransaction {
            var position = dao.maxPhasePosition() + 1
            SampleRoadmap.phases.forEach { seed ->
                val phaseId = dao.insertPhase(
                    PhaseEntity(title = seed.title, position = position++, note = seed.note),
                )
                seed.topics.forEachIndexed { topicIndex, topicSeed ->
                    val topicId = dao.insertTopic(
                        TopicEntity(
                            phaseId = phaseId,
                            title = topicSeed.title,
                            position = topicIndex,
                            note = topicSeed.note,
                        ),
                    )
                    dao.insertSubtopics(
                        topicSeed.subtopics.mapIndexed { index, title ->
                            SubtopicEntity(topicId = topicId, title = title, position = index)
                        },
                    )
                }
            }
        }
    }

    private suspend fun syncTopicWithSubtopics(topicId: Long) {
        if (dao.countSubtopics(topicId) > 0) {
            dao.setTopicDone(topicId, dao.countOpenSubtopics(topicId) == 0)
        }
    }
}

/** Returns a copy with the matching element moved by [delta], or null if the move is impossible. */
private inline fun <T> List<T>.moved(delta: Int, predicate: (T) -> Boolean): List<T>? {
    val from = indexOfFirst(predicate)
    val to = from + delta
    if (from < 0 || to !in indices) return null
    return toMutableList().apply { add(to, removeAt(from)) }
}
