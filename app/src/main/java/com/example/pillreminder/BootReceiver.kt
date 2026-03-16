package com.example.pillreminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action == Intent.ACTION_BOOT_COMPLETED) {
            // Проверяем было ли напоминание включено до перезагрузки
            if (ReminderManager.isReminderEnabled(context)) {
                // Если да, переустанавливаем его
                ReminderManager.scheduleReminder(context)
            }
        }
    }
}