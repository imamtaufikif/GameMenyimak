package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.SoundEffectsPlayer
import com.example.audio.SpeechHelper
import com.example.data.AppDatabase
import com.example.data.CardResult
import com.example.data.DifficultyLevel
import com.example.data.FeedbackStatus
import com.example.data.FlashcardQuestion
import com.example.data.PreferencesManager
import com.example.data.QuestionRepository
import com.example.data.QuestionTheme
import com.example.data.SessionLength
import com.example.data.ThemeSelection
import com.example.data.ThemeStats
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

data class ParentGateChallenge(
    val a: Int,
    val b: Int
) {
    val answer: Int get() = a + b
}

data class ListeningUiState(
    val currentScreen: com.example.data.AppScreen = com.example.data.AppScreen.HOME,
    val allQuestions: List<FlashcardQuestion> = emptyList(),
    val isLoading: Boolean = true,

    // Home selections & audio preferences
    val selectedTheme: ThemeSelection = ThemeSelection.CAMPUR,
    val selectedLevel: DifficultyLevel = DifficultyLevel.MUDAH,
    val selectedSessionLength: SessionLength = SessionLength.FIVE,
    val listenFirstMode: Boolean = true,
    val speechRate: Float = 1.0f,
    val isMuted: Boolean = false,
    val isTtsAvailable: Boolean = true,
    val isIndonesianVoiceReady: Boolean = true,
    val isSpeaking: Boolean = false,

    // Active quiz session state
    val sessionCards: List<FlashcardQuestion> = emptyList(),
    val currentCardIndex: Int = 0,
    val isTextPeeked: Boolean = false,
    val selectedOptionIndex: Int? = null,
    val disabledOptionIndices: Set<Int> = emptySet(),
    val attemptsOnCurrentCard: Int = 0,
    val feedbackStatus: FeedbackStatus = FeedbackStatus.NONE,
    val cardResults: List<CardResult> = emptyList(),
    val isRetrySession: Boolean = false,

    // Summary
    val showCelebration: Boolean = false,

    // Parent gate & panel
    val parentGateChallenge: ParentGateChallenge? = null,
    val parentGateError: String? = null,
    val parentFilterTheme: ThemeSelection = ThemeSelection.CAMPUR,

    // Toast / snackbar message
    val message: String? = null
) {
    val currentCard: FlashcardQuestion?
        get() = sessionCards.getOrNull(currentCardIndex)

    val totalCorrect: Int
        get() = cardResults.count { it.isCorrect }

    val totalCardsInSession: Int
        get() = sessionCards.size

    val wrongCards: List<FlashcardQuestion>
        get() = cardResults.filter { !it.isCorrect }.map { it.question }

    val accuracyPercent: Int
        get() = if (cardResults.isEmpty()) 0 else ((totalCorrect * 100f) / cardResults.size).toInt()

    val earnedStars: Int
        get() = when {
            accuracyPercent >= 85 -> 3
            accuracyPercent >= 55 -> 2
            else -> 1
        }

    val themeStats: List<ThemeStats>
        get() = QuestionTheme.entries.mapNotNull { theme ->
            val items = cardResults.filter { it.question.theme == theme }
            if (items.isEmpty()) null else ThemeStats(
                theme = theme,
                total = items.size,
                correctFirstTry = items.count { it.isCorrect && it.attemptsUsed == 1 },
                correctEventually = items.count { it.isCorrect }
            )
        }
}

class ListeningViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.getInstance(application)
    private val repository = QuestionRepository(database.flashcardDao())
    private val prefs = PreferencesManager(application)
    private val speechHelper = SpeechHelper(application)
    private val soundEffects = SoundEffectsPlayer()

    private val _uiState = MutableStateFlow(
        ListeningUiState(
            selectedTheme = ThemeSelection.fromId(prefs.selectedThemeId),
            selectedLevel = DifficultyLevel.fromId(prefs.selectedLevelId),
            selectedSessionLength = SessionLength.fromCount(prefs.selectedSessionCount),
            listenFirstMode = prefs.listenFirstMode,
            speechRate = prefs.speechRate,
            isMuted = prefs.isMuted
        )
    )
    val uiState: StateFlow<ListeningUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
            repository.allQuestions.collect { list ->
                _uiState.update { it.copy(allQuestions = list, isLoading = false) }
            }
        }
        viewModelScope.launch {
            speechHelper.isAvailable.collect { available ->
                _uiState.update { it.copy(isTtsAvailable = available) }
            }
        }
        viewModelScope.launch {
            speechHelper.isIndonesianVoiceReady.collect { ready ->
                _uiState.update { it.copy(isIndonesianVoiceReady = ready) }
            }
        }
        viewModelScope.launch {
            speechHelper.isSpeaking.collect { speaking ->
                _uiState.update { it.copy(isSpeaking = speaking) }
            }
        }
    }

    fun selectTheme(theme: ThemeSelection) {
        prefs.selectedThemeId = theme.id
        soundEffects.playPop(_uiState.value.isMuted)
        _uiState.update { it.copy(selectedTheme = theme) }
    }

    fun selectLevel(level: DifficultyLevel) {
        prefs.selectedLevelId = level.id
        soundEffects.playPop(_uiState.value.isMuted)
        _uiState.update { it.copy(selectedLevel = level) }
    }

    fun selectSessionLength(length: SessionLength) {
        prefs.selectedSessionCount = length.count
        soundEffects.playPop(_uiState.value.isMuted)
        _uiState.update { it.copy(selectedSessionLength = length) }
    }

    fun toggleListenFirstMode() {
        val next = !_uiState.value.listenFirstMode
        prefs.listenFirstMode = next
        soundEffects.playPop(_uiState.value.isMuted)
        _uiState.update {
            it.copy(
                listenFirstMode = next,
                isTextPeeked = if (!next) true else false
            )
        }
    }

    fun setSpeechRate(rate: Float) {
        prefs.speechRate = rate
        soundEffects.playPop(_uiState.value.isMuted)
        _uiState.update { it.copy(speechRate = rate) }
    }

    fun toggleMute() {
        val next = !_uiState.value.isMuted
        prefs.isMuted = next
        if (next) speechHelper.stop()
        _uiState.update { it.copy(isMuted = next) }
    }

    fun startNewSession() {
        val state = _uiState.value
        val themeFilter = state.selectedTheme.theme
        val poolByTheme = if (themeFilter == null) {
            state.allQuestions
        } else {
            state.allQuestions.filter { it.theme == themeFilter }
        }
        if (poolByTheme.isEmpty()) {
            showMessage("Belum ada soal pada tema ini. Tambah di Panel Orang Tua ya!")
            return
        }

        // Prioritize chosen difficulty, then fill remaining cards from the other level of the same theme
        val matchingLevel = poolByTheme.filter { it.level == state.selectedLevel }.shuffled()
        val otherLevel = poolByTheme.filter { it.level != state.selectedLevel }.shuffled()
        val combined = (matchingLevel + otherLevel).take(state.selectedSessionLength.count)

        if (combined.isEmpty()) return

        soundEffects.playPop(state.isMuted)
        _uiState.update {
            it.copy(
                currentScreen = com.example.data.AppScreen.PLAY,
                sessionCards = combined,
                currentCardIndex = 0,
                isTextPeeked = !state.listenFirstMode || !state.isTtsAvailable,
                selectedOptionIndex = null,
                disabledOptionIndices = emptySet(),
                attemptsOnCurrentCard = 0,
                feedbackStatus = FeedbackStatus.NONE,
                cardResults = emptyList(),
                isRetrySession = false,
                showCelebration = false
            )
        }
        speakCurrentQuestion()
    }

    fun retryWrongQuestions() {
        val wrong = _uiState.value.wrongCards
        if (wrong.isEmpty()) {
            startNewSession()
            return
        }
        soundEffects.playPop(_uiState.value.isMuted)
        _uiState.update { state ->
            state.copy(
                currentScreen = com.example.data.AppScreen.PLAY,
                sessionCards = wrong.shuffled(),
                currentCardIndex = 0,
                isTextPeeked = !state.listenFirstMode || !state.isTtsAvailable,
                selectedOptionIndex = null,
                disabledOptionIndices = emptySet(),
                attemptsOnCurrentCard = 0,
                feedbackStatus = FeedbackStatus.NONE,
                cardResults = emptyList(),
                isRetrySession = true,
                showCelebration = false
            )
        }
        speakCurrentQuestion()
    }

    fun speakCurrentQuestion() {
        val state = _uiState.value
        val card = state.currentCard ?: return
        speechHelper.speak(card.question, state.speechRate, state.isMuted)
    }

    fun speakText(text: String) {
        val state = _uiState.value
        speechHelper.speak(text, state.speechRate, state.isMuted)
    }

    fun togglePeekText() {
        soundEffects.playPop(_uiState.value.isMuted)
        _uiState.update { it.copy(isTextPeeked = !it.isTextPeeked) }
    }

    fun selectAnswer(optionIndex: Int) {
        val state = _uiState.value
        val card = state.currentCard ?: return
        if (state.feedbackStatus == FeedbackStatus.CORRECT ||
            state.feedbackStatus == FeedbackStatus.SHOW_ANSWER ||
            state.disabledOptionIndices.contains(optionIndex)
        ) {
            return
        }

        val isCorrect = optionIndex == card.correctIndex
        val newAttempts = state.attemptsOnCurrentCard + 1

        if (isCorrect) {
            speechHelper.stop()
            soundEffects.playCorrect(state.isMuted)
            val result = CardResult(question = card, isCorrect = true, attemptsUsed = newAttempts)
            _uiState.update {
                it.copy(
                    selectedOptionIndex = optionIndex,
                    attemptsOnCurrentCard = newAttempts,
                    feedbackStatus = FeedbackStatus.CORRECT,
                    cardResults = it.cardResults + result,
                    isTextPeeked = true
                )
            }
        } else {
            soundEffects.playWrong(state.isMuted)
            if (newAttempts == 1) {
                // Give 1 friendly retry attempt!
                _uiState.update {
                    it.copy(
                        selectedOptionIndex = optionIndex,
                        disabledOptionIndices = it.disabledOptionIndices + optionIndex,
                        attemptsOnCurrentCard = newAttempts,
                        feedbackStatus = FeedbackStatus.TRY_AGAIN
                    )
                }
            } else {
                // Second wrong attempt: gently show the correct answer before advancing
                speechHelper.stop()
                val result = CardResult(question = card, isCorrect = false, attemptsUsed = newAttempts)
                _uiState.update {
                    it.copy(
                        selectedOptionIndex = optionIndex,
                        disabledOptionIndices = it.disabledOptionIndices + optionIndex,
                        attemptsOnCurrentCard = newAttempts,
                        feedbackStatus = FeedbackStatus.SHOW_ANSWER,
                        cardResults = it.cardResults + result,
                        isTextPeeked = true
                    )
                }
            }
        }
    }

    fun dismissTryAgainAndReplay() {
        _uiState.update {
            it.copy(
                selectedOptionIndex = null,
                feedbackStatus = FeedbackStatus.NONE
            )
        }
        speakCurrentQuestion()
    }

    fun nextCard() {
        val state = _uiState.value
        val nextIndex = state.currentCardIndex + 1
        if (nextIndex >= state.sessionCards.size) {
            speechHelper.stop()
            soundEffects.playCelebration(state.isMuted)
            _uiState.update {
                it.copy(
                    currentScreen = com.example.data.AppScreen.SUMMARY,
                    showCelebration = true
                )
            }
        } else {
            soundEffects.playPop(state.isMuted)
            _uiState.update {
                it.copy(
                    currentCardIndex = nextIndex,
                    isTextPeeked = !state.listenFirstMode || !state.isTtsAvailable,
                    selectedOptionIndex = null,
                    disabledOptionIndices = emptySet(),
                    attemptsOnCurrentCard = 0,
                    feedbackStatus = FeedbackStatus.NONE
                )
            }
            speakCurrentQuestion()
        }
    }

    fun goHome() {
        speechHelper.stop()
        _uiState.update {
            it.copy(
                currentScreen = com.example.data.AppScreen.HOME,
                showCelebration = false
            )
        }
    }

    // ==================== PARENT GATE & PANEL ====================
    fun requestParentPanel() {
        speechHelper.stop()
        val a = Random.nextInt(3, 9)
        val b = Random.nextInt(2, 8)
        _uiState.update {
            it.copy(
                parentGateChallenge = ParentGateChallenge(a, b),
                parentGateError = null
            )
        }
    }

    fun dismissParentGate() {
        _uiState.update {
            it.copy(
                parentGateChallenge = null,
                parentGateError = null
            )
        }
    }

    fun verifyParentGate(input: String) {
        val challenge = _uiState.value.parentGateChallenge ?: return
        val parsed = input.trim().toIntOrNull()
        if (parsed == challenge.answer) {
            soundEffects.playCorrect(_uiState.value.isMuted)
            _uiState.update {
                it.copy(
                    parentGateChallenge = null,
                    parentGateError = null,
                    currentScreen = com.example.data.AppScreen.PARENT_PANEL
                )
            }
        } else {
            _uiState.update {
                it.copy(parentGateError = "Jawaban belum tepat, coba hitung lagi ya.")
            }
        }
    }

    fun setParentFilterTheme(theme: ThemeSelection) {
        _uiState.update { it.copy(parentFilterTheme = theme) }
    }

    fun saveQuestion(question: FlashcardQuestion) {
        viewModelScope.launch {
            if (question.id == 0L) {
                repository.addQuestion(question)
                showMessage("Kartu soal baru berhasil ditambahkan!")
            } else {
                repository.updateQuestion(question)
                showMessage("Perubahan kartu soal berhasil disimpan!")
            }
        }
    }

    fun deleteQuestion(id: Long) {
        viewModelScope.launch {
            repository.deleteQuestion(id)
            showMessage("Kartu soal telah dihapus.")
        }
    }

    fun resetQuestionsToDefault() {
        viewModelScope.launch {
            repository.resetToDefaults()
            showMessage("Bank soal dikembalikan ke 28 soal awal.")
        }
    }

    fun buildExportJson(): String = repository.exportToJson(_uiState.value.allQuestions)

    fun importQuestionsJson(rawJson: String, replaceExisting: Boolean) {
        viewModelScope.launch {
            val result = repository.importFromJson(rawJson, replaceExisting)
            result.onSuccess { count ->
                val modeText = if (replaceExisting) "mengganti bank soal" else "ditambahkan"
                showMessage("Berhasil mengimpor $count kartu ($modeText).")
            }.onFailure { err ->
                showMessage("Gagal impor JSON: ${err.message ?: "format tidak valid."}")
            }
        }
    }

    fun showMessage(text: String) {
        _uiState.update { it.copy(message = text) }
    }

    fun clearMessage() {
        _uiState.update { it.copy(message = null) }
    }

    override fun onCleared() {
        speechHelper.release()
        super.onCleared()
    }
}
