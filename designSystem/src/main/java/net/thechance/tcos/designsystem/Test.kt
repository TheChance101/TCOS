package net.thechance.tcos.designsystem

import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun TestComponent(){
    BasicText("Test Component")
}

@Preview
@Composable
fun TestComponentPreview(){
    TestComponent()
}