package com.example.roteless30days.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val LightColors = lightColorScheme(
    primary = Color(0xFF175A58), onPrimary = Color.White,
    primaryContainer = Color(0xFFC9ECE7), onPrimaryContainer = Color(0xFF163943),
    background = Color(0xFFF6FBFA), onBackground = Color(0xFF142D33),
    surface = Color(0xFFF6FBFA), onSurface = Color(0xFF142D33),
    surfaceVariant = Color(0xFFE0EEEC), onSurfaceVariant = Color(0xFF28454A)
)
private val DarkColors = darkColorScheme(
    primary = Color(0xFFA7E4D9), onPrimary = Color(0xFF163943),
    primaryContainer = Color(0xFF234A53), onPrimaryContainer = Color(0xFFE0F4F1),
    background = Color(0xFF101D21), onBackground = Color(0xFFE0F4F1),
    surface = Color(0xFF101D21), onSurface = Color(0xFFE0F4F1),
    surfaceVariant = Color(0xFF20343A), onSurfaceVariant = Color(0xFFC9E1DE)
)
private val AiTypography = Typography(
    headlineSmall = TextStyle(fontWeight = FontWeight.Bold, fontSize = 24.sp, lineHeight = 30.sp),
    bodyLarge = TextStyle(fontSize = 16.sp, lineHeight = 24.sp),
    labelLarge = TextStyle(fontWeight = FontWeight.Medium, fontSize = 14.sp)
)
private val AiShapes = Shapes(medium = RoundedCornerShape(16.dp), large = RoundedCornerShape(20.dp))

@Composable
fun AiTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    // Палитру выбираем по режиму системы, а шрифты и формы общие для обеих тем.
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = AiTypography,
        shapes = AiShapes,
        content = content
    )
}
