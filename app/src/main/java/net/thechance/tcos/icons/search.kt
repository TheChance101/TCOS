package net.thechance.tcos.icons

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

val Search: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
    ImageVector.Builder(
        name = "Search",
        defaultWidth = 28.dp,
        defaultHeight = 28.dp,
        viewportWidth = 28f,
        viewportHeight = 28f
    ).apply {
        path(
            fill = SolidColor(Color(0xFF717779)),
            pathFillType = PathFillType.EvenOdd
        ) {
            moveTo(12.833f, 1.459f)
            curveTo(6.551f, 1.459f, 1.458f, 6.551f, 1.458f, 12.833f)
            curveTo(1.458f, 19.116f, 6.551f, 24.208f, 12.833f, 24.208f)
            curveTo(15.66f, 24.208f, 18.245f, 23.178f, 20.234f, 21.472f)
            lineTo(25.048f, 26.286f)
            curveTo(25.39f, 26.627f, 25.944f, 26.627f, 26.285f, 26.286f)
            curveTo(26.627f, 25.944f, 26.627f, 25.39f, 26.285f, 25.048f)
            lineTo(21.472f, 20.234f)
            curveTo(23.178f, 18.245f, 24.208f, 15.66f, 24.208f, 12.833f)
            curveTo(24.208f, 6.551f, 19.116f, 1.459f, 12.833f, 1.459f)
            close()
            moveTo(3.208f, 12.833f)
            curveTo(3.208f, 7.518f, 7.518f, 3.208f, 12.833f, 3.208f)
            curveTo(18.149f, 3.208f, 22.458f, 7.518f, 22.458f, 12.833f)
            curveTo(22.458f, 18.149f, 18.149f, 22.458f, 12.833f, 22.458f)
            curveTo(7.518f, 22.458f, 3.208f, 18.149f, 3.208f, 12.833f)
            close()
        }
    }.build()
}

@Preview
@Composable
private fun SearchPreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = Search, contentDescription = null)
    }
}


val SearchFilled: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
    ImageVector.Builder(
        name = "SearchFilled",
        defaultWidth = 28.dp,
        defaultHeight = 28.dp,
        viewportWidth = 28f,
        viewportHeight = 28f
    ).apply {
        path(
            fill = SolidColor(Color(0xFF1A729E)),
            pathFillType = PathFillType.EvenOdd
        ) {
            moveTo(12.833f, 1.167f)
            curveTo(6.39f, 1.167f, 1.167f, 6.39f, 1.167f, 12.833f)
            curveTo(1.167f, 19.277f, 6.39f, 24.5f, 12.833f, 24.5f)
            curveTo(15.635f, 24.5f, 18.206f, 23.513f, 20.217f, 21.867f)
            lineTo(24.842f, 26.492f)
            curveTo(25.297f, 26.947f, 26.036f, 26.947f, 26.492f, 26.492f)
            curveTo(26.947f, 26.036f, 26.947f, 25.297f, 26.492f, 24.842f)
            lineTo(21.867f, 20.217f)
            curveTo(23.513f, 18.206f, 24.5f, 15.635f, 24.5f, 12.833f)
            curveTo(24.5f, 6.39f, 19.277f, 1.167f, 12.833f, 1.167f)
            close()
            moveTo(3.5f, 12.833f)
            curveTo(3.5f, 7.679f, 7.679f, 3.5f, 12.833f, 3.5f)
            curveTo(17.988f, 3.5f, 22.167f, 7.679f, 22.167f, 12.833f)
            curveTo(22.167f, 17.988f, 17.988f, 22.167f, 12.833f, 22.167f)
            curveTo(7.679f, 22.167f, 3.5f, 17.988f, 3.5f, 12.833f)
            close()
        }
    }.build()
}

@Preview
@Composable
private fun SearchFilledPreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = SearchFilled, contentDescription = null)
    }
}