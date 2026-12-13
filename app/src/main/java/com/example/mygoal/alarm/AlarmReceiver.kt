package com.example.mygoal.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.mygoal.MyGoalApp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/** Fires when a reminder's alarm goes off and posts the notification. */
class AlarmReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != ACTION_FIRE) return
        val reminderId = intent.getLongExtra(EXTRA_REMINDER_ID, -1L)
        if (reminderId < 0) return

        val container = (context.applicationContext as MyGoalApp).container
        val pending = goAsync()
        container.appScope.launch(Dispatchers.IO) {
            try {
                val repository = container.reminderRepository
                // The DB is the source of truth: skip if the reminder was deleted or switched off.
                val reminder = repository.get(reminderId)
                if (reminder != null && reminder.enabled) {
                    val target = repository.targetTitle(reminder)
                    val title = reminder.label.ifBlank { if (target != null) "Time to study" else "Study reminder" }
                    val text = target?.let { "Up next: $it" } ?: "Time for your study session."
                    NotificationHelper.showReminder(context, reminderId, title, text)
                    repository.markFired(reminderId)
                }
            } finally {
                pending.finish()
            }
        }
    }

    companion object {
        const val ACTION_FIRE = "com.example.mygoal.action.FIRE_REMINDER"
        const val EXTRA_REMINDER_ID = "reminder_id"
    }
}
