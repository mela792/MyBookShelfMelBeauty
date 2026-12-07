package com.example.melbeauty.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// Colores para el tema claro de BeautyMap
private val LightColorScheme = lightColorScheme(
    primary = RosaSuave,
    secondary = RosaClaro,
    tertiary = RosaSuave,
    background = Blanco,
    surface = Blanco,
    onPrimary = TextoOscuro,
    onSecondary = TextoOscuro,
    onBackground = TextoOscuro,
    onSurface = TextoOscuro
)

// Mantenemos la misma identidad visual
private val DarkColorScheme = darkColorScheme(
    primary = RosaSuave,
    secondary = RosaClaro,
    tertiary = RosaSuave,
    background = Blanco,
    surface = Blanco,
    onPrimary = TextoOscuro,
    onSecondary = TextoOscuro,
    onBackground = TextoOscuro,
    onSurface = TextoOscuro
)

@Composable
fun MelBeautyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = LightColorScheme

    val view = LocalView.current
    val context = LocalContext.current

    if (!view.isInEditMode) {
        androidx.compose.runtime.SideEffect {
            val window = (context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view)
                .isAppearanceLightStatusBars = true
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
