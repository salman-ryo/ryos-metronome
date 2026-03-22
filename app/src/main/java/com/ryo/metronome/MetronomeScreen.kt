package com.ryo.metronome.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ryo.metronome.MetronomeConstants.BPM_MAX
import com.ryo.metronome.MetronomeConstants.BPM_MIN
import com.ryo.metronome.MetronomeViewModel
import com.ryo.metronome.ui.theme.*

@Composable
fun MetronomeScreen(viewModel: MetronomeViewModel) {
    val bpm             = viewModel.bpm
    val isPlaying       = viewModel.isPlaying
    val beatsPerMeasure = viewModel.beatsPerMeasure
    val currentBeat     = viewModel.currentBeat

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(GradientTop, GradientMid, GradientBottom)
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            AppHeader()
            BeatDots(beatsPerMeasure = beatsPerMeasure, currentBeat = currentBeat, isPlaying = isPlaying)
            BpmDisplay(bpm = bpm, isPlaying = isPlaying, currentBeat = currentBeat)
            TempoLabel(bpm = bpm)
            BpmSlider(bpm = bpm, onBpmChange = { viewModel.updateBpm(it) })
            TimeSignatureRow(beatsPerMeasure = beatsPerMeasure, onSelect = { viewModel.updateBeatsPerMeasure(it) })
            ControlButtons(isPlaying = isPlaying, onPlayStop = { viewModel.togglePlayStop() }, onTapTempo = { viewModel.tapTempo() })
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────

@Composable
private fun AppHeader() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text          = "RYO'S",
            color         = AccentPrimary,
            fontSize      = 13.sp,
            fontWeight    = FontWeight.Bold,
            letterSpacing = 6.sp
        )
        Text(
            text          = "METRONOME",
            color         = TextPrimary,
            fontSize      = 22.sp,
            fontWeight    = FontWeight.Bold,
            letterSpacing = 4.sp
        )
        Spacer(Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .width(48.dp)
                .height(2.dp)
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(Color.Transparent, AccentPrimary, Color.Transparent)
                    )
                )
        )
    }
}

// ─────────────────────────────────────────────────────────────────────────────

@Composable
private fun BeatDots(beatsPerMeasure: Int, currentBeat: Int, isPlaying: Boolean) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment     = Alignment.CenterVertically
    ) {
        repeat(beatsPerMeasure) { index ->
            val isActive = isPlaying && index == currentBeat
            val isAccent = index == 0

            val scale by animateFloatAsState(
                targetValue   = if (isActive) 1.4f else 1f,
                animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                label         = "dot_scale_$index"
            )

            val dotColor = when {
                isActive && isAccent -> BeatAccent
                isActive             -> BeatActive
                isAccent             -> AccentPrimary.copy(alpha = 0.4f)
                else                 -> BeatInactive
            }

            Box(
                modifier = Modifier
                    .size(14.dp)
                    .scale(scale)
                    .clip(CircleShape)
                    .background(dotColor)
                    .then(
                        if (isAccent && !isActive)
                            Modifier.border(1.dp, AccentPrimary.copy(alpha = 0.5f), CircleShape)
                        else Modifier
                    )
            )
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────

@Composable
private fun BpmDisplay(bpm: Int, isPlaying: Boolean, currentBeat: Int) {
    val pulseScale by animateFloatAsState(
        targetValue   = if (isPlaying && currentBeat == 0) 1.06f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label         = "pulse"
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier         = Modifier
            .size(200.dp)
            .scale(pulseScale)
    ) {
        if (isPlaying) {
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(AccentGlow.copy(alpha = 0.18f), Color.Transparent)
                        )
                    )
            )
        }

        Box(
            contentAlignment = Alignment.Center,
            modifier         = Modifier
                .size(160.dp)
                .clip(CircleShape)
                .background(DarkCard)
                .border(
                    width = 2.dp,
                    brush = Brush.linearGradient(
                        colors = listOf(AccentPrimary.copy(alpha = 0.8f), AccentSecondary.copy(alpha = 0.4f))
                    ),
                    shape = CircleShape
                )
                .shadow(elevation = 8.dp, shape = CircleShape)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text       = "$bpm",
                    color      = TextPrimary,
                    fontSize   = 60.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
                    textAlign  = TextAlign.Center
                )
                Text(
                    text          = "BPM",
                    color         = AccentPrimary,
                    fontSize      = 12.sp,
                    fontWeight    = FontWeight.Bold,
                    letterSpacing = 3.sp
                )
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────

@Composable
private fun TempoLabel(bpm: Int) {
    val label = when {
        bpm < 60  -> "Largo"
        bpm < 66  -> "Larghetto"
        bpm < 76  -> "Adagio"
        bpm < 108 -> "Andante"
        bpm < 120 -> "Moderato"
        bpm < 156 -> "Allegro"
        bpm < 176 -> "Vivace"
        bpm < 200 -> "Presto"
        bpm < 300 -> "Prestissimo"
        else      -> "Extreme"
    }
    Text(
        text          = label.uppercase(),
        color         = TextSecondary,
        fontSize      = 11.sp,
        fontWeight    = FontWeight.Medium,
        letterSpacing = 3.sp
    )
}

// ─────────────────────────────────────────────────────────────────────────────

@Composable
private fun BpmSlider(bpm: Int, onBpmChange: (Int) -> Unit) {
    Column(
        modifier            = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier              = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "$BPM_MIN",
                color      = TextSecondary,
                fontSize   = 11.sp,
                fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
            )
            Text(
                "$BPM_MAX",
                color      = TextSecondary,
                fontSize   = 11.sp,
                fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
            )
        }
        Slider(
            value         = bpm.toFloat(),
            onValueChange = { onBpmChange(it.toInt()) },
            valueRange    = BPM_MIN.toFloat()..BPM_MAX.toFloat(),
            modifier      = Modifier.fillMaxWidth(),
            colors        = SliderDefaults.colors(
                thumbColor         = AccentPrimary,
                activeTrackColor   = AccentPrimary,
                inactiveTrackColor = DarkCard,
                activeTickColor    = Color.Transparent,
                inactiveTickColor  = Color.Transparent
            )
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(-10, -1, +1, +10).forEach { delta ->
                val label = if (delta > 0) "+$delta" else "$delta"
                OutlinedButton(
                    onClick        = { onBpmChange(bpm + delta) },
                    modifier       = Modifier.height(32.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 0.dp),
                    shape          = RoundedCornerShape(8.dp),
                    border         = ButtonDefaults.outlinedButtonBorder.copy(width = 1.dp),
                    colors         = ButtonDefaults.outlinedButtonColors(
                        contentColor = TextPrimary
                    )
                ) {
                    Text(
                        label,
                        fontSize   = 12.sp,
                        fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                    )
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────

@Composable
private fun TimeSignatureRow(beatsPerMeasure: Int, onSelect: (Int) -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            "TIME SIGNATURE",
            color         = TextSecondary,
            fontSize      = 10.sp,
            letterSpacing = 2.sp
        )
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            listOf(2 to "2/4", 3 to "3/4", 4 to "4/4", 6 to "6/8").forEach { (beats, label) ->
                val selected = beats == beatsPerMeasure
                Box(
                    contentAlignment = Alignment.Center,
                    modifier         = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            if (selected)
                                Brush.linearGradient(listOf(AccentPrimary, AccentSecondary))
                            else
                                Brush.linearGradient(listOf(DarkCard, DarkCard))
                        )
                        .border(
                            1.dp,
                            if (selected) Color.Transparent else DarkBorder,
                            RoundedCornerShape(10.dp)
                        )
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication        = null
                        ) { onSelect(beats) }
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    Text(
                        text       = label,
                        color      = if (selected) Color.Black else TextSecondary,
                        fontSize   = 13.sp,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                        fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                    )
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────

@Composable
private fun ControlButtons(
    isPlaying:  Boolean,
    onPlayStop: () -> Unit,
    onTapTempo: () -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment     = Alignment.CenterVertically
    ) {
        OutlinedButton(
            onClick  = onTapTempo,
            modifier = Modifier
                .weight(1f)
                .height(56.dp),
            shape    = RoundedCornerShape(16.dp),
            border   = ButtonDefaults.outlinedButtonBorder.copy(width = 1.5.dp),
            colors   = ButtonDefaults.outlinedButtonColors(
                contentColor = TextPrimary
            )
        ) {
            Text(
                "TAP TEMPO",
                fontSize      = 13.sp,
                fontWeight    = FontWeight.Bold,
                letterSpacing = 1.sp
            )
        }

        val playScale by animateFloatAsState(
            targetValue   = if (isPlaying) 1.05f else 1f,
            animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
            label         = "play_scale"
        )

        Box(
            contentAlignment = Alignment.Center,
            modifier         = Modifier
                .size(72.dp)
                .scale(playScale)
                .clip(CircleShape)
                .background(
                    Brush.linearGradient(
                        colors = if (isPlaying)
                            listOf(StopStart, StopEnd)
                        else
                            listOf(AccentPrimary, AccentSecondary)
                    )
                )
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication        = null,
                    onClick           = onPlayStop
                )
        ) {
            Icon(
                imageVector        = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                contentDescription = if (isPlaying) "Stop" else "Play",
                tint               = Color.White,
                modifier           = Modifier.size(36.dp)
            )
        }
    }
}
