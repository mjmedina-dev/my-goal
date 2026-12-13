package com.example.mygoal.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.mygoal.data.entity.ReminderEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ReminderDao {

    @Query("SELECT * FROM reminders ORDER BY triggerAt")
    fun observeAll(): Flow<List<ReminderEntity>>

    @Query("SELECT * FROM reminders WHERE id = :id")
    suspend fun get(id: Long): ReminderEntity?

    @Query("SELECT * FROM reminders WHERE enabled = 1 AND triggerAt > :now")
    suspend fun getUpcomingEnabled(now: Long): List<ReminderEntity>

    /** Reminders attached to a phase or to anything inside it. */
    @Query(
        """
        SELECT * FROM reminders
        WHERE phaseId = :phaseId
           OR topicId IN (SELECT id FROM topics WHERE phaseId = :phaseId)
           OR subtopicId IN (
               SELECT s.id FROM subtopics s JOIN topics t ON s.topicId = t.id
               WHERE t.phaseId = :phaseId
           )
        """,
    )
    suspend fun getForPhase(phaseId: Long): List<ReminderEntity>

    /** Reminders attached to a topic or to any of its subtopics. */
    @Query(
        """
        SELECT * FROM reminders
        WHERE topicId = :topicId
           OR subtopicId IN (SELECT id FROM subtopics WHERE topicId = :topicId)
        """,
    )
    suspend fun getForTopic(topicId: Long): List<ReminderEntity>

    @Query("SELECT * FROM reminders WHERE subtopicId = :subtopicId")
    suspend fun getForSubtopic(subtopicId: Long): List<ReminderEntity>

    @Insert
    suspend fun insert(reminder: ReminderEntity): Long

    @Insert
    suspend fun insertAll(reminders: List<ReminderEntity>)

    @Update
    suspend fun update(reminder: ReminderEntity)

    @Query("UPDATE reminders SET enabled = :enabled WHERE id = :id")
    suspend fun setEnabled(id: Long, enabled: Boolean)

    @Query("DELETE FROM reminders WHERE id = :id")
    suspend fun delete(id: Long)
}
