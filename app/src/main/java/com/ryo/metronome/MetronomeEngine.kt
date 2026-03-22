package com.ryo.metronome

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.*
import kotlin.math.*

class MetronomeEngine {

    private var engineJob: Job? = null
    @Volatile private var running = false

    private val sampleRate = 44100

    // Generates a sharp click sound as PCM samples
    private fun generateClick(isAccent: Boolean): ShortArray {
        val durationMs   = if (isAccent) 80 else 55
        val frequency    = if (isAccent) 1800.0 else 1100.0
        val numSamples   = sampleRate * durationMs / 1000
        val samples      = ShortArray(numSamples)
        val peak         = Short.MAX_VALUE * 0.85

        for (i in 0 until numSamples) {
            val t        = i.toDouble() / sampleRate
            val envelope = exp(-i.toDouble() * 50.0 / numSamples)
            val wave     = sin(2.0 * PI * frequency * t)
            samples[i]   = (peak * envelope * wave).toInt().coerceIn(
                Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()
            ).toShort()
        }
        return samples
    }

    private fun playClick(isAccent: Boolean) {
        val samples   = generateClick(isAccent)
        val bufferSize = samples.size * 2

        val track = AudioTrack.Builder()
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .build()
            )
            .setAudioFormat(
                AudioFormat.Builder()
                    .setSampleRate(sampleRate)
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
            )
            .setTransferMode(AudioTrack.MODE_STATIC)
            .setBufferSizeInBytes(bufferSize)
            .build()

        track.write(samples, 0, samples.size)
        track.play()

        // Release after the short clip finishes
        CoroutineScope(Dispatchers.IO).launch {
            delay(300)
            track.stop()
            track.release()
        }
    }

    fun start(
        bpm: Int,
        beatsPerMeasure: Int,
        onBeat: (beatIndex: Int) -> Unit
    ) {
        if (running) return
        running = true
        var beatIndex = 0

        engineJob = CoroutineScope(Dispatchers.IO).launch {
            var nextBeatNanos = System.nanoTime()

            while (running) {
                val intervalNanos = 60_000_000_000L / bpm
                nextBeatNanos += intervalNanos

                val currentBeat = beatIndex % beatsPerMeasure
                withContext(Dispatchers.Main) { onBeat(currentBeat) }
                playClick(currentBeat == 0)

                beatIndex++

                // Drift-compensated sleep
                val sleepMs = (nextBeatNanos - System.nanoTime()) / 1_000_000
                if (sleepMs > 0) delay(sleepMs)
            }
        }
    }

    fun stop() {
        running = false
        engineJob?.cancel()
        engineJob = null
    }

    val isPlaying get() = running
}
