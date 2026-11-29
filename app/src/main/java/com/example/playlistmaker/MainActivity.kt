package com.example.playlistmaker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.core.content.edit
import androidx.core.view.WindowCompat
import androidx.navigation.compose.rememberNavController
import com.example.playlistmaker.ui.theme.PlaylistMakerTheme

private const val PREFS_NAME = "playlist_maker_prefs"
private const val KEY_DARK_THEME = "dark_theme"

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)

        setContent {
            val systemDark = isSystemInDarkTheme()
            var savedTheme by remember {
                mutableStateOf(
                    if (prefs.contains(KEY_DARK_THEME)) {
                        prefs.getBoolean(KEY_DARK_THEME, false)
                    } else {
                        null
                    }
                )
            }
            val darkTheme = savedTheme ?: systemDark

            SideEffect {
                WindowCompat.getInsetsController(window, window.decorView)
                    .isAppearanceLightStatusBars = !darkTheme
            }

            PlaylistMakerTheme(darkTheme = darkTheme) {
                val navController = rememberNavController()
                PlaylistHost(
                    navController = navController,
                    darkTheme = darkTheme,
                    onDarkThemeChange = { isDark ->
                        savedTheme = isDark
                        prefs.edit { putBoolean(KEY_DARK_THEME, isDark) }
                    }
                )
            }
        }
    }
}
