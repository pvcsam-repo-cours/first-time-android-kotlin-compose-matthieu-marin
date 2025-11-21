package fr.upjv.app_cours_ccm2.ui.screen.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import fr.upjv.app_cours_ccm2.ui.screen.Test2Screen
import fr.upjv.app_cours_ccm2.ui.theme.Appcoursccm2Theme

class Test2Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Appcoursccm2Theme {
                Test2Screen()
            }
        }
    }
}

