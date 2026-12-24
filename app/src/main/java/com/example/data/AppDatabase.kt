package com.example.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import org.json.JSONArray
import org.json.JSONObject

@Entity(tableName = "flashcards")
data class FlashcardEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val themeId: String,
    val levelId: String,
    val question: String,
    val promptEmoji: String,
    val optionsJson: String,
    val correctIndex: Int,
    val hint: String = ""
)

fun FlashcardEntity.toDomain(): FlashcardQuestion {
    val parsedOptions = mutableListOf<FlashcardOption>()
    try {
        val arr = JSONArray(optionsJson)
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            parsedOptions.add(
                FlashcardOption(
                    label = obj.optString("label", ""),
                    emoji = obj.optString("emoji", "⭐")
                )
            )
        }
    } catch (_: Exception) {
        // Fallback safe options if malformed
    }
    if (parsedOptions.size < 2) {
        parsedOptions.clear()
        parsedOptions.add(FlashcardOption("Pilihan A", "🔵"))
        parsedOptions.add(FlashcardOption("Pilihan B", "🟢"))
    }
    val safeCorrect = correctIndex.coerceIn(0, parsedOptions.lastIndex)
    return FlashcardQuestion(
        id = id,
        theme = QuestionTheme.fromId(themeId),
        level = DifficultyLevel.fromId(levelId),
        question = question,
        promptEmoji = promptEmoji.ifBlank { "🎧" },
        options = parsedOptions,
        correctIndex = safeCorrect,
        hint = hint
    )
}

fun FlashcardQuestion.toEntity(): FlashcardEntity {
    val arr = JSONArray()
    options.forEach { option ->
        arr.put(
            JSONObject().apply {
                put("label", option.label)
                put("emoji", option.emoji)
            }
        )
    }
    return FlashcardEntity(
        id = id,
        themeId = theme.id,
        levelId = level.id,
        question = question.trim(),
        promptEmoji = promptEmoji.ifBlank { "🎧" },
        optionsJson = arr.toString(),
        correctIndex = correctIndex.coerceIn(0, (options.size - 1).coerceAtLeast(0)),
        hint = hint.trim()
    )
}

@Dao
interface FlashcardDao {
    @Query("SELECT * FROM flashcards ORDER BY id ASC")
    fun observeAll(): Flow<List<FlashcardEntity>>

    @Query("SELECT COUNT(*) FROM flashcards")
    suspend fun getCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: FlashcardEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(entities: List<FlashcardEntity>)

    @Update
    suspend fun update(entity: FlashcardEntity)

    @Query("DELETE FROM flashcards WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM flashcards")
    suspend fun deleteAll()
}

@Database(entities = [FlashcardEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun flashcardDao(): FlashcardDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "listening_flashcard.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
