package com.example.mygoal.model

import androidx.compose.runtime.Immutable

/** Points at one item in the roadmap: used for actions, notes, and reminder targets. */
sealed interface ItemRef {
    val id: Long

    data class Phase(override val id: Long) : ItemRef
    data class Topic(override val id: Long) : ItemRef
    data class Subtopic(override val id: Long) : ItemRef
}

@Immutable
data class SubtopicUi(
    val id: Long,
    val topicId: Long,
    val title: String,
    val note: String,
    val done: Boolean,
    val hasReminder: Boolean,
)

@Immutable
data class TopicUi(
    val id: Long,
    val phaseId: Long,
    val title: String,
    val note: String,
    val done: Boolean,
    val subtopics: List<SubtopicUi>,
    val hasReminder: Boolean,
) {
    val completedSubtopics: Int = subtopics.count { it.done }
}

@Immutable
data class PhaseUi(
    val id: Long,
    val title: String,
    val note: String,
    val topics: List<TopicUi>,
    /** Leaf items done: subtopics, or the topic itself when it has none. */
    val completed: Int,
    val total: Int,
    val hasReminder: Boolean,
) {
    val progress: Float get() = if (total == 0) 0f else completed.toFloat() / total
}

@Immutable
data class ReminderUi(
    val id: Long,
    val label: String,
    val triggerAt: Long,
    val enabled: Boolean,
    val target: ItemRef?,
    val targetTitle: String?,
    /** Enabled and still in the future. */
    val isUpcoming: Boolean,
)
