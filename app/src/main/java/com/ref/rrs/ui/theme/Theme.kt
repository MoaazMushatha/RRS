package com.ref.rrs.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
<<<<<<< HEAD
import androidx.compose.material3.MaterialTheme
=======
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
>>>>>>> 8950330681d35b6522d065f45ea3c6befb050c39
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
<<<<<<< HEAD
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
=======
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = RrsOrange,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFF0E0),
    onPrimaryContainer = RrsGray900,

    secondary = RrsGray700,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFF3F4F6),

    background = RrsCream,
    onBackground = RrsGray900,

    surface = RrsSurface,
    onSurface = RrsGray900,

    error = RrsError,
    onError = Color.White,

    surfaceVariant = Color(0xFFF6F3F0),
    outline = Color(0xFFE6E2DE)
)

private val DarkColorScheme = darkColorScheme(
    primary = RrsOrangeDark,
    onPrimary = Color.Black,
    primaryContainer = Color(0xFF3A2A00),
    onPrimaryContainer = Color.White,

    secondary = RrsGray400,
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFF0B1220),

    background = RrsDarkBackground,
    onBackground = Color(0xFFE6EEF6),

    surface = RrsDarkSurface,
    onSurface = Color(0xFFE6EEF6),

    error = RrsError,
    onError = Color.Black,

    surfaceVariant = Color(0xFF111827),
    outline = Color(0xFF1F2937)
)

private val RrsShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
    large = androidx.compose.foundation.shape.RoundedCornerShape(24.dp)
>>>>>>> 8950330681d35b6522d065f45ea3c6befb050c39
)

@Composable
fun RRSTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
<<<<<<< HEAD
        typography = Typography,
=======
        typography = RrsTypography,
        shapes = RrsShapes,
>>>>>>> 8950330681d35b6522d065f45ea3c6befb050c39
        content = content
    )
}