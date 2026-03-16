package com.example.pillreminder

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.*

class ReminderViewModel(application: Application) : AndroidViewModel(application) {
    private val context = application.applicationContext

    // Состояние UI
    private val _isEnabled = MutableStateFlow(false)
    val isEnabled: StateFlow<Boolean> = _isEnabled.asStateFlow()

    private val _nextReminderText = MutableStateFlow("Нажмите, чтобы включить")
    val nextReminderText: StateFlow<String> = _nextReminderText.asStateFlow()

    private val _buttonText = MutableStateFlow("Включить напоминание в 20:00")
    val buttonText: StateFlow<String> = _buttonText.asStateFlow()

    init {

        updateStateFromPrefs()
    }

    private fun updateStateFromPrefs() {
        val isEnabled = ReminderManager.isReminderEnabled(context)
        _isEnabled.value = isEnabled
        updateUITexts()
    }

    private fun updateUITexts() {
        if (_isEnabled.value) {
            val nextTime = ReminderManager.getNextReminderTime(context)
            if (nextTime != -1L) {
                val calendar = Calendar.getInstance().apply { timeInMillis = nextTime }
                val today = Calendar.getInstance()
                val dayText = if (calendar.get(Calendar.DAY_OF_YEAR) == today.get(Calendar.DAY_OF_YEAR)) {
                    "сегодня"
                } else {
                    "завтра"
                }
                val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
                _nextReminderText.value = "Следующее напоминание: $dayText в ${timeFormat.format(calendar.time)}"
            } else {
                _nextReminderText.value = "Ошибка получения времени"
            }
            _buttonText.value = "Выключить напоминание"
        } else {
            _nextReminderText.value = "Напоминание выключено"
            _buttonText.value = "Включить напоминание в 20:00"
        }
    }

    fun onToggleReminder() {
        if (_isEnabled.value) {
            // Выключаем
            ReminderManager.cancelReminder(context)
        } else {
            // Включаем
            ReminderManager.scheduleReminder(context)
        }
        // Обновляем состояние
        _isEnabled.value = !_isEnabled.value
        updateUITexts()
    }
}