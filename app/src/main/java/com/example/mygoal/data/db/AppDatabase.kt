package com.example.mygoal.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.mygoal.data.dao.ReminderDao
import com.example.mygoal.data.dao.RoadmapDao
import com.example.mygoal.data.entity.PhaseEntity
import com.example.mygoal.data.entity.ReminderEntity
import com.example.mygoal.data.entity.SubtopicEntity
import com.example.mygoal.data.entity.TopicEntity

@Database(
    entities = [
        PhaseEntity::class,
        TopicEntity::class,
        SubtopicEntity::class,
        ReminderEntity::class,
    ],
    version = 1,
    exportSchema = false,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun roadmapDao(): RoadmapDao
    abstract fun reminderDao(): ReminderDao

    companion object {
        fun build(context: Context): AppDatabase =
            Room.databaseBuilder(context.applicationContext, AppDatabase::class.java, "mygoal.db")
                .build()
    }
}
