package com.fritorun.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = TigerOrange,
    onPrimary = White,
    primaryContainer = TigerOrange.copy(alpha = 0.1f),
    onPrimaryContainer = TigerOrange,
    secondary = DustyGrape,
    onSecondary = White,
    secondaryContainer = DustyGrape.copy(alpha = 0.1f),
    onSecondaryContainer = DustyGrape,
    tertiary = Jasmine,
    onTertiary = Black,
    tertiaryContainer = Jasmine.copy(alpha = 0.3f),
    onTertiaryContainer = Black,
    background = White,
    onBackground = Black,
    surface = White,
    onSurface = Black,
    surfaceVariant = LightGray,
    onSurfaceVariant = DarkGray,
    outline = MediumGray,
    outlineVariant = LightGray,
    error = WarningRed,
    onError = White
)

@Composable
fun FritoRunTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        shapes = Shapes,
        content = content
    )
}
