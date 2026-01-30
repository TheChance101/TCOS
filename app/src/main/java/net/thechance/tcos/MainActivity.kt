package net.thechance.tcos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import net.thechance.tcos.designsystem.semanticToken.defaultDarkColors
import net.thechance.tcos.designsystem.semanticToken.defaultLightColors
import net.thechance.tcos.designsystem.theme.TCOSTheme
import net.thechance.tcos.designsystem.theme.Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TCOSTheme {
                Greeting("Ahmed")
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    BasicText(
        text = "Hello $name!",
        modifier = modifier
            .height(Theme.size.huge)
            .clip(Theme.corners.medium)
            .background(Theme.color.background)
            .padding(horizontal = Theme.space.medium),
        style = Theme.typography.sectionTitle.copy(
            color = Theme.color.primary
        )
    )
}

@Preview
@Composable
fun GreetingPreview() {
    TCOSTheme (
        colorScheme = defaultLightColors
    ){
        Greeting("Android")
    }
}