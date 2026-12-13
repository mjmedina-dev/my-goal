package com.example.mygoal.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.mygoal.data.entity.PhaseEntity
import com.example.mygoal.data.entity.PhaseWithTopics
import com.example.mygoal.data.entity.SubtopicEntity
import com.example.mygoal.data.entity.TopicEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RoadmapDao {

    @Transaction
    @Query("SELECT * FROM phases ORDER BY position")
    fun observeRoadmap(): Flow<List<PhaseWithTopics>>

    // --- Phases ---
    @Query("SELECT * FROM phases ORDER BY position")
    suspend fun getPhases(): List<PhaseEntity>

    @Query("SELECT * FROM phases WHERE id = :id")
    suspend fun getPhase(id: Long): PhaseEntity?

    @Query("SELECT COALESCE(MAX(position), -1) FROM phases")
    suspend fun maxPhasePosition(): Int

    @Insert
    suspend fun insertPhase(phase: PhaseEntity): Long

    @Update
    suspend fun updatePhases(phases: List<PhaseEntity>)

    @Query("UPDATE phases SET title = :title WHERE id = :id")
    suspend fun renamePhase(id: Long, title: String)

    @Query("UPDATE phases SET note = :note WHERE id = :id")
    suspend fun updatePhaseNote(id: Long, note: String)

    @Query("DELETE FROM phases WHERE id = :id")
    suspend fun deletePhase(id: Long)

    // --- Topics ---
    @Query("SELECT * FROM topics WHERE id = :id")
    suspend fun getTopic(id: Long): TopicEntity?

    @Query("SELECT * FROM topics WHERE phaseId = :phaseId ORDER BY position")
    suspend fun getTopics(phaseId: Long): List<TopicEntity>

    @Query("SELECT COALESCE(MAX(position), -1) FROM topics WHERE phaseId = :phaseId")
    suspend fun maxTopicPosition(phaseId: Long): Int

    @Insert
    suspend fun insertTopic(topic: TopicEntity): Long

    @Update
    suspend fun updateTopics(topics: List<TopicEntity>)

    @Query("UPDATE topics SET title = :title WHERE id = :id")
    suspend fun renameTopic(id: Long, title: String)

    @Query("UPDATE topics SET note = :note WHERE id = :id")
    suspend fun updateTopicNote(id: Long, note: String)

    @Query("UPDATE topics SET done = :done WHERE id = :id")
    suspend fun setTopicDone(id: Long, done: Boolean)

    @Query("DELETE FROM topics WHERE id = :id")
    suspend fun deleteTopic(id: Long)

    // --- Subtopics ---
    @Query("SELECT * FROM subtopics WHERE id = :id")
    suspend fun getSubtopic(id: Long): SubtopicEntity?

    @Query("SELECT * FROM subtopics WHERE topicId = :topicId ORDER BY position")
    suspend fun getSubtopics(topicId: Long): List<SubtopicEntity>

    @Query("SELECT COALESCE(MAX(position), -1) FROM subtopics WHERE topicId = :topicId")
    suspend fun maxSubtopicPosition(topicId: Long): Int

    @Query("SELECT COUNT(*) FROM subtopics WHERE topicId = :topicId")
    suspend fun countSubtopics(topicId: Long): Int

    @Query("SELECT COUNT(*) FROM subtopics WHERE topicId = :topicId AND done = 0")
    suspend fun countOpenSubtopics(topicId: Long): Int

    @Insert
    suspend fun insertSubtopic(subtopic: SubtopicEntity): Long

    @Insert
    suspend fun insertSubtopics(subtopics: List<SubtopicEntity>)

    @Update
    suspend fun updateSubtopics(subtopics: List<SubtopicEntity>)

    @Query("UPDATE subtopics SET title = :title WHERE id = :id")
    suspend fun renameSubtopic(id: Long, title: String)

    @Query("UPDATE subtopics SET note = :note WHERE id = :id")
    suspend fun updateSubtopicNote(id: Long, note: String)

    @Query("UPDATE subtopics SET done = :done WHERE id = :id")
    suspend fun setSubtopicDone(id: Long, done: Boolean)

    @Query("UPDATE subtopics SET done = :done WHERE topicId = :topicId")
    suspend fun setAllSubtopicsDone(topicId: Long, done: Boolean)

    @Query("DELETE FROM subtopics WHERE id = :id")
    suspend fun deleteSubtopic(id: Long)
}
