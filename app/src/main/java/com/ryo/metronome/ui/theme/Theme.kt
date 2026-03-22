package com.ryo.metronome.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val RyoDarkColorScheme = darkColorScheme(
    primary          = AccentPrimary,
    secondary        = AccentSecondary,
    background       = DarkBackground,
    surface          = DarkSurface,
    surfaceVariant   = DarkCard,
    onPrimary        = TextPrimary,
    onSecondary      = DarkBackground,
    onBackground     = TextPrimary,
    onSurface        = TextPrimary,
    onSurfaceVariant = TextSecondary,
    outline          = DarkBorder
)

@Composable
fun RyoMetronomeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = RyoDarkColorScheme,
        typography  = Typography,
        content     = content
    )
}
