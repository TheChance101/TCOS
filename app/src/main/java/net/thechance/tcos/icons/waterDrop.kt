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

val WaterDrop: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
    ImageVector.Builder(
        name = "WaterDrop",
        defaultWidth = 20.dp,
        defaultHeight = 20.dp,
        viewportWidth = 20f,
        viewportHeight = 20f
    ).apply {
        path(
            fill = SolidColor(Color(0xFF717779)),
            pathFillType = PathFillType.EvenOdd
        ) {
            moveTo(12.511f, 2.057f)
            curveTo(11.09f, 0.703f, 8.91f, 0.703f, 7.489f, 2.057f)
            curveTo(6.444f, 3.053f, 5.159f, 4.43f, 4.131f, 6.014f)
            curveTo(3.109f, 7.588f, 2.292f, 9.439f, 2.292f, 11.366f)
            curveTo(2.292f, 15.104f, 5.216f, 18.958f, 10f, 18.958f)
            curveTo(14.784f, 18.958f, 17.708f, 15.104f, 17.708f, 11.367f)
            curveTo(17.708f, 9.439f, 16.891f, 7.588f, 15.869f, 6.014f)
            curveTo(14.84f, 4.43f, 13.556f, 3.053f, 12.511f, 2.057f)
            close()
            moveTo(8.607f, 3.238f)
            curveTo(9.401f, 2.481f, 10.599f, 2.481f, 11.393f, 3.238f)
            curveTo(12.388f, 4.186f, 13.575f, 5.465f, 14.51f, 6.903f)
            curveTo(15.404f, 8.28f, 16.023f, 9.738f, 16.081f, 11.15f)
            curveTo(15.02f, 11.696f, 12.964f, 12.134f, 10.395f, 10.691f)
            curveTo(7.97f, 9.329f, 5.84f, 9.056f, 4.321f, 9.202f)
            curveTo(4.599f, 8.425f, 5.004f, 7.652f, 5.49f, 6.903f)
            curveTo(6.425f, 5.465f, 7.612f, 4.186f, 8.607f, 3.238f)
            close()
        }
    }.build()
}

@Preview
@Composable
private fun WaterDropPreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = WaterDrop, contentDescription = null)
    }
}
