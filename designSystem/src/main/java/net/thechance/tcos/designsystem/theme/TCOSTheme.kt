package net.thechance.tcos.designsystem.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import net.thechance.tcos.designsystem.semanticToken.ColorScheme
import net.thechance.tcos.designsystem.semanticToken.defaultLightColors

@Composable
fun TCOSTheme(
    colorScheme: ColorScheme = defaultLightColors,
    content: @Composable () -> Unit
){
    CompositionLocalProvider(
        LocalColor provides colorScheme
    ) {
        content()
    }
}