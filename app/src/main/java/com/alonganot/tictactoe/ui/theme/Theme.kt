package com.alonganot.tictactoe.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// primary is O's blue and tertiary is X's red.
private val DarkColorScheme = darkColorScheme(
    primary = OBlueDark,
    onPrimary = DarkBackground,
    tertiary = XRed,
    background = DarkBackground,
    surfaceContainer = DarkCard,
    outlineVariant = DarkGridLine,
)

private val LightColorScheme = lightColorScheme(
    primary = OBlue,
    onPrimary = Color.White,
    tertiary = XRed,
    background = LightBackground,
    surfaceContainer = LightCard,
    outlineVariant = LightGridLine,
)

// No dynamic color: the red and blue must look the same on every device.
@Composable
fun TicTacToeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
