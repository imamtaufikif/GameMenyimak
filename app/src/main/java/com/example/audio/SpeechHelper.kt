package com.example.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

/**
 * Wrapper around Android TextToSpeech configured for Indonesian (id-ID).
 * Gracefully exposes availability status so the UI can show text fallback when TTS is unavailable.
 */
class SpeechHelper(context: Context) : TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = null
    private var isInitialized = false
    private var pendingText: String? = null
    private var pendingRate: Float = 1.0f

    private val _isAvailable = MutableStateFlow(true)
    val isAvailable: StateFlow<Boolean> = _isAvailable.asStateFlow()

    private val _isIndonesianVoiceReady = MutableStateFlow(true)
    val isIndonesianVoiceReady: StateFlow<Boolean> = _isIndonesianVoiceReady.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    init {
        try {
            tts = TextToSpeech(context.applicationContext, this)
        } catch (_: Exception) {
            _isAvailable.value = false
            _isIndonesianVoiceReady.value = false
        }
    }

    override fun onInit(status: Int) {
        if (status != TextToSpeech.SUCCESS) {
            _isAvailable.value = false
            _isIndonesianVoiceReady.value = false
            return
        }
        val engine = tts ?: return
        val idLocale = Locale.forLanguageTag("id-ID")
        val langResult = engine.setLanguage(idLocale)
        if (langResult == TextToSpeech.LANG_MISSING_DATA || langResult == TextToSpeech.LANG_NOT_SUPPORTED) {
            // Try generic Indonesian code before falling back to text-only notice
            val altResult = engine.setLanguage(Locale.forLanguageTag("in-ID"))
            if (altResult == TextToSpeech.LANG_MISSING_DATA || altResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                _isIndonesianVoiceReady.value = false
                // Still keep engine ready if default language exists, or mark unavailable
                val hasDefault = engine.defaultVoice != null
                _isAvailable.value = hasDefault
            } else {
                _isIndonesianVoiceReady.value = true
                _isAvailable.value = true
            }
        } else {
            _isIndonesianVoiceReady.value = true
            _isAvailable.value = true
        }

        engine.setPitch(1.06f) // Slightly warm, cheerful pitch for kids
        engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                _isSpeaking.value = true
            }

            override fun onDone(utteranceId: String?) {
                _isSpeaking.value = false
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                _isSpeaking.value = false
            }

            override fun onError(utteranceId: String?, errorCode: Int) {
                _isSpeaking.value = false
            }
        })

        isInitialized = true
        pendingText?.let { text ->
            pendingText = null
            speak(text, pendingRate)
        }
    }

    fun speak(text: String, rate: Float = 1.0f, muted: Boolean = false) {
        if (muted || text.isBlank()) {
            stop()
            return
        }
        if (!isInitialized) {
            pendingText = text
            pendingRate = rate
            return
        }
        val engine = tts ?: run {
            _isAvailable.value = false
            return
        }
        if (!_isAvailable.value) return

        try {
            engine.setSpeechRate(rate.coerceIn(0.6f, 1.5f))
            val utteranceId = UUID.randomUUID().toString()
            engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
        } catch (_: Exception) {
            _isSpeaking.value = false
            _isAvailable.value = false
        }
    }

    fun stop() {
        try {
            tts?.stop()
        } catch (_: Exception) {
            // Safe ignore
        } finally {
            _isSpeaking.value = false
            pendingText = null
        }
    }

    fun release() {
        try {
            pendingText = null
            tts?.stop()
            tts?.shutdown()
        } catch (_: Exception) {
            // Safe ignore
        } finally {
            tts = null
            isInitialized = false
            _isSpeaking.value = false
        }
    }
}
