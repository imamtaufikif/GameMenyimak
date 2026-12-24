package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val SunnyLightColorScheme = lightColorScheme(
    primary = TealPrimary,
    onPrimary = PureWhite,
    primaryContainer = TealLightContainer,
    onPrimaryContainer = TealOnContainer,
    secondary = SunnyOrange,
    onSecondary = PureWhite,
    secondaryContainer = SunnyOrangeContainer,
    onSecondaryContainer = SunnyOrangeOnContainer,
    tertiary = ThemeMixColor,
    onTertiary = PureWhite,
    tertiaryContainer = ThemeMixBg,
    onTertiaryContainer = ThemeMixDark,
    background = WarmCream,
    onBackground = InkPrimary,
    surface = PureWhite,
    onSurface = InkPrimary,
    surfaceVariant = WarmCreamSubtle,
    onSurfaceVariant = InkSecondary,
    outline = SoftOutline,
    outlineVariant = SoftOutline,
    error = TryAgainCoral,
    onError = PureWhite,
    errorContainer = TryAgainCoralBg,
    onErrorContainer = TryAgainCoralDark
)

private val PlayfulShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

@Composable
fun ListeningFlashcardTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = SunnyLightColorScheme,
        typography = Typography,
        shapes = PlayfulShapes,
        content = content
    )
}
