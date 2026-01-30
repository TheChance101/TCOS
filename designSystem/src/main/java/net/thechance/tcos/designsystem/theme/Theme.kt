package net.thechance.tcos.designsystem.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import net.thechance.tcos.designsystem.semanticToken.ColorScheme

object Theme {
    val color: ColorScheme
        @Composable @ReadOnlyComposable get() = LocalColor.current
}