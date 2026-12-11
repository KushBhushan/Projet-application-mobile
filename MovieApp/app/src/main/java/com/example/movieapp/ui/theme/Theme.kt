package com.example.movieapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val PurpleColorScheme = darkColorScheme(
    primary = PurplePrimary,
    background = PurpleBackground,
    surface = PurpleSurface,
    surfaceVariant = PurpleSurface,
    onPrimary = PurpleBackground,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    onSurfaceVariant = TextSecondary,
    error = ErrorColor
)

private val BlueColorScheme = darkColorScheme(
    primary = BluePrimary,
    background = BlueBackground,
    surface = BlueSurface,
    surfaceVariant = BlueSurface,
    onPrimary = BlueBackground,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    onSurfaceVariant = TextSecondary,
    error = ErrorColor
)

@Composable
fun MovieAppTheme(
    isPurple: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (isPurple) {
        PurpleColorScheme
    } else {
        BlueColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}