package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

class QuestionRepository(private val dao: FlashcardDao) {

    val allQuestions: Flow<List<FlashcardQuestion>> =
        dao.observeAll().map { list -> list.map { it.toDomain() } }

    suspend fun ensureSeeded() {
        if (dao.getCount() == 0) {
            dao.insertAll(SeedQuestions.defaultQuestions.map { it.toEntity() })
        }
    }

    suspend fun addQuestion(question: FlashcardQuestion): Long {
        return dao.insert(question.copy(id = 0).toEntity())
    }

    suspend fun updateQuestion(question: FlashcardQuestion) {
        dao.update(question.toEntity())
    }

    suspend fun deleteQuestion(id: Long) {
        dao.deleteById(id)
    }

    suspend fun resetToDefaults() {
        dao.deleteAll()
        dao.insertAll(SeedQuestions.defaultQuestions.map { it.toEntity() })
    }

    fun exportToJson(questions: List<FlashcardQuestion>): String {
        val root = JSONObject()
        root.put("app", "Listening Flashcard")
        root.put("version", 1)
        val array = JSONArray()
        questions.forEach { q ->
            val obj = JSONObject().apply {
                put("theme", q.theme.id)
                put("level", q.level.id)
                put("question", q.question)
                put("promptEmoji", q.promptEmoji)
                put("correctIndex", q.correctIndex)
                put("hint", q.hint)
                val opts = JSONArray()
                q.options.forEach { opt ->
                    opts.put(
                        JSONObject().apply {
                            put("label", opt.label)
                            put("emoji", opt.emoji)
                        }
                    )
                }
                put("options", opts)
            }
            array.put(obj)
        }
        root.put("questions", array)
        return root.toString(2)
    }

    suspend fun importFromJson(rawJson: String, replaceExisting: Boolean): Result<Int> {
        return try {
            val trimmed = rawJson.trim()
            val array = if (trimmed.startsWith("[")) {
                JSONArray(trimmed)
            } else {
                JSONObject(trimmed).getJSONArray("questions")
            }
            val parsed = mutableListOf<FlashcardQuestion>()
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                val questionText = obj.optString("question", "").trim()
                if (questionText.isEmpty()) continue
                val optsArr = obj.optJSONArray("options") ?: continue
                val opts = mutableListOf<FlashcardOption>()
                for (j in 0 until optsArr.length()) {
                    val optItem = optsArr.get(j)
                    if (optItem is JSONObject) {
                        val label = optItem.optString("label", "").trim()
                        if (label.isNotEmpty()) {
                            opts.add(
                                FlashcardOption(
                                    label = label,
                                    emoji = optItem.optString("emoji", "⭐").ifBlank { "⭐" }
                                )
                            )
                        }
                    } else if (optItem is String && optItem.isNotBlank()) {
                        opts.add(FlashcardOption(label = optItem.trim(), emoji = "⭐"))
                    }
                }
                if (opts.size < 2) continue
                val theme = QuestionTheme.fromId(obj.optString("theme", "posisi"))
                val level = DifficultyLevel.fromId(obj.optString("level", "mudah"))
                val correctIdx = obj.optInt("correctIndex", 0).coerceIn(0, opts.lastIndex)
                parsed.add(
                    FlashcardQuestion(
                        theme = theme,
                        level = level,
                        question = questionText,
                        promptEmoji = obj.optString("promptEmoji", theme.emoji).ifBlank { theme.emoji },
                        options = opts.take(4),
                        correctIndex = correctIdx,
                        hint = obj.optString("hint", "").trim()
                    )
                )
            }
            if (parsed.isEmpty()) {
                return Result.failure(IllegalArgumentException("Tidak ada soal valid di file JSON."))
            }
            if (replaceExisting) {
                dao.deleteAll()
            }
            dao.insertAll(parsed.map { it.toEntity() })
            Result.success(parsed.size)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
