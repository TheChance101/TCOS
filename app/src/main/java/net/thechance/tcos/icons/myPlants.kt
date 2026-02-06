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

val MyPlants: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
    ImageVector.Builder(
        name = "MyPlants",
        defaultWidth = 28.dp,
        defaultHeight = 28.dp,
        viewportWidth = 28f,
        viewportHeight = 28f
    ).apply {
        path(fill = SolidColor(Color(0xFF717779))) {
            moveTo(4.703f, 3.536f)
            curveTo(3.831f, 3.457f, 3.831f, 3.457f, 3.831f, 3.457f)
            lineTo(4.703f, 3.536f)
            close()
        }
        path(
            fill = SolidColor(Color(0xFF717779)),
            pathFillType = PathFillType.EvenOdd
        ) {
            moveTo(13.108f, 18.984f)
            curveTo(13.009f, 16.612f, 12.509f, 14.817f, 12.021f, 13.596f)
            curveTo(11.748f, 12.913f, 11.478f, 12.408f, 11.281f, 12.08f)
            curveTo(11.267f, 12.058f, 11.254f, 12.036f, 11.242f, 12.016f)
            curveTo(9.503f, 12.928f, 7.305f, 12.653f, 5.843f, 11.192f)
            curveTo(4.522f, 9.871f, 4.057f, 7.852f, 3.888f, 6.327f)
            curveTo(3.8f, 5.539f, 3.786f, 4.828f, 3.793f, 4.314f)
            curveTo(3.797f, 4.056f, 3.806f, 3.846f, 3.814f, 3.699f)
            curveTo(3.819f, 3.625f, 3.823f, 3.567f, 3.826f, 3.526f)
            lineTo(3.829f, 3.477f)
            lineTo(3.831f, 3.464f)
            lineTo(3.831f, 3.459f)
            lineTo(3.831f, 3.457f)
            curveTo(3.869f, 3.037f, 4.204f, 2.703f, 4.624f, 2.664f)
            curveTo(4.624f, 2.664f, 4.623f, 2.664f, 4.703f, 3.536f)
            lineTo(4.624f, 2.664f)
            lineTo(4.626f, 2.664f)
            lineTo(4.63f, 2.664f)
            lineTo(4.644f, 2.663f)
            lineTo(4.692f, 2.659f)
            curveTo(4.733f, 2.656f, 4.791f, 2.652f, 4.865f, 2.648f)
            curveTo(5.013f, 2.639f, 5.223f, 2.63f, 5.481f, 2.627f)
            curveTo(5.995f, 2.619f, 6.706f, 2.634f, 7.493f, 2.721f)
            curveTo(9.019f, 2.891f, 11.038f, 3.355f, 12.359f, 4.677f)
            curveTo(14.068f, 6.386f, 14.154f, 9.104f, 12.616f, 10.914f)
            curveTo(12.665f, 10.991f, 12.721f, 11.08f, 12.781f, 11.18f)
            curveTo(13.022f, 11.581f, 13.335f, 12.17f, 13.646f, 12.946f)
            curveTo(13.899f, 13.578f, 14.149f, 14.334f, 14.358f, 15.213f)
            curveTo(14.48f, 14.997f, 14.605f, 14.796f, 14.73f, 14.608f)
            curveTo(15.129f, 14.01f, 15.529f, 13.55f, 15.832f, 13.237f)
            curveTo(15.929f, 13.137f, 16.015f, 13.052f, 16.09f, 12.981f)
            curveTo(15.09f, 11.406f, 15.277f, 9.294f, 16.652f, 7.92f)
            curveTo(17.816f, 6.756f, 19.583f, 6.354f, 20.897f, 6.208f)
            curveTo(21.578f, 6.133f, 22.193f, 6.12f, 22.637f, 6.126f)
            curveTo(22.86f, 6.13f, 23.042f, 6.137f, 23.17f, 6.145f)
            curveTo(23.234f, 6.148f, 23.285f, 6.152f, 23.321f, 6.154f)
            lineTo(23.363f, 6.158f)
            lineTo(23.375f, 6.159f)
            lineTo(23.379f, 6.159f)
            lineTo(23.381f, 6.159f)
            lineTo(23.302f, 7.031f)
            lineTo(24.174f, 6.952f)
            lineTo(24.174f, 6.958f)
            lineTo(24.176f, 6.97f)
            lineTo(24.179f, 7.013f)
            curveTo(24.181f, 7.048f, 24.185f, 7.099f, 24.189f, 7.163f)
            curveTo(24.196f, 7.291f, 24.204f, 7.473f, 24.207f, 7.696f)
            curveTo(24.213f, 8.14f, 24.201f, 8.755f, 24.125f, 9.437f)
            curveTo(23.979f, 10.75f, 23.577f, 12.518f, 22.413f, 13.682f)
            curveTo(21.03f, 15.064f, 18.901f, 15.245f, 17.323f, 14.225f)
            curveTo(17.261f, 14.282f, 17.182f, 14.358f, 17.09f, 14.454f)
            curveTo(16.846f, 14.705f, 16.517f, 15.084f, 16.186f, 15.579f)
            curveTo(15.632f, 16.411f, 15.084f, 17.559f, 14.922f, 18.986f)
            curveTo(18.989f, 19.231f, 22.616f, 21.087f, 25.152f, 23.916f)
            curveTo(25.474f, 24.276f, 25.444f, 24.829f, 25.084f, 25.152f)
            curveTo(24.724f, 25.474f, 24.171f, 25.444f, 23.848f, 25.084f)
            curveTo(21.445f, 22.403f, 17.929f, 20.71f, 14.007f, 20.708f)
            curveTo(14.005f, 20.708f, 14.002f, 20.708f, 14f, 20.708f)
            curveTo(13.998f, 20.708f, 13.995f, 20.708f, 13.993f, 20.708f)
            curveTo(10.071f, 20.711f, 6.555f, 22.403f, 4.152f, 25.084f)
            curveTo(3.829f, 25.444f, 3.276f, 25.474f, 2.916f, 25.152f)
            curveTo(2.556f, 24.829f, 2.526f, 24.276f, 2.848f, 23.916f)
            curveTo(5.39f, 21.08f, 9.029f, 19.222f, 13.108f, 18.984f)
            close()
            moveTo(5.543f, 4.376f)
            curveTo(5.537f, 4.835f, 5.552f, 5.455f, 5.627f, 6.133f)
            curveTo(5.788f, 7.577f, 6.203f, 9.077f, 7.081f, 9.955f)
            curveTo(8.196f, 11.071f, 10.006f, 11.071f, 11.121f, 9.955f)
            curveTo(12.237f, 8.839f, 12.237f, 7.03f, 11.121f, 5.914f)
            curveTo(10.243f, 5.036f, 8.743f, 4.621f, 7.3f, 4.461f)
            curveTo(6.622f, 4.385f, 6.001f, 4.371f, 5.543f, 4.376f)
            close()
            moveTo(17.889f, 9.158f)
            curveTo(18.61f, 8.437f, 19.859f, 8.084f, 21.09f, 7.948f)
            curveTo(21.607f, 7.89f, 22.084f, 7.874f, 22.458f, 7.875f)
            curveTo(22.459f, 8.249f, 22.443f, 8.727f, 22.386f, 9.243f)
            curveTo(22.249f, 10.475f, 21.897f, 11.723f, 21.176f, 12.444f)
            curveTo(20.268f, 13.352f, 18.797f, 13.352f, 17.889f, 12.444f)
            curveTo(16.981f, 11.537f, 16.981f, 10.065f, 17.889f, 9.158f)
            close()
        }
        path(fill = SolidColor(Color(0xFF717779))) {
            moveTo(24.174f, 6.952f)
            curveTo(24.136f, 6.531f, 23.801f, 6.198f, 23.381f, 6.159f)
            curveTo(23.381f, 6.159f, 23.382f, 6.159f, 23.302f, 7.031f)
            curveTo(24.174f, 6.952f, 24.174f, 6.952f, 24.174f, 6.952f)
            close()
        }
    }.build()
}

@Preview
@Composable
private fun MyPlantsPreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = MyPlants, contentDescription = null)
    }
}


val MyPlantsFilled: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
    ImageVector.Builder(
        name = "MyPlantsFilled",
        defaultWidth = 28.dp,
        defaultHeight = 28.dp,
        viewportWidth = 28f,
        viewportHeight = 28f
    ).apply {
        path(fill = SolidColor(Color(0xFF1A729E))) {
            moveTo(3.814f, 3.699f)
            curveTo(3.818f, 3.625f, 3.831f, 3.457f, 3.831f, 3.457f)
            curveTo(3.869f, 3.037f, 4.204f, 2.703f, 4.624f, 2.664f)
            curveTo(4.624f, 2.664f, 4.791f, 2.652f, 4.865f, 2.648f)
            curveTo(5.013f, 2.639f, 5.223f, 2.63f, 5.481f, 2.627f)
            curveTo(5.995f, 2.619f, 6.706f, 2.634f, 7.493f, 2.721f)
            curveTo(9.019f, 2.891f, 11.038f, 3.355f, 12.359f, 4.677f)
            curveTo(14.068f, 6.386f, 14.154f, 9.105f, 12.615f, 10.915f)
            curveTo(12.665f, 10.992f, 12.72f, 11.08f, 12.781f, 11.181f)
            curveTo(13.021f, 11.582f, 13.334f, 12.17f, 13.645f, 12.946f)
            curveTo(13.898f, 13.579f, 14.149f, 14.335f, 14.357f, 15.214f)
            curveTo(14.48f, 14.998f, 14.605f, 14.796f, 14.73f, 14.608f)
            curveTo(15.129f, 14.01f, 15.529f, 13.55f, 15.832f, 13.237f)
            curveTo(15.929f, 13.137f, 16.015f, 13.052f, 16.09f, 12.982f)
            curveTo(15.09f, 11.406f, 15.277f, 9.294f, 16.652f, 7.92f)
            curveTo(17.816f, 6.756f, 19.583f, 6.354f, 20.897f, 6.208f)
            curveTo(21.578f, 6.133f, 22.193f, 6.12f, 22.637f, 6.126f)
            curveTo(22.673f, 6.127f, 22.711f, 6.127f, 22.751f, 6.128f)
            curveTo(22.957f, 6.129f, 23.203f, 6.132f, 23.381f, 6.159f)
            curveTo(23.801f, 6.198f, 24.136f, 6.531f, 24.174f, 6.952f)
            curveTo(24.194f, 7.173f, 24.204f, 7.473f, 24.207f, 7.696f)
            curveTo(24.213f, 8.14f, 24.201f, 8.755f, 24.125f, 9.437f)
            curveTo(23.979f, 10.75f, 23.577f, 12.518f, 22.413f, 13.682f)
            curveTo(21.03f, 15.064f, 18.901f, 15.245f, 17.323f, 14.225f)
            curveTo(17.261f, 14.282f, 17.182f, 14.359f, 17.09f, 14.454f)
            curveTo(16.846f, 14.705f, 16.517f, 15.084f, 16.186f, 15.579f)
            curveTo(15.632f, 16.412f, 15.084f, 17.559f, 14.922f, 18.986f)
            curveTo(18.989f, 19.231f, 22.616f, 21.087f, 25.152f, 23.916f)
            curveTo(25.382f, 24.173f, 25.44f, 24.542f, 25.299f, 24.857f)
            curveTo(25.158f, 25.172f, 24.845f, 25.375f, 24.5f, 25.375f)
            horizontalLineTo(3.5f)
            curveTo(3.155f, 25.375f, 2.842f, 25.172f, 2.701f, 24.857f)
            curveTo(2.56f, 24.542f, 2.618f, 24.173f, 2.848f, 23.916f)
            curveTo(5.39f, 21.08f, 9.029f, 19.223f, 13.106f, 18.984f)
            curveTo(13.008f, 16.612f, 12.508f, 14.818f, 12.02f, 13.596f)
            curveTo(11.747f, 12.914f, 11.477f, 12.409f, 11.28f, 12.081f)
            curveTo(11.267f, 12.059f, 11.253f, 12.037f, 11.241f, 12.016f)
            curveTo(9.502f, 12.928f, 7.304f, 12.653f, 5.843f, 11.192f)
            curveTo(4.522f, 9.871f, 4.057f, 7.852f, 3.888f, 6.327f)
            curveTo(3.8f, 5.539f, 3.786f, 4.828f, 3.793f, 4.314f)
            curveTo(3.797f, 4.056f, 3.806f, 3.846f, 3.814f, 3.699f)
            close()
        }
    }.build()
}

@Preview
@Composable
private fun MyPlantsFilledPreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = MyPlantsFilled, contentDescription = null)
    }
}