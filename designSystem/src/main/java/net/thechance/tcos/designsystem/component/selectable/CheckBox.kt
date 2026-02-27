package net.thechance.tcos.designsystem.component.selectable

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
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
    colors: CheckBoxColors = defaultCheckBoxColors()
){

    val borderColor by animateColorAsState(
        targetValue = if (!isEnabled) {
            colors.borderDisabled
        } else if (status != CheckBoxStatus.UN_CHECKED) {
            colors.borderChecked
        } else {
            colors.borderUnChecked
        }
    )

    val containerColor by animateColorAsState(
        targetValue = if (!isEnabled) {
            colors.containerDisabled
        } else if (status != CheckBoxStatus.UN_CHECKED) {
            colors.containerChecked
        } else {
            colors.containerUnChecked
        }
    )

    val iconColor by animateColorAsState(
        targetValue = if (!isEnabled) {
            colors.iconDisabled
        } else if (status != CheckBoxStatus.UN_CHECKED) {
            colors.iconChecked
        } else {
            colors.iconUnChecked
        }
    )

    val icon: ImageVector? = when(status){
        CheckBoxStatus.CHECKED -> CheckMark
        CheckBoxStatus.UN_CHECKED -> null
        CheckBoxStatus.INDETERMINATE -> Indeterminate
    }

    Box(
        modifier = modifier.size(Theme.size.tiny)
            .clip(Theme.corners.small)
            .drawBehind{
                drawRect(containerColor)
                drawRoundRect(
                    color = borderColor,
                    cornerRadius = CornerRadius(4.dp.toPx()),
                    style = Stroke(width = 1.dp.toPx())
                )
            }
            .clickable(enabled = isEnabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ){
        icon?.let {
            Image(
                imageVector = icon,
                contentDescription = "${status.name} icon",
                modifier = Modifier.size(Theme.size.mini)
                    .graphicsLayer { colorFilter = ColorFilter.tint(iconColor) }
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