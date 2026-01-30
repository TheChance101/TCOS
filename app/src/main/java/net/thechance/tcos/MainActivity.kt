package net.thechance.tcos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import net.thechance.tcos.designsystem.semanticToken.defaultDarkColors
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
        modifier = modifier.background(Theme.color.background),
        style = Theme.typography.sectionTitle.copy(
            color = Theme.color.primary
        )
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TCOSTheme (
        colorScheme = defaultDarkColors
    ){
        Greeting("Android")
    }
}