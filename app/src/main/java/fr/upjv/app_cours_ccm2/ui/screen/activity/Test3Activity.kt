package fr.upjv.app_cours_ccm2.ui.screen.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import fr.upjv.app_cours_ccm2.ui.screen.Test3Screen
import fr.upjv.app_cours_ccm2.ui.theme.Appcoursccm2Theme

class Test3Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Appcoursccm2Theme {
                Test3Screen()
            }
        }
    }
}

