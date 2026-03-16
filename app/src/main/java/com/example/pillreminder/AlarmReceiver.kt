package com.example.pillreminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        // Когда срабатывает будильник, показываем уведомление
        NotificationHelper.showReminderNotification(context)
    }
}