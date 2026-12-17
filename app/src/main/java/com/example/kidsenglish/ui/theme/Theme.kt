package com.example.kidsenglish.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val SkyBlue = Color(0xFF29B6F6)
val DeepBlue = Color(0xFF0288D1)
val SunnyYellow = Color(0xFFFFCA28)
val MintGreen = Color(0xFF66BB6A)
val CoralRed = Color(0xFFEF5350)
val SoftCream = Color(0xFFFFFBF2)
val LavenderPurple = Color(0xFFAB47BC)
val WarmOrange = Color(0xFFFFA726)

private val KidsColorScheme = lightColorScheme(
    primary = DeepBlue,
    onPrimary = Color.White,
    secondary = WarmOrange,
    onSecondary = Color.White,
    tertiary = MintGreen,
    background = SoftCream,
    surface = Color.White,
    onBackground = Color(0xFF263238),
    onSurface = Color(0xFF263238)
)

@Composable
fun KidsEnglishTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = KidsColorScheme,
        content = content
    )
}
