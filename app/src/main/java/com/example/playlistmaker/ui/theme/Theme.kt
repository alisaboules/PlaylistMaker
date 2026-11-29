package com.example.playlistmaker.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = Blue,
    background = LightBackground,
    surface = LightBackground,
    onBackground = LightText,
    onSurfaceVariant = LightSurfaceIcon,
    surfaceVariant = LightSurfaceVariant,
    surfaceTint = LightSurfaceTint,
    surfaceDim = LightSurfaceDim,
    surfaceBright = LightSurfaceBright
)

private val DarkColorScheme = darkColorScheme(
    primary = Blue,
    background = DarkBackground,
    surface = DarkBackground,
    onBackground = DarkText,
    onSurfaceVariant = DarkSurfaceIcon,
    surfaceVariant = DarkSurfaceVariant,
    surfaceTint = DarkSurfaceTint,
    surfaceDim = DarkSurfaceDim,
    surfaceBright = DarkSurfaceBright
)

@Composable
fun PlaylistMakerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content,
        typography = Typography
    )
}