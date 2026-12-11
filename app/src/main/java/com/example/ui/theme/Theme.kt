package com.example.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

val ModuYouShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

/**
 * Couleurs Material You du système en sombre, avec des conteneurs sobres : depuis Android 16
 * (Material Expressive), les conteneurs « primary » et « tertiary » du thème sombre sont très
 * vifs (vert ou cyan fluo selon le fond d’écran), ce qui rend criardes les grandes cartes
 * d’Andromate. On reprend la teinte 30 / 90 des accents, comme le thème sombre classique.
 */
fun calmDynamicDarkColorScheme(context: android.content.Context): androidx.compose.material3.ColorScheme {
    val base = dynamicDarkColorScheme(context)
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return base
    fun c(id: Int) = androidx.compose.ui.graphics.Color(context.getColor(id))
    return base.copy(
        primaryContainer = c(android.R.color.system_accent1_700),
        onPrimaryContainer = c(android.R.color.system_accent1_100),
        secondaryContainer = c(android.R.color.system_accent2_700),
        onSecondaryContainer = c(android.R.color.system_accent2_100),
        tertiaryContainer = c(android.R.color.system_accent3_700),
        onTertiaryContainer = c(android.R.color.system_accent3_100)
    )
}

@Composable
fun ModuYouTheme(
    themeSettings: ThemeSettings = ThemeSettings(),
    content: @Composable () -> Unit
) {
    val systemDark = isSystemInDarkTheme()
    val useDarkTheme = when (themeSettings.themeMode) {
        ThemeMode.SYSTEM -> systemDark
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    val colorScheme = when {
        themeSettings.dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (useDarkTheme) calmDynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        else -> paletteColorScheme(themeSettings.fallbackPalette, useDarkTheme)
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !useDarkTheme
                WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = !useDarkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = ModuYouShapes,
        content = content
    )
}
