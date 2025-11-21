package fr.upjv.app_cours_ccm2.ui.screen

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.core.tween
import androidx.compose.runtime.collectAsState
import fr.upjv.app_cours_ccm2.ui.model.ItemUi
import fr.upjv.app_cours_ccm2.ui.model.getHeaderColorForItem
import fr.upjv.app_cours_ccm2.ui.navigation.NavigationCard
import fr.upjv.app_cours_ccm2.ui.viewmodel.AndroidVersionViewModel

@Composable
fun Test2Screen() {
    val androidVersion = remember { AndroidVersionViewModel() }
    val listCard = androidVersion.androidVersionList.collectAsState().value
    
    var visible by remember { mutableStateOf(false) }
    
    LaunchedEffect(Unit) {
        visible = true
    }
    
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(animationSpec = androidx.compose.animation.core.tween(600)) +
                    slideInHorizontally(
                        initialOffsetX = { it },
                        animationSpec = androidx.compose.animation.core.tween(600)
                    )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp)
            ) {
                Text(
                    text = "Cartes primaires",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    itemsIndexed(
                        items = listCard,
                        key = { index, item ->
                            when (item) {
                                is ItemUi.Item -> "${item.versionName}_${item.versionNumber}_$index"
                                is ItemUi.Header -> "${item.versionName}_header_$index"
                            }
                        }
                    ) { index, item ->
                        when (item) {
                            is ItemUi.Item -> {
                                val headerColor = getHeaderColorForItem(listCard, item)
                                PrimaryCard(item, headerColor, index)
                            }
                            is ItemUi.Header -> {
                                HeaderCard(item, index)
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Boutons Insert et Delete
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = { androidVersion.insertAndroidVersion() },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Insert")
                    }
                    
                    Button(
                        onClick = { androidVersion.deleteAllAndroidVersion() },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Delete All")
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                NavigationCard()
            }
        }
    }
}

@Composable
fun HeaderCard(header: ItemUi.Header, index: Int) {
    var visible by remember(header.versionName, index) { mutableStateOf(false) }
    
    LaunchedEffect(header.versionName, index) {
        visible = true
    }
    
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(
            animationSpec = tween(durationMillis = 400, delayMillis = index * 50)
        ) + slideInVertically(
            initialOffsetY = { it / 2 },
            animationSpec = tween(durationMillis = 400, delayMillis = index * 50)
        )
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(3.dp, Color.Black),
            colors = CardDefaults.cardColors(
                containerColor = header.color
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = header.versionName,
                    modifier = Modifier.padding(end = 8.dp),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun PrimaryCard(item: ItemUi.Item, cardColor: Color, index: Int) {
    var visible by remember(item.versionName, item.versionNumber, index) { mutableStateOf(false) }
    
    LaunchedEffect(item.versionName, item.versionNumber, index) {
        visible = true
    }
    
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(
            animationSpec = tween(durationMillis = 400, delayMillis = index * 50)
        ) + slideInVertically(
            initialOffsetY = { it / 2 },
            animationSpec = tween(durationMillis = 400, delayMillis = index * 50)
        )
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(3.dp, Color.Black),
            colors = CardDefaults.cardColors(
                containerColor = cardColor
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Carte "+item.versionName,
                    modifier = Modifier.padding(end = 8.dp),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = item.versionNumber,
                    color = Color.DarkGray
                )
            }
        }
    }
}

