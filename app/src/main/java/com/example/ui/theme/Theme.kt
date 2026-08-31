package com.example.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = BizuPrimary,
    onPrimary = Color.Black,
    primaryContainer = BizuContainer,
    onPrimaryContainer = BizuText,
    secondary = VoltPrimary,
    onSecondary = Color.Black,
    secondaryContainer = VoltContainer,
    onSecondaryContainer = VoltText,
    tertiary = VoltSecondary,
    onTertiary = Color.White,
    background = GlassBackgroundBase,
    onBackground = GlassTextPrimary,
    surface = GlassSurface,
    onSurface = GlassTextPrimary,
    surfaceVariant = GlassSurfaceVariant,
    onSurfaceVariant = GlassTextSecondary
)

private val LightColorScheme = darkColorScheme( // Keep frosted glass dark theme consistent
    primary = BizuPrimary,
    onPrimary = Color.Black,
    primaryContainer = BizuContainer,
    onPrimaryContainer = BizuText,
    secondary = VoltPrimary,
    onSecondary = Color.Black,
    secondaryContainer = VoltContainer,
    onSecondaryContainer = VoltText,
    tertiary = VoltSecondary,
    onTertiary = Color.White,
    background = GlassBackgroundBase,
    onBackground = GlassTextPrimary,
    surface = GlassSurface,
    onSurface = GlassTextPrimary,
    surfaceVariant = GlassSurfaceVariant,
    onSurfaceVariant = GlassTextSecondary
)

@Composable
fun BizuxVoltTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = DarkColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                val insetsController = WindowCompat.getInsetsController(window, view)
                insetsController.isAppearanceLightStatusBars = false
                insetsController.isAppearanceLightNavigationBars = false
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
