package com.ryo.metronome.ui.theme

import androidx.compose.ui.graphics.Color

// ═════════════════════════════════════════════════════════════════════════════
// 🎨 RAW PALETTE  ← Define every unique hex value ONCE here
//    Change a hex here and it updates everywhere that uses it below
// ═════════════════════════════════════════════════════════════════════════════
private val Cyan400    = Color(0xFF00E5FF)   // bright cyan
private val Blue700    = Color(0xFF007CD9)   // mid blue
private val Navy900    = Color(0xFF02196B)   // deep navy
private val Orange400  = Color(0xFFFF8C42)   // warm orange
private val Orange500  = Color(0xFFFC6707)   // deeper orange
private val Purple950  = Color(0xFF0F001A)   // near-black purple
private val Purple900  = Color(0xFF22013A)   // dark purple
private val Ink950     = Color(0xFF070A13)   // near-black blue-ink
private val Ink900     = Color(0xFF09101E)   // slightly lighter ink
private val Charcoal   = Color(0xFF0A0A0A)   // pure near-black
private val OffWhite   = Color(0xFFEEEEEE)   // primary text white

// ═════════════════════════════════════════════════════════════════════════════
// 🏷️ SEMANTIC NAMES  ← Use these throughout the app, never the raw ones above
//    To change the look, only edit the raw palette section above
// ═════════════════════════════════════════════════════════════════════════════

// ─── Background Gradient ─────────────────────────────────────────────────────
val GradientTop    = Ink950    // very top of screen
val GradientMid    = Ink900    // centre of screen
val GradientBottom = Ink950    // very bottom of screen

// ─── Surface Colors ───────────────────────────────────────────────────────────
val DarkBackground = Charcoal  // app background fallback
val DarkSurface    = Blue700   // subtle surface lift
val DarkCard       = Purple950 // BPM circle + button fills
val DarkBorder     = Blue700   // unselected time-sig borders

// ─── Accent Colors ────────────────────────────────────────────────────────────
val AccentPrimary   = Cyan400   // main accent (play button, BPM ring, slider)
val AccentSecondary = Navy900   // secondary accent (gradient pair, tap tempo)
val AccentGlow      = Orange400 // glow ring behind BPM circle when playing

// ─── Text Colors ──────────────────────────────────────────────────────────────
val TextPrimary   = OffWhite   // BPM number, headings
val TextSecondary = Orange400  // labels, tempo name, range numbers

// ─── Beat Dot Colors ──────────────────────────────────────────────────────────
val BeatAccent   = Cyan400    // beat 1 (accent) when active
val BeatActive   = Orange400  // other beats when active
val BeatInactive = Purple900  // all dots when stopped

// ─── Stop Button Colors ───────────────────────────────────────────────────────
val StopStart = Orange500  // stop button gradient start
val StopEnd   = Orange500  // stop button gradient end

// ─── Legacy Aliases (do not delete) ──────────────────────────────────────────
val AccentOrange = AccentPrimary
val AccentAmber  = AccentSecondary
