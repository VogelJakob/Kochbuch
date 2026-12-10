package de.vogeljakob.kochbuch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import de.vogeljakob.kochbuch.ui.HomeScreen
import de.vogeljakob.kochbuch.ui.theme.KochbuchTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KochbuchTheme {
                HomeScreen(onAddClick = { /* Spracheingabe folgt später */ })
            }
        }
    }
}
