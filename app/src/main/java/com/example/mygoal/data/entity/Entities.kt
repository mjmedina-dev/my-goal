package com.example.mygoal.data.entity

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.Relation

/** A learning phase (one page in the horizontal pager). [note] is the phase-wide scratchpad. */
@Entity(tableName = "phases")
data class PhaseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val position: Int,
    val note: String = "",
)

@Entity(
    tableName = "topics",
    foreignKeys = [
        ForeignKey(
            entity = PhaseEntity::class,
            parentColumns = ["id"],
            childColumns = ["phaseId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("phaseId")],
)
data class TopicEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val phaseId: Long,
    val title: String,
    val position: Int,
    val done: Boolean = false,
    val note: String = "",
)

@Entity(
    tableName = "subtopics",
    foreignKeys = [
        ForeignKey(
            entity = TopicEntity::class,
            parentColumns = ["id"],
            childColumns = ["topicId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("topicId")],
)
data class SubtopicEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val topicId: Long,
    val title: String,
    val position: Int,
    val done: Boolean = false,
    val note: String = "",
)

/**
 * A scheduled reminder. At most one of [phaseId], [topicId], [subtopicId] is set (or none for a
 * free-standing reminder). Deleting the linked item cascades to its reminders; the repository
 * cancels the matching alarms first.
 */
@Entity(
    tableName = "reminders",
    foreignKeys = [
        ForeignKey(
            entity = PhaseEntity::class,
            parentColumns = ["id"],
            childColumns = ["phaseId"],
            onDelete = ForeignKey.CASCADE,
        ),
        ForeignKey(
            entity = TopicEntity::class,
            parentColumns = ["id"],
            childColumns = ["topicId"],
            onDelete = ForeignKey.CASCADE,
        ),
        ForeignKey(
            entity = SubtopicEntity::class,
            parentColumns = ["id"],
            childColumns = ["subtopicId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("phaseId"), Index("topicId"), Index("subtopicId")],
)
data class ReminderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val label: String,
    val triggerAt: Long,
    val enabled: Boolean = true,
    val phaseId: Long? = null,
    val topicId: Long? = null,
    val subtopicId: Long? = null,
)

data class TopicWithSubtopics(
    @Embedded val topic: TopicEntity,
    @Relation(parentColumn = "id", entityColumn = "topicId")
    val subtopics: List<SubtopicEntity>,
)

data class PhaseWithTopics(
    @Embedded val phase: PhaseEntity,
    @Relation(entity = TopicEntity::class, parentColumn = "id", entityColumn = "phaseId")
    val topics: List<TopicWithSubtopics>,
)
