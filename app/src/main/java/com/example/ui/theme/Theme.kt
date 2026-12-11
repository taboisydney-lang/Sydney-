package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = KenyaGreen,
    onPrimary = CrispWhite,
    primaryContainer = KenyaGreenSoft,
    onPrimaryContainer = KenyaGreenDark,
    secondary = JetBlack,
    onSecondary = CrispWhite,
    secondaryContainer = ColorTokens.NeutralChipLight,
    onSecondaryContainer = JetBlack,
    tertiary = VerdictCaution,
    onTertiary = CrispWhite,
    tertiaryContainer = VerdictCautionBg,
    onTertiaryContainer = JetBlack,
    error = VerdictScam,
    onError = CrispWhite,
    errorContainer = VerdictScamBg,
    onErrorContainer = VerdictScam,
    background = OffWhiteBg,
    onBackground = JetBlack,
    surface = CrispWhite,
    onSurface = JetBlack,
    surfaceVariant = ColorTokens.NeutralSurfaceVariantLight,
    onSurfaceVariant = SlateMuted,
    outline = SurfaceBorder,
    outlineVariant = SurfaceBorder
)

private val DarkColorScheme = darkColorScheme(
    primary = KenyaGreenBright,
    onPrimary = CrispWhite,
    primaryContainer = KenyaGreenSoftDark,
    onPrimaryContainer = CrispWhite,
    secondary = CrispWhite,
    onSecondary = JetBlack,
    secondaryContainer = DarkSurfaceVariant,
    onSecondaryContainer = CrispWhite,
    tertiary = VerdictCaution,
    onTertiary = JetBlack,
    tertiaryContainer = ColorTokens.CautionDarkBg,
    onTertiaryContainer = VerdictCautionBg,
    error = VerdictScam,
    onError = CrispWhite,
    errorContainer = ColorTokens.ScamDarkBg,
    onErrorContainer = VerdictScamBg,
    background = DarkBg,
    onBackground = CrispWhite,
    surface = DarkSurface,
    onSurface = CrispWhite,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = ColorTokens.DarkMutedText,
    outline = DarkBorder,
    outlineVariant = DarkBorder
)

private object ColorTokens {
    val NeutralChipLight = androidx.compose.ui.graphics.Color(0xFFEAF0EC)
    val NeutralSurfaceVariantLight = androidx.compose.ui.graphics.Color(0xFFEDF3EF)
    val CautionDarkBg = androidx.compose.ui.graphics.Color(0xFF3A2807)
    val ScamDarkBg = androidx.compose.ui.graphics.Color(0xFF3C1412)
    val DarkMutedText = androidx.compose.ui.graphics.Color(0xFFA7B7AF)
}

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun LegitCheckTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
