package com.example.mygoal

import android.app.Application
import android.content.Context
import com.example.mygoal.alarm.AlarmScheduler
import com.example.mygoal.alarm.NotificationHelper
import com.example.mygoal.data.db.AppDatabase
import com.example.mygoal.data.repository.ReminderRepository
import com.example.mygoal.data.repository.RoadmapRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

class MyGoalApp : Application() {
    val container: AppContainer by lazy { AppContainer(this) }

    override fun onCreate() {
        super.onCreate()
        NotificationHelper.createChannel(this)
    }
}

/** Minimal manual dependency injection: one instance of each dependency per process. */
class AppContainer(context: Context) {
    /** Outlives screens; used for saves that must finish (e.g. notes on exit) and receivers. */
    val appScope: CoroutineScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private val database: AppDatabase = AppDatabase.build(context)
    val alarmScheduler = AlarmScheduler(context.applicationContext)
    val roadmapRepository = RoadmapRepository(database, alarmScheduler)
    val reminderRepository = ReminderRepository(database, alarmScheduler)
}
