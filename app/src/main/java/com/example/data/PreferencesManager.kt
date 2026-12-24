package com.example.data

import android.content.Context

class PreferencesManager(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(
        "listening_flashcard_prefs",
        Context.MODE_PRIVATE
    )

    var speechRate: Float
        get() = prefs.getFloat(KEY_SPEECH_RATE, 1.0f)
        set(value) = prefs.edit().putFloat(KEY_SPEECH_RATE, value).apply()

    var isMuted: Boolean
        get() = prefs.getBoolean(KEY_MUTED, false)
        set(value) = prefs.edit().putBoolean(KEY_MUTED, value).apply()

    var listenFirstMode: Boolean
        get() = prefs.getBoolean(KEY_LISTEN_FIRST, true)
        set(value) = prefs.edit().putBoolean(KEY_LISTEN_FIRST, value).apply()

    var selectedThemeId: String
        get() = prefs.getString(KEY_THEME, ThemeSelection.CAMPUR.id) ?: ThemeSelection.CAMPUR.id
        set(value) = prefs.edit().putString(KEY_THEME, value).apply()

    var selectedLevelId: String
        get() = prefs.getString(KEY_LEVEL, DifficultyLevel.MUDAH.id) ?: DifficultyLevel.MUDAH.id
        set(value) = prefs.edit().putString(KEY_LEVEL, value).apply()

    var selectedSessionCount: Int
        get() = prefs.getInt(KEY_SESSION_COUNT, SessionLength.FIVE.count)
        set(value) = prefs.edit().putInt(KEY_SESSION_COUNT, value).apply()

    companion object {
        private const val KEY_SPEECH_RATE = "speech_rate"
        private const val KEY_MUTED = "is_muted"
        private const val KEY_LISTEN_FIRST = "listen_first_mode"
        private const val KEY_THEME = "selected_theme"
        private const val KEY_LEVEL = "selected_level"
        private const val KEY_SESSION_COUNT = "selected_session_count"
    }
}
