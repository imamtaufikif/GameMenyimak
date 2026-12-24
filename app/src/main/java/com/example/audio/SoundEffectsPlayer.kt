package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/**
 * Generates gentle, warm marimba-like sound effects directly via AudioTrack PCM synthesis.
 * Zero external media files required, instant offline playback, friendly for children's ears.
 */
class SoundEffectsPlayer {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val sampleRate = 22050

    fun playCorrect(muted: Boolean) {
        if (muted) return
        // Warm rising major triad chime: C5 -> E5 -> G5 -> C6
        scope.launch {
            playMelody(
                notes = listOf(
                    Note(523.25, 110, 0.35),
                    Note(659.25, 110, 0.35),
                    Note(783.99, 130, 0.38),
                    Note(1046.50, 260, 0.40)
                ),
                gapMs = 20
            )
        }
    }

    fun playWrong(muted: Boolean) {
        if (muted) return
        // Soft, encouraging two-note gentle dip: E4 -> C4 (never harsh or scary)
        scope.launch {
            playMelody(
                notes = listOf(
                    Note(329.63, 140, 0.28),
                    Note(261.63, 240, 0.25)
                ),
                gapMs = 35
            )
        }
    }

    fun playCelebration(muted: Boolean) {
        if (muted) return
        // Joyful little fanfare for finishing a session
        scope.launch {
            playMelody(
                notes = listOf(
                    Note(523.25, 100, 0.35),
                    Note(659.25, 100, 0.35),
                    Note(783.99, 100, 0.35),
                    Note(659.25, 90, 0.30),
                    Note(1046.50, 380, 0.42)
                ),
                gapMs = 22
            )
        }
    }

    fun playPop(muted: Boolean) {
        if (muted) return
        scope.launch {
            playMelody(
                notes = listOf(Note(660.0, 55, 0.16)),
                gapMs = 0
            )
        }
    }

    private data class Note(
        val frequencyHz: Double,
        val durationMs: Int,
        val amplitude: Double
    )

    private fun playMelody(notes: List<Note>, gapMs: Int) {
        try {
            val totalSamples = notes.sumOf { (sampleRate * (it.durationMs + gapMs)) / 1000 }
            if (totalSamples <= 0) return
            val buffer = ShortArray(totalSamples)
            var cursor = 0

            for (note in notes) {
                val noteSamples = (sampleRate * note.durationMs) / 1000
                val attackSamples = (sampleRate * 0.008).toInt().coerceAtLeast(1)
                for (i in 0 until noteSamples) {
                    if (cursor + i >= buffer.size) break
                    val t = i.toDouble() / sampleRate
                    val attack = if (i < attackSamples) i.toDouble() / attackSamples else 1.0
                    val decay = exp(-4.8 * i / noteSamples)
                    val envelope = attack * decay
                    // Blend fundamental + gentle 2nd harmonic for cozy marimba tone
                    val wave = 0.82 * sin(2.0 * PI * note.frequencyHz * t) +
                        0.18 * sin(2.0 * PI * note.frequencyHz * 2.0 * t)
                    val value = (wave * envelope * note.amplitude * Short.MAX_VALUE).toInt()
                        .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                    buffer[cursor + i] = value.toShort()
                }
                cursor += noteSamples + (sampleRate * gapMs) / 1000
            }

            val audioAttributes = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()

            val audioFormat = AudioFormat.Builder()
                .setSampleRate(sampleRate)
                .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                .build()

            val byteSize = buffer.size * 2
            val track = AudioTrack.Builder()
                .setAudioAttributes(audioAttributes)
                .setAudioFormat(audioFormat)
                .setBufferSizeInBytes(byteSize.coerceAtLeast(2048))
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()

            track.write(buffer, 0, buffer.size)
            track.play()

            val sleepDuration = (totalSamples * 1000L / sampleRate) + 120L
            Thread.sleep(sleepDuration)
            track.stop()
            track.release()
        } catch (_: Exception) {
            // Silently ignore if audio output device is unavailable
        }
    }
}
