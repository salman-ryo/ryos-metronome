package com.ryo.metronome

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.ryo.metronome.ui.screens.MetronomeScreen
import com.ryo.metronome.ui.theme.RyoMetronomeTheme

class MainActivity : ComponentActivity() {

    private val viewModel: MetronomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // ✅ Force status bar icons to WHITE (visible on dark background)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        WindowInsetsControllerCompat(window, window.decorView).apply {
            isAppearanceLightStatusBars     = false  // false = white icons
            isAppearanceLightNavigationBars = false  // false = white nav icons
        }

        setContent {
            RyoMetronomeTheme {
                MetronomeScreen(viewModel = viewModel)
            }
        }
    }
}
