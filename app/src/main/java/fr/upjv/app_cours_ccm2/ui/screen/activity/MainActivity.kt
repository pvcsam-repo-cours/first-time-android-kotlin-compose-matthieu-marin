package fr.upjv.app_cours_ccm2.ui.screen.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import fr.upjv.app_cours_ccm2.ui.Greeting
import fr.upjv.app_cours_ccm2.ui.MainScreen
import fr.upjv.app_cours_ccm2.ui.theme.Appcoursccm2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            Appcoursccm2Theme {
                MainScreen()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Appcoursccm2Theme {
        Greeting("Android")
    }
}

