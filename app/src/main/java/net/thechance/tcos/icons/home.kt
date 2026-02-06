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

val Home: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
    ImageVector.Builder(
        name = "Home",
        defaultWidth = 28.dp,
        defaultHeight = 28.dp,
        viewportWidth = 28f,
        viewportHeight = 28f
    ).apply {
        path(fill = SolidColor(Color(0xFF717779))) {
            moveTo(11.667f, 20.125f)
            curveTo(11.183f, 20.125f, 10.792f, 20.517f, 10.792f, 21f)
            curveTo(10.792f, 21.483f, 11.183f, 21.875f, 11.667f, 21.875f)
            horizontalLineTo(16.333f)
            curveTo(16.817f, 21.875f, 17.208f, 21.483f, 17.208f, 21f)
            curveTo(17.208f, 20.517f, 16.817f, 20.125f, 16.333f, 20.125f)
            horizontalLineTo(11.667f)
            close()
        }
        path(
            fill = SolidColor(Color(0xFF717779)),
            pathFillType = PathFillType.EvenOdd
        ) {
            moveTo(14f, 1.458f)
            curveTo(12.99f, 1.458f, 12.086f, 1.781f, 11.111f, 2.329f)
            curveTo(10.166f, 2.859f, 9.084f, 3.642f, 7.722f, 4.626f)
            lineTo(5.961f, 5.899f)
            curveTo(4.869f, 6.689f, 3.996f, 7.32f, 3.338f, 7.904f)
            curveTo(2.658f, 8.507f, 2.15f, 9.108f, 1.827f, 9.864f)
            curveTo(1.504f, 10.622f, 1.426f, 11.399f, 1.469f, 12.294f)
            curveTo(1.511f, 13.159f, 1.671f, 14.201f, 1.871f, 15.502f)
            lineTo(2.239f, 17.895f)
            curveTo(2.523f, 19.743f, 2.749f, 21.214f, 3.081f, 22.36f)
            curveTo(3.425f, 23.546f, 3.909f, 24.487f, 4.773f, 25.206f)
            curveTo(5.635f, 25.922f, 6.66f, 26.241f, 7.914f, 26.393f)
            curveTo(9.133f, 26.542f, 10.67f, 26.542f, 12.613f, 26.542f)
            horizontalLineTo(15.387f)
            curveTo(17.33f, 26.542f, 18.867f, 26.542f, 20.086f, 26.393f)
            curveTo(21.34f, 26.241f, 22.365f, 25.922f, 23.227f, 25.206f)
            curveTo(24.091f, 24.487f, 24.575f, 23.546f, 24.919f, 22.36f)
            curveTo(25.251f, 21.214f, 25.477f, 19.743f, 25.761f, 17.895f)
            lineTo(26.129f, 15.502f)
            curveTo(26.329f, 14.201f, 26.489f, 13.159f, 26.531f, 12.294f)
            curveTo(26.574f, 11.399f, 26.496f, 10.622f, 26.173f, 9.864f)
            curveTo(25.85f, 9.108f, 25.342f, 8.507f, 24.662f, 7.904f)
            curveTo(24.004f, 7.32f, 23.131f, 6.689f, 22.039f, 5.899f)
            lineTo(20.278f, 4.626f)
            curveTo(18.917f, 3.642f, 17.834f, 2.859f, 16.889f, 2.329f)
            curveTo(15.914f, 1.781f, 15.01f, 1.458f, 14f, 1.458f)
            close()
            moveTo(8.704f, 6.076f)
            curveTo(10.119f, 5.053f, 11.121f, 4.33f, 11.967f, 3.855f)
            curveTo(12.794f, 3.391f, 13.397f, 3.208f, 14f, 3.208f)
            curveTo(14.603f, 3.208f, 15.206f, 3.391f, 16.032f, 3.855f)
            curveTo(16.879f, 4.33f, 17.881f, 5.053f, 19.296f, 6.076f)
            lineTo(20.976f, 7.29f)
            curveTo(22.114f, 8.113f, 22.916f, 8.694f, 23.501f, 9.213f)
            curveTo(24.072f, 9.72f, 24.379f, 10.119f, 24.563f, 10.551f)
            curveTo(24.746f, 10.981f, 24.819f, 11.468f, 24.783f, 12.21f)
            curveTo(24.746f, 12.972f, 24.601f, 13.925f, 24.392f, 15.283f)
            lineTo(24.041f, 17.568f)
            curveTo(23.745f, 19.491f, 23.535f, 20.849f, 23.238f, 21.873f)
            curveTo(22.949f, 22.871f, 22.605f, 23.447f, 22.108f, 23.861f)
            curveTo(21.606f, 24.278f, 20.955f, 24.525f, 19.875f, 24.656f)
            curveTo(18.774f, 24.79f, 17.343f, 24.792f, 15.329f, 24.792f)
            horizontalLineTo(12.671f)
            curveTo(10.658f, 24.792f, 9.226f, 24.79f, 8.125f, 24.656f)
            curveTo(7.045f, 24.525f, 6.394f, 24.278f, 5.892f, 23.861f)
            curveTo(5.395f, 23.447f, 5.051f, 22.871f, 4.762f, 21.873f)
            curveTo(4.465f, 20.849f, 4.255f, 19.491f, 3.959f, 17.568f)
            lineTo(3.608f, 15.283f)
            curveTo(3.399f, 13.925f, 3.254f, 12.972f, 3.217f, 12.21f)
            curveTo(3.181f, 11.468f, 3.254f, 10.981f, 3.437f, 10.551f)
            curveTo(3.621f, 10.119f, 3.928f, 9.72f, 4.499f, 9.213f)
            curveTo(5.085f, 8.694f, 5.886f, 8.113f, 7.024f, 7.29f)
            lineTo(8.704f, 6.076f)
            close()
        }
    }.build()
}

@Preview
@Composable
private fun HomePreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = Home, contentDescription = null)
    }
}


val HomeFilled: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
    ImageVector.Builder(
        name = "HomeFilled",
        defaultWidth = 28.dp,
        defaultHeight = 28.dp,
        viewportWidth = 28f,
        viewportHeight = 28f
    ).apply {
        path(
            fill = SolidColor(Color(0xFF1A729E)),
            pathFillType = PathFillType.EvenOdd
        ) {
            moveTo(11.111f, 2.329f)
            curveTo(12.086f, 1.781f, 12.99f, 1.458f, 14f, 1.458f)
            curveTo(15.01f, 1.458f, 15.914f, 1.781f, 16.889f, 2.329f)
            curveTo(17.834f, 2.859f, 18.917f, 3.642f, 20.278f, 4.626f)
            lineTo(22.039f, 5.899f)
            curveTo(23.131f, 6.689f, 24.004f, 7.32f, 24.662f, 7.904f)
            curveTo(25.342f, 8.507f, 25.85f, 9.108f, 26.173f, 9.864f)
            curveTo(26.496f, 10.622f, 26.574f, 11.399f, 26.531f, 12.295f)
            curveTo(26.489f, 13.159f, 26.329f, 14.201f, 26.129f, 15.502f)
            lineTo(25.761f, 17.895f)
            curveTo(25.477f, 19.743f, 25.251f, 21.214f, 24.919f, 22.361f)
            curveTo(24.575f, 23.546f, 24.091f, 24.487f, 23.227f, 25.206f)
            curveTo(22.365f, 25.922f, 21.34f, 26.241f, 20.086f, 26.394f)
            curveTo(18.867f, 26.542f, 17.33f, 26.542f, 15.387f, 26.542f)
            horizontalLineTo(12.613f)
            curveTo(10.67f, 26.542f, 9.133f, 26.542f, 7.914f, 26.394f)
            curveTo(6.66f, 26.241f, 5.635f, 25.922f, 4.773f, 25.206f)
            curveTo(3.909f, 24.487f, 3.425f, 23.546f, 3.081f, 22.361f)
            curveTo(2.749f, 21.214f, 2.523f, 19.743f, 2.239f, 17.895f)
            lineTo(1.871f, 15.502f)
            curveTo(1.671f, 14.201f, 1.511f, 13.159f, 1.469f, 12.295f)
            curveTo(1.426f, 11.399f, 1.504f, 10.622f, 1.827f, 9.864f)
            curveTo(2.15f, 9.108f, 2.658f, 8.507f, 3.338f, 7.904f)
            curveTo(3.996f, 7.32f, 4.869f, 6.689f, 5.961f, 5.899f)
            lineTo(7.722f, 4.626f)
            curveTo(9.084f, 3.642f, 10.166f, 2.859f, 11.111f, 2.329f)
            close()
            moveTo(11.667f, 19.833f)
            curveTo(11.022f, 19.833f, 10.5f, 20.356f, 10.5f, 21f)
            curveTo(10.5f, 21.644f, 11.022f, 22.167f, 11.667f, 22.167f)
            horizontalLineTo(16.333f)
            curveTo(16.978f, 22.167f, 17.5f, 21.644f, 17.5f, 21f)
            curveTo(17.5f, 20.356f, 16.978f, 19.833f, 16.333f, 19.833f)
            horizontalLineTo(11.667f)
            close()
        }
    }.build()
}

@Preview
@Composable
private fun HomeFilledPreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = HomeFilled, contentDescription = null)
    }
}

