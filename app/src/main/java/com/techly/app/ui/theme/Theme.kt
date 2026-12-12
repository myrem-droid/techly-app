package com.techly.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val TechlyDarkColors = darkColorScheme(
    primary = TechlyPrimary,
    secondary = TechlySecondary,
    background = TechlyBackground,
    surface = TechlySurface,
    surfaceVariant = TechlySurfaceVariant,
    onBackground = TechlyText,
    onSurface = TechlyText
)

@Composable
fun TechlyTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = TechlyDarkColors,
        typography = MaterialTheme.typography,
        content = content
    )
}
