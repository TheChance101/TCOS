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

val Notification: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
    ImageVector.Builder(
        name = "Notification",
        defaultWidth = 20.dp,
        defaultHeight = 20.dp,
        viewportWidth = 20f,
        viewportHeight = 20f
    ).apply {
        path(
            fill = SolidColor(Color(0xFF1A729E)),
            pathFillType = PathFillType.EvenOdd
        ) {
            moveTo(10.001f, 1.042f)
            curveTo(6.194f, 1.042f, 3.105f, 4.118f, 3.105f, 7.917f)
            curveTo(3.105f, 8.8f, 3.046f, 9.467f, 2.639f, 10.066f)
            curveTo(2.583f, 10.149f, 2.508f, 10.252f, 2.426f, 10.364f)
            curveTo(2.284f, 10.559f, 2.12f, 10.783f, 1.997f, 10.977f)
            curveTo(1.778f, 11.32f, 1.565f, 11.733f, 1.491f, 12.214f)
            curveTo(1.252f, 13.783f, 2.356f, 14.8f, 3.455f, 15.255f)
            curveTo(4.273f, 15.594f, 5.158f, 15.862f, 6.08f, 16.057f)
            curveTo(6.558f, 17.741f, 8.141f, 18.958f, 10f, 18.958f)
            curveTo(11.858f, 18.958f, 13.441f, 17.741f, 13.92f, 16.058f)
            curveTo(14.843f, 15.862f, 15.728f, 15.594f, 16.546f, 15.255f)
            curveTo(17.646f, 14.8f, 18.75f, 13.783f, 18.51f, 12.214f)
            curveTo(18.437f, 11.733f, 18.223f, 11.32f, 18.005f, 10.977f)
            curveTo(17.881f, 10.783f, 17.718f, 10.559f, 17.576f, 10.364f)
            curveTo(17.494f, 10.252f, 17.419f, 10.149f, 17.362f, 10.067f)
            curveTo(16.956f, 9.467f, 16.896f, 8.8f, 16.896f, 7.917f)
            curveTo(16.896f, 4.118f, 13.807f, 1.042f, 10.001f, 1.042f)
            close()
            moveTo(4.355f, 7.917f)
            curveTo(4.355f, 4.812f, 6.881f, 2.292f, 10.001f, 2.292f)
            curveTo(13.121f, 2.292f, 15.646f, 4.812f, 15.646f, 7.917f)
            curveTo(15.646f, 8.819f, 15.691f, 9.831f, 16.329f, 10.77f)
            lineTo(16.331f, 10.773f)
            curveTo(16.436f, 10.926f, 16.528f, 11.051f, 16.615f, 11.169f)
            curveTo(16.73f, 11.326f, 16.837f, 11.47f, 16.951f, 11.65f)
            curveTo(17.129f, 11.928f, 17.239f, 12.169f, 17.275f, 12.402f)
            curveTo(17.389f, 13.156f, 16.909f, 13.752f, 16.068f, 14.1f)
            curveTo(12.502f, 15.578f, 7.499f, 15.578f, 3.933f, 14.1f)
            curveTo(3.093f, 13.752f, 2.612f, 13.156f, 2.727f, 12.402f)
            curveTo(2.762f, 12.169f, 2.873f, 11.928f, 3.05f, 11.65f)
            curveTo(3.165f, 11.47f, 3.271f, 11.326f, 3.387f, 11.169f)
            curveTo(3.473f, 11.051f, 3.566f, 10.925f, 3.67f, 10.773f)
            lineTo(3.672f, 10.77f)
            curveTo(4.31f, 9.831f, 4.355f, 8.819f, 4.355f, 7.917f)
            close()
            moveTo(12.47f, 16.303f)
            curveTo(10.846f, 16.51f, 9.154f, 16.51f, 7.53f, 16.302f)
            curveTo(8.006f, 17.135f, 8.928f, 17.708f, 10f, 17.708f)
            curveTo(11.072f, 17.708f, 11.993f, 17.135f, 12.47f, 16.303f)
            close()
        }
    }.build()
}

@Preview
@Composable
private fun NotificationPreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = Notification, contentDescription = null)
    }
}
