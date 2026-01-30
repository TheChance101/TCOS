package net.thechance.tcos.designsystem.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import net.thechance.tcos.designsystem.semanticToken.ColorScheme
import net.thechance.tcos.designsystem.semanticToken.Typography
import net.thechance.tcos.designsystem.semanticToken.defaultLightColors
import net.thechance.tcos.designsystem.semanticToken.defaultTypography

@Composable
fun TCOSTheme(
    colorScheme: ColorScheme = defaultLightColors,
    typography: Typography = defaultTypography,
    content: @Composable () -> Unit
){
    CompositionLocalProvider(
        LocalColor provides colorScheme,
        LocalTypography provides typography
    ) {
        content()
    }
}