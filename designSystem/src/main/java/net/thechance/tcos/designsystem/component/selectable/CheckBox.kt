package net.thechance.tcos.designsystem.component.selectable

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.thechance.tcos.designsystem.theme.TCOSTheme
import net.thechance.tcos.designsystem.theme.Theme
import net.thechance.tcos.designsystem.vectors.CheckMark
import net.thechance.tcos.designsystem.vectors.Indeterminate

@Composable
fun CheckBox(
    status: CheckBoxStatus,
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
    } else if (status != CheckBoxStatus.UN_CHECKED) {
        borderColorChecked
    } else {
        borderColorUnChecked
    }

    val containerColor = if (!isEnabled) {
        containerColorDisabled
    } else if (status != CheckBoxStatus.UN_CHECKED) {
        containerColorChecked
    } else {
        containerColorUnChecked
    }

    val iconColor = if (!isEnabled) {
        iconColorDisabled
    } else if (status != CheckBoxStatus.UN_CHECKED) {
        iconColorChecked
    } else {
        iconColorUnChecked
    }

    val icon: ImageVector? = when(status){
        CheckBoxStatus.CHECKED -> CheckMark
        CheckBoxStatus.UN_CHECKED -> null
        CheckBoxStatus.INDETERMINATE -> Indeterminate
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
        icon?.let {
            Image(
                imageVector = icon,
                contentDescription = "${status.name} icon",
                colorFilter = ColorFilter.tint(iconColor),
                modifier = Modifier.size(Theme.size.mini)
            )
        }

    }
}

@Preview
@Composable
private fun CheckBoxPreview(){
    TCOSTheme {
        var checkBoxStatus: CheckBoxStatus by remember { mutableStateOf(CheckBoxStatus.UN_CHECKED) }
        CheckBox(
            status = checkBoxStatus,
            onClick = {
                checkBoxStatus = if(checkBoxStatus == CheckBoxStatus.CHECKED){
                    CheckBoxStatus.UN_CHECKED
                } else {
                    CheckBoxStatus.CHECKED
                }
            },
        )
    }
}