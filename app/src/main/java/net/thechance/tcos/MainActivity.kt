package net.thechance.tcos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import net.thechance.tcos.designsystem.theme.TCOSTheme
import net.thechance.tcos.home.HomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TCOSTheme {
                HomeScreen()
            }
        }
    }
}
