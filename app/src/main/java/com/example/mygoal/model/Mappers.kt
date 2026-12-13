package com.example.mygoal.model

import com.example.mygoal.data.entity.PhaseWithTopics
import com.example.mygoal.data.entity.ReminderEntity

data class MappedRoadmap(val phases: List<PhaseUi>, val reminders: List<ReminderUi>)

fun ReminderEntity.targetRef(): ItemRef? = when {
    subtopicId != null -> ItemRef.Subtopic(subtopicId)
    topicId != null -> ItemRef.Topic(topicId)
    phaseId != null -> ItemRef.Phase(phaseId)
    else -> null
}

/** Builds sorted, display-ready models and progress counts. Runs off the main thread. */
fun mapRoadmap(phases: List<PhaseWithTopics>, reminders: List<ReminderEntity>, now: Long): MappedRoadmap {
    val upcoming = reminders.filter { it.enabled && it.triggerAt > now }
    val phaseAlarms = upcoming.mapNotNullTo(HashSet()) { it.phaseId }
    val topicAlarms = upcoming.mapNotNullTo(HashSet()) { it.topicId }
    val subtopicAlarms = upcoming.mapNotNullTo(HashSet()) { it.subtopicId }
    val titles = HashMap<ItemRef, String>()

    val phaseUi = phases.map { pw ->
        val phase = pw.phase
        titles[ItemRef.Phase(phase.id)] = phase.title
        var completed = 0
        var total = 0
        val topics = pw.topics.sortedBy { it.topic.position }.map { tw ->
            val topic = tw.topic
            titles[ItemRef.Topic(topic.id)] = topic.title
            val subtopics = tw.subtopics.sortedBy { it.position }.map { s ->
                titles[ItemRef.Subtopic(s.id)] = s.title
                SubtopicUi(
                    id = s.id,
                    topicId = s.topicId,
                    title = s.title,
                    note = s.note,
                    done = s.done,
                    hasReminder = s.id in subtopicAlarms,
                )
            }
            if (subtopics.isEmpty()) {
                total += 1
                if (topic.done) completed += 1
            } else {
                total += subtopics.size
                completed += subtopics.count { it.done }
            }
            TopicUi(
                id = topic.id,
                phaseId = topic.phaseId,
                title = topic.title,
                note = topic.note,
                done = topic.done,
                subtopics = subtopics,
                hasReminder = topic.id in topicAlarms,
            )
        }
        PhaseUi(
            id = phase.id,
            title = phase.title,
            note = phase.note,
            topics = topics,
            completed = completed,
            total = total,
            hasReminder = phase.id in phaseAlarms,
        )
    }

    val reminderUi = reminders.map { r ->
        val target = r.targetRef()
        ReminderUi(
            id = r.id,
            label = r.label,
            triggerAt = r.triggerAt,
            enabled = r.enabled,
            target = target,
            targetTitle = target?.let(titles::get),
            isUpcoming = r.enabled && r.triggerAt > now,
        )
    }
    return MappedRoadmap(phaseUi, reminderUi)
}

// ---- Lookups used by the screen to resolve overlays ----

fun List<PhaseUi>.titleOf(ref: ItemRef): String? = when (ref) {
    is ItemRef.Phase -> firstOrNull { it.id == ref.id }?.title
    is ItemRef.Topic -> topicById(ref.id)?.title
    is ItemRef.Subtopic -> subtopicById(ref.id)?.title
}

fun List<PhaseUi>.noteOf(ref: ItemRef): String? = when (ref) {
    is ItemRef.Phase -> firstOrNull { it.id == ref.id }?.note
    is ItemRef.Topic -> topicById(ref.id)?.note
    is ItemRef.Subtopic -> subtopicById(ref.id)?.note
}

/** (canMoveBack, canMoveForward) within the item's own list. */
fun List<PhaseUi>.moveAvailability(ref: ItemRef): Pair<Boolean, Boolean> {
    val (index, count) = when (ref) {
        is ItemRef.Phase -> indexOfFirst { it.id == ref.id } to size
        is ItemRef.Topic -> {
            val siblings = firstOrNull { p -> p.topics.any { it.id == ref.id } }?.topics.orEmpty()
            siblings.indexOfFirst { it.id == ref.id } to siblings.size
        }
        is ItemRef.Subtopic -> {
            val siblings = asSequence().flatMap { it.topics }
                .firstOrNull { t -> t.subtopics.any { it.id == ref.id } }?.subtopics.orEmpty()
            siblings.indexOfFirst { it.id == ref.id } to siblings.size
        }
    }
    return (index > 0) to (index in 0 until count - 1)
}

private fun List<PhaseUi>.topicById(id: Long): TopicUi? =
    asSequence().flatMap { it.topics }.firstOrNull { it.id == id }

private fun List<PhaseUi>.subtopicById(id: Long): SubtopicUi? =
    asSequence().flatMap { it.topics }.flatMap { it.subtopics }.firstOrNull { it.id == id }
