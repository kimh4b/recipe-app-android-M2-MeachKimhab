package com.recipe.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFFE85D04),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFDCC9),
    onPrimaryContainer = Color(0xFF5A1A00),
    secondary = Color(0xFF6D5E4B),
    secondaryContainer = Color(0xFFF5DFC7),
    background = Color(0xFFFFF8F5),
    surface = Color(0xFFFFFFFF),
    error = Color(0xFFBA1A1A)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFFFB680),
    onPrimary = Color(0xFF4E1B00),
    primaryContainer = Color(0xFF6E2C00),
    onPrimaryContainer = Color(0xFFFFDCC9),
    secondary = Color(0xFFD9C3AA),
    secondaryContainer = Color(0xFF544635),
    background = Color(0xFF1A1210),
    surface = Color(0xFF231F1D),
    error = Color(0xFFFFB4AB)
)

@Composable
fun RecipeAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}
