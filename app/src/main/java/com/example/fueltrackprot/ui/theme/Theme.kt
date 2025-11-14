package com.example.fueltrackprot.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView

private val LightColors = lightColorScheme(
    primary = FT_GreenPrimary,
    onPrimary = FT_GreenOn,
    primaryContainer = FT_GreenLight,
    onPrimaryContainer = FT_GreenOn,
    secondary = FT_Secondary,
    tertiary = FT_Tertiary,
    background = FT_Background,
    surface = FT_Surface,
    surfaceVariant = FT_SurfaceAlt,
    error = FT_Error
)

private val DarkColors = darkColorScheme(
    primary = FT_GreenLight,
    onPrimary = FT_GreenOn,
    secondary = FT_Secondary,
    tertiary = FT_Tertiary
)

@Composable
fun FuelTrackTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            (view.context as? Activity)?.window?.statusBarColor = colorScheme.background.toArgb()
        }
    }
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(
            displayLarge = Typography().displayLarge,
            headlineLarge = Typography().headlineLarge,
            titleLarge = Typography().titleLarge,
            labelLarge = Typography().labelLarge,
            bodyLarge = Typography().bodyLarge
        ),
        content = content
    )
}
