package com.example.californiafishcompendium.ui.theme

import android.app.Activity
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

// California Fish Compendium Light Color Scheme
private val LightColorScheme = lightColorScheme(
    primary = OceanTeal,
    onPrimary = TextOnPrimary,
    primaryContainer = OceanTealLight,
    onPrimaryContainer = DeepOcean,
    
    secondary = CoralOrange,
    onSecondary = TextOnSecondary,
    secondaryContainer = CoralOrangeLight,
    onSecondaryContainer = DeepOcean,
    
    tertiary = GoldenSun,
    onTertiary = DeepOcean,
    tertiaryContainer = GoldenSunLight,
    onTertiaryContainer = DeepOcean,
    
    background = SandyCreamLight,
    onBackground = TextPrimary,
    
    surface = CardWhite,
    onSurface = TextPrimary,
    surfaceVariant = SandyCream,
    onSurfaceVariant = TextSecondary,
    
    outline = DividerColor,
    outlineVariant = SandyCreamDark,
    
    error = ErrorRed,
    onError = TextOnPrimary,
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002)
)

// California Fish Compendium Dark Color Scheme
private val DarkColorScheme = darkColorScheme(
    primary = OceanTealLight,
    onPrimary = DeepOcean,
    primaryContainer = OceanTealDark,
    onPrimaryContainer = OceanBlue,
    
    secondary = CoralOrangeLight,
    onSecondary = DeepOcean,
    secondaryContainer = CoralOrangeDark,
    onSecondaryContainer = CoralOrangeLight,
    
    tertiary = GoldenSunLight,
    onTertiary = DeepOcean,
    tertiaryContainer = GoldenSunDark,
    onTertiaryContainer = GoldenSunLight,
    
    background = DarkBackground,
    onBackground = TextOnPrimary,
    
    surface = DarkSurface,
    onSurface = TextOnPrimary,
    surfaceVariant = DarkCard,
    onSurfaceVariant = TextSecondary,
    
    outline = TextSecondary,
    outlineVariant = DarkCard,
    
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6)
)

@Composable
fun CaliforniaFishCompendiumTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}