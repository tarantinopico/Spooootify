package com.spotifyclone.ios.presentation.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = IOSBlueDark,
    background = IOSBackgroundDark,
    surface = IOSSurfaceDark,
    onPrimary = IOSTextDark,
    onBackground = IOSTextDark,
    onSurface = IOSTextDark,
    onSecondary = IOSSecondaryTextDark
)

private val LightColorScheme = lightColorScheme(
    primary = IOSBlueLight,
    background = IOSBackgroundLight,
    surface = IOSSurfaceLight,
    onPrimary = IOSTextLight,
    onBackground = IOSTextLight,
    onSurface = IOSTextLight,
    onSecondary = IOSSecondaryTextLight
)

@Composable
fun IOSTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = android.graphics.Color.TRANSPARENT
            window.navigationBarColor = android.graphics.Color.TRANSPARENT
            WindowCompat.setDecorFitsSystemWindows(window, false)
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = IOSTypography,
        content = content
    )
}
