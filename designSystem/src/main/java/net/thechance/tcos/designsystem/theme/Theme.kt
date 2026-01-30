package net.thechance.tcos.designsystem.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import net.thechance.tcos.designsystem.semanticToken.ColorScheme
import net.thechance.tcos.designsystem.semanticToken.Typography

object Theme {
    val color: ColorScheme
        @Composable @ReadOnlyComposable get() = LocalColor.current

    val typography: Typography
        @Composable @ReadOnlyComposable get() = LocalTypography.current
}