package net.thechance.tcos.designsystem.component.selectable

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.thechance.tcos.designsystem.theme.TCOSTheme
import net.thechance.tcos.designsystem.theme.Theme
import net.thechance.tcos.designsystem.vectors.checkMark

@Composable
fun CheckBox(
    isChecked: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    borderColorChecked: Color = Theme.color.primary,
    borderColorUnChecked: Color = Theme.color.shadeTertiary,
    borderColorDisabled: Color = Theme.color.disable,
    containerColorChecked: Color = Theme.color.primary,
    containerColorUnChecked: Color = Theme.color.background,
    containerColorDisabled: Color = Theme.color.disable,
    iconColorChecked: Color = Theme.color.onPrimary,
    iconColorUnChecked: Color = Color.Transparent,
    iconColorDisabled: Color = Theme.color.onDisable,
){
    val borderColor = if (!isEnabled) {
        borderColorDisabled
    } else if (isChecked) {
        borderColorChecked
    } else {
        borderColorUnChecked
    }

    val containerColor = if (!isEnabled) {
        containerColorDisabled
    } else if (isChecked) {
        containerColorChecked
    } else {
        containerColorUnChecked
    }

    val iconColor = if (!isEnabled) {
        iconColorDisabled
    } else if (isChecked) {
        iconColorChecked
    } else {
        iconColorUnChecked
    }

    Box(
        modifier = modifier.size(Theme.size.tiny)
            .clip(Theme.corners.small)
            .background(containerColor)
            .border(
                width = 1.dp,
                shape = Theme.corners.small,
                color = borderColor
            )
            .clickable(enabled = isEnabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ){
        Box(
            modifier = Modifier.size(Theme.size.mini)
                .clip(Theme.corners.xSmall)
                .background(iconColor)
        )
    }
}

@Preview
@Composable
private fun CheckBoxPreview(){
    TCOSTheme {
        var isChecked: Boolean by remember { mutableStateOf(false) }
        CheckBox(
            isChecked = isChecked,
            onClick = { isChecked = !isChecked }
        )
    }
}