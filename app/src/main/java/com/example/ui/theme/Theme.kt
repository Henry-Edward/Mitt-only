package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val RingeLightColorScheme = lightColorScheme(
    primary = HingePlum,
    onPrimary = Color.White,
    primaryContainer = HingePlumSoft,
    onPrimaryContainer = HingePlum,
    secondary = HingeRose,
    onSecondary = Color.White,
    secondaryContainer = HingeRoseSoft,
    onSecondaryContainer = HingePlum,
    tertiary = HingeGold,
    onTertiary = Color.White,
    tertiaryContainer = HingeGoldSoft,
    onTertiaryContainer = HingeCharcoal,
    background = HingeIvory,
    onBackground = HingeCharcoal,
    surface = HingeSurfaceWhite,
    onSurface = HingeCharcoal,
    surfaceVariant = HingeSurfaceMuted,
    onSurfaceVariant = HingeWarmGray,
    outline = HingeOutline,
    outlineVariant = HingeSurfaceMuted,
)

private val RingeDarkColorScheme = darkColorScheme(
    primary = HingeDarkPlum,
    onPrimary = HingePlum,
    primaryContainer = HingePlumLight,
    onPrimaryContainer = HingeDarkText,
    secondary = HingeDarkRose,
    onSecondary = HingePlum,
    secondaryContainer = Color(0xFF4F2233),
    onSecondaryContainer = HingeDarkText,
    tertiary = HingeGold,
    onTertiary = HingeCharcoal,
    tertiaryContainer = Color(0xFF3E3115),
    onTertiaryContainer = HingeGoldSoft,
    background = HingeDarkBg,
    onBackground = HingeDarkText,
    surface = HingeDarkSurface,
    onSurface = HingeDarkText,
    surfaceVariant = HingeDarkSurfaceVariant,
    onSurfaceVariant = HingeDarkMuted,
    outline = HingeDarkOutline,
    outlineVariant = HingeDarkSurfaceVariant,
)

val RingeShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun RingeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    isHebrew: Boolean = false,
    content: @Composable () -> Unit,
) {
    // Keep Hinge's iconic plum-on-warm-ivory aesthetic consistent across Android 5.1 through modern Android
    val colorScheme = if (darkTheme) RingeDarkColorScheme else RingeLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = ringeTypography(isHebrew = isHebrew),
        shapes = RingeShapes,
        content = content,
    )
}
