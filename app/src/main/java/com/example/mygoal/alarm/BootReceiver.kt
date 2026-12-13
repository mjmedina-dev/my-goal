package com.example.mygoal.alarm

import android.app.AlarmManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.mygoal.MyGoalApp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * Re-registers alarms after a reboot or app update (the system clears them), and when the user
 * grants exact-alarm access so existing reminders switch to exact timing.
 */
class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            Intent.ACTION_BOOT_COMPLETED,
            Intent.ACTION_MY_PACKAGE_REPLACED,
            AlarmManager.ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED -> Unit
            else -> return
        }
        val container = (context.applicationContext as MyGoalApp).container
        val pending = goAsync()
        container.appScope.launch(Dispatchers.IO) {
            try {
                container.reminderRepository.rescheduleAll()
            } finally {
                pending.finish()
            }
        }
    }
}
