package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val WalletLightColorScheme =
  lightColorScheme(
    primary = BrandBlue,
    onPrimary = PureWhite,
    primaryContainer = BrandBlueLight,
    onPrimaryContainer = BrandBlueDeep,
    secondary = BrandYellow,
    onSecondary = OnBrandYellow,
    secondaryContainer = BrandYellowSoft,
    onSecondaryContainer = OnBrandYellow,
    tertiary = BrandBlueDark,
    onTertiary = PureWhite,
    background = AppBackground,
    onBackground = TextPrimary,
    surface = SurfaceWhite,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceMuted,
    onSurfaceVariant = TextSecondary,
    outline = BorderSubtle,
    error = DangerRed,
    onError = PureWhite,
    errorContainer = DangerRedSoft,
    onErrorContainer = DangerRed,
  )

private val WalletShapes =
  Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(24.dp),
  )

@Composable
fun PakPayTheme(content: @Composable () -> Unit) {
  MaterialTheme(
    colorScheme = WalletLightColorScheme,
    typography = Typography,
    shapes = WalletShapes,
    content = content,
  )
}
