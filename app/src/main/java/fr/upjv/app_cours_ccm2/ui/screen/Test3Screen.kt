package fr.upjv.app_cours_ccm2.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.ui.platform.LocalContext
import coil3.compose.rememberAsyncImagePainter
import coil3.request.ImageRequest
import fr.upjv.app_cours_ccm2.ui.navigation.NavigationCard

@Composable
fun Test3Screen() {
    var visible by remember { mutableStateOf(false) }
    
    LaunchedEffect(Unit) {
        visible = true
    }
    
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(animationSpec = androidx.compose.animation.core.tween(600)) +
                    scaleIn(
                        initialScale = 0.3f,
                        animationSpec = androidx.compose.animation.core.tween(600)
                    )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                val painter = rememberAsyncImagePainter(
                    model = ImageRequest
                        .Builder(LocalContext.current)
                        .data(data = "https://cdn.discordapp.com/attachments/1303693511278985227/1427585690366902345/image.png?ex=69202dc7&is=691edc47&hm=ef7a7dd3814f9452754f1ad3843a934e0c5f8f12e5531298675b33d7ec94c424&")
                        .build()
                )
                Image(
                    modifier = Modifier.size(500.dp),
                    painter = painter,
                    contentDescription = null,
                )
                
                Spacer(modifier = Modifier.height(32.dp))
                
                NavigationCard()
            }
        }
    }
}

