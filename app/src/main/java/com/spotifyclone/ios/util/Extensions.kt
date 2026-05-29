package com.spotifyclone.ios.util

import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp

fun Modifier.iosBackgroundBlur(
    lightColor: Color = Color(0xCCFFFFFF),
    darkColor: Color = Color(0xCC1C1C1E),
    isSystemInDarkTheme: Boolean
): Modifier {
    val fallbackColor = if (isSystemInDarkTheme) darkColor else lightColor
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        this.blur(30.dp).background(fallbackColor.copy(alpha = 0.5f))
    } else {
        this.background(fallbackColor)
    }
}
