package com.ryo.metronome

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.ryo.metronome.MetronomeConstants.BPM_DEFAULT
import com.ryo.metronome.MetronomeConstants.BPM_MAX
import com.ryo.metronome.MetronomeConstants.BPM_MIN
import com.ryo.metronome.MetronomeConstants.TAP_HISTORY
import com.ryo.metronome.MetronomeConstants.TAP_RESET_MS

class MetronomeViewModel : ViewModel() {

    private val engine = MetronomeEngine()

    var bpm             by mutableStateOf(BPM_DEFAULT) ; private set
    var isPlaying       by mutableStateOf(false)       ; private set
    var beatsPerMeasure by mutableStateOf(4)           ; private set
    var currentBeat     by mutableStateOf(-1)          ; private set

    private val tapTimes = mutableListOf<Long>()

    fun updateBpm(value: Int) {
        bpm = value.coerceIn(BPM_MIN, BPM_MAX)
        if (isPlaying) restart()
    }

    fun updateBeatsPerMeasure(beats: Int) {
        beatsPerMeasure = beats
        if (isPlaying) restart()
    }

    fun togglePlayStop() {
        if (isPlaying) {
            engine.stop()
            isPlaying   = false
            currentBeat = -1
        } else {
            startEngine()
            isPlaying = true
        }
    }

    private fun startEngine() {
        engine.start(bpm, beatsPerMeasure) { beat ->
            currentBeat = beat
        }
    }

    private fun restart() {
        engine.stop()
        startEngine()
    }

    fun tapTempo() {
        val now = System.currentTimeMillis()
        if (tapTimes.isNotEmpty() && now - tapTimes.last() > TAP_RESET_MS) {
            tapTimes.clear()
        }
        tapTimes.add(now)
        if (tapTimes.size > TAP_HISTORY) tapTimes.removeAt(0)
        if (tapTimes.size >= 2) {
            val avgInterval = (1 until tapTimes.size)
                .map { tapTimes[it] - tapTimes[it - 1] }
                .average()
            updateBpm((60_000 / avgInterval).toInt())
        }
    }

    override fun onCleared() {
        super.onCleared()
        engine.stop()
    }
}
