package com.example.mygoal.data.repository

import com.example.mygoal.alarm.AlarmScheduler
import com.example.mygoal.data.db.AppDatabase
import com.example.mygoal.data.entity.ReminderEntity
import kotlinx.coroutines.flow.Flow

class ReminderRepository(
    db: AppDatabase,
    private val scheduler: AlarmScheduler,
) {
    private val dao = db.reminderDao()
    private val roadmapDao = db.roadmapDao()

    val reminders: Flow<List<ReminderEntity>> = dao.observeAll()

    suspend fun get(id: Long): ReminderEntity? = dao.get(id)

    /** Inserts or updates the reminder and (re)schedules or cancels its alarm accordingly. */
    suspend fun save(reminder: ReminderEntity): Long {
        val id = if (reminder.id == 0L) {
            dao.insert(reminder)
        } else {
            dao.update(reminder)
            reminder.id
        }
        val saved = reminder.copy(id = id)
        if (saved.enabled && saved.triggerAt > System.currentTimeMillis()) {
            scheduler.schedule(saved)
        } else {
            scheduler.cancel(id)
        }
        return id
    }

    suspend fun setEnabled(id: Long, enabled: Boolean) {
        val reminder = dao.get(id) ?: return
        save(reminder.copy(enabled = enabled))
    }

    suspend fun delete(id: Long) {
        scheduler.cancel(id)
        dao.delete(id)
    }

    /** Called after the alarm fires so the UI shows it as done. */
    suspend fun markFired(id: Long) = dao.setEnabled(id, false)

    /** Alarms are cleared on reboot; put back every enabled, still-upcoming reminder. */
    suspend fun rescheduleAll() {
        dao.getUpcomingEnabled(System.currentTimeMillis()).forEach(scheduler::schedule)
    }

    /** Title of the phase/topic/subtopic a reminder points to, if any. */
    suspend fun targetTitle(reminder: ReminderEntity): String? = when {
        reminder.subtopicId != null -> roadmapDao.getSubtopic(reminder.subtopicId)?.title
        reminder.topicId != null -> roadmapDao.getTopic(reminder.topicId)?.title
        reminder.phaseId != null -> roadmapDao.getPhase(reminder.phaseId)?.title
        else -> null
    }
}
