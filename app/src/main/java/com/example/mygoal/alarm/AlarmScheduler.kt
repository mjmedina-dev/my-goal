package com.example.mygoal.alarm

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.net.toUri
import com.example.mygoal.data.entity.ReminderEntity

/**
 * Schedules one alarm per reminder. Uses exact, idle-safe alarms when the user allows them
 * (Android 12+ asks for "Alarms & reminders" access) and falls back to inexact idle-safe alarms
 * otherwise, so reminders still fire — just possibly a few minutes late.
 */
class AlarmScheduler(private val context: Context) {

    private val alarmManager: AlarmManager = context.getSystemService(AlarmManager::class.java)

    fun canScheduleExactAlarms(): Boolean =
        Build.VERSION.SDK_INT < Build.VERSION_CODES.S || alarmManager.canScheduleExactAlarms()

    fun schedule(reminder: ReminderEntity) {
        val pendingIntent = pendingIntent(reminder.id, create = true) ?: return
        try {
            if (canScheduleExactAlarms()) {
                alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, reminder.triggerAt, pendingIntent)
            } else {
                alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, reminder.triggerAt, pendingIntent)
            }
        } catch (_: SecurityException) {
            // Exact-alarm access was revoked between the check and the call.
            alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, reminder.triggerAt, pendingIntent)
        }
    }

    fun cancel(reminderId: Long) {
        pendingIntent(reminderId, create = false)?.let {
            alarmManager.cancel(it)
            it.cancel()
        }
    }

    private fun pendingIntent(reminderId: Long, create: Boolean): PendingIntent? {
        val intent = Intent(context, AlarmReceiver::class.java).apply {
            action = AlarmReceiver.ACTION_FIRE
            // A unique data URI keeps each reminder's PendingIntent distinct.
            data = "mygoal://reminder/$reminderId".toUri()
            putExtra(AlarmReceiver.EXTRA_REMINDER_ID, reminderId)
        }
        val flags = PendingIntent.FLAG_IMMUTABLE or
            if (create) PendingIntent.FLAG_UPDATE_CURRENT else PendingIntent.FLAG_NO_CREATE
        return PendingIntent.getBroadcast(context, reminderId.toInt(), intent, flags)
    }
}
