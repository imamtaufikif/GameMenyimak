package com.example.data

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.ThemeLogicBg
import com.example.ui.theme.ThemeLogicColor
import com.example.ui.theme.ThemeLogicDark
import com.example.ui.theme.ThemeMemoryBg
import com.example.ui.theme.ThemeMemoryColor
import com.example.ui.theme.ThemeMemoryDark
import com.example.ui.theme.ThemeMixBg
import com.example.ui.theme.ThemeMixColor
import com.example.ui.theme.ThemeMixDark
import com.example.ui.theme.ThemePositionBg
import com.example.ui.theme.ThemePositionColor
import com.example.ui.theme.ThemePositionDark
import com.example.ui.theme.ThemeStoryBg
import com.example.ui.theme.ThemeStoryColor
import com.example.ui.theme.ThemeStoryDark

enum class QuestionTheme(
    val id: String,
    val label: String,
    val shortLabel: String,
    val description: String,
    val emoji: String,
    val accentColor: Color,
    val darkAccentColor: Color,
    val containerColor: Color
) {
    POSISI(
        id = "posisi",
        label = "Posisi & Ruang",
        shortLabel = "Posisi",
        description = "Kiri, kanan, atas, bawah, depan & belakang",
        emoji = "🧭",
        accentColor = ThemePositionColor,
        darkAccentColor = ThemePositionDark,
        containerColor = ThemePositionBg
    ),
    MEMORY(
        id = "memory",
        label = "Memory & Urutan",
        shortLabel = "Urutan",
        description = "Sebelum & sesudah aktivitas harian",
        emoji = "🧩",
        accentColor = ThemeMemoryColor,
        darkAccentColor = ThemeMemoryDark,
        containerColor = ThemeMemoryBg
    ),
    CERITA(
        id = "cerita",
        label = "Detail Cerita Pendek",
        shortLabel = "Cerita",
        description = "Siapa, di mana, dan benda apa yang disebut",
        emoji = "📖",
        accentColor = ThemeStoryColor,
        darkAccentColor = ThemeStoryDark,
        containerColor = ThemeStoryBg
    ),
    LOGIKA(
        id = "logika",
        label = "Logika & Instruksi",
        shortLabel = "Logika",
        description = "Instruksi 2 langkah & logika sederhana",
        emoji = "💡",
        accentColor = ThemeLogicColor,
        darkAccentColor = ThemeLogicDark,
        containerColor = ThemeLogicBg
    );

    companion object {
        fun fromId(id: String): QuestionTheme =
            entries.firstOrNull { it.id.equals(id, ignoreCase = true) } ?: POSISI
    }
}

enum class ThemeSelection(
    val id: String,
    val label: String,
    val subtitle: String,
    val emoji: String,
    val accentColor: Color,
    val darkAccentColor: Color,
    val containerColor: Color,
    val theme: QuestionTheme?
) {
    CAMPUR(
        id = "campur",
        label = "Campur Semua",
        subtitle = "Seru dari semua tema!",
        emoji = "🌈",
        accentColor = ThemeMixColor,
        darkAccentColor = ThemeMixDark,
        containerColor = ThemeMixBg,
        theme = null
    ),
    POSISI(
        id = QuestionTheme.POSISI.id,
        label = QuestionTheme.POSISI.label,
        subtitle = QuestionTheme.POSISI.description,
        emoji = QuestionTheme.POSISI.emoji,
        accentColor = QuestionTheme.POSISI.accentColor,
        darkAccentColor = QuestionTheme.POSISI.darkAccentColor,
        containerColor = QuestionTheme.POSISI.containerColor,
        theme = QuestionTheme.POSISI
    ),
    MEMORY(
        id = QuestionTheme.MEMORY.id,
        label = QuestionTheme.MEMORY.label,
        subtitle = QuestionTheme.MEMORY.description,
        emoji = QuestionTheme.MEMORY.emoji,
        accentColor = QuestionTheme.MEMORY.accentColor,
        darkAccentColor = QuestionTheme.MEMORY.darkAccentColor,
        containerColor = QuestionTheme.MEMORY.containerColor,
        theme = QuestionTheme.MEMORY
    ),
    CERITA(
        id = QuestionTheme.CERITA.id,
        label = QuestionTheme.CERITA.label,
        subtitle = QuestionTheme.CERITA.description,
        emoji = QuestionTheme.CERITA.emoji,
        accentColor = QuestionTheme.CERITA.accentColor,
        darkAccentColor = QuestionTheme.CERITA.darkAccentColor,
        containerColor = QuestionTheme.CERITA.containerColor,
        theme = QuestionTheme.CERITA
    ),
    LOGIKA(
        id = QuestionTheme.LOGIKA.id,
        label = QuestionTheme.LOGIKA.label,
        subtitle = QuestionTheme.LOGIKA.description,
        emoji = QuestionTheme.LOGIKA.emoji,
        accentColor = QuestionTheme.LOGIKA.accentColor,
        darkAccentColor = QuestionTheme.LOGIKA.darkAccentColor,
        containerColor = QuestionTheme.LOGIKA.containerColor,
        theme = QuestionTheme.LOGIKA
    );

    companion object {
        fun fromId(id: String): ThemeSelection =
            entries.firstOrNull { it.id == id } ?: CAMPUR
    }
}

enum class DifficultyLevel(val id: String, val label: String, val emoji: String) {
    MUDAH("mudah", "Mudah", "🌱"),
    SEDANG("sedang", "Sedang", "🚀");

    companion object {
        fun fromId(id: String): DifficultyLevel =
            entries.firstOrNull { it.id.equals(id, ignoreCase = true) } ?: MUDAH
    }
}

enum class SessionLength(val count: Int, val label: String) {
    FIVE(5, "5 Kartu"),
    TEN(10, "10 Kartu");

    companion object {
        fun fromCount(count: Int): SessionLength =
            entries.firstOrNull { it.count == count } ?: FIVE
    }
}

data class FlashcardOption(
    val label: String,
    val emoji: String
)

data class FlashcardQuestion(
    val id: Long = 0,
    val theme: QuestionTheme,
    val level: DifficultyLevel,
    val question: String,
    val promptEmoji: String,
    val options: List<FlashcardOption>,
    val correctIndex: Int,
    val hint: String = ""
)

data class ThemeStats(
    val theme: QuestionTheme,
    val total: Int,
    val correctFirstTry: Int,
    val correctEventually: Int
) {
    val accuracyPercent: Int
        get() = if (total == 0) 0 else ((correctEventually * 100f) / total).toInt()
}

data class CardResult(
    val question: FlashcardQuestion,
    val isCorrect: Boolean,
    val attemptsUsed: Int
)

enum class FeedbackStatus {
    NONE,
    CORRECT,
    TRY_AGAIN,
    SHOW_ANSWER
}

enum class AppScreen {
    HOME,
    PLAY,
    SUMMARY,
    PARENT_PANEL
}
