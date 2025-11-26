package com.example.ffguide.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ffguide.ui.components.BannerAdView

data class Skin(val name: String, val rarity: String)

@Composable
fun SkinsScreen() {
    val skins = listOf(
        Skin("Blue Flame Draco", "Legendary"),
        Skin("Megalodon Alpha", "Legendary"),
        Skin("Predator Cobra", "Legendary"),
        Skin("Green Flame Draco", "Legendary"),
        Skin("Venom Touch", "Epic"),
        Skin("Cyber Bounty Hunter", "Epic")
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.weight(1f).padding(16.dp)) {
            Text(
                text = "Skins Gallery",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(skins) { skin ->
                    SkinItem(skin)
                }
            }
        }
        
        // AdMob Banner (Policy Compliant)
        BannerAdView()
    }
}

@Composable
fun SkinItem(skin: Skin) {
    Card(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Placeholder for Image
            Text(text = "Image", style = MaterialTheme.typography.bodySmall)
            
            Text(text = skin.name, style = MaterialTheme.typography.titleSmall)
            Text(text = skin.rarity, style = MaterialTheme.typography.bodySmall)
        }
    }
}
