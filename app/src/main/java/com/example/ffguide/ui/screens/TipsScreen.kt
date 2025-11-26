package com.example.ffguide.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ffguide.ui.components.BannerAdView

data class Tip(val category: String, val tips: List<String>)

@Composable
fun TipsScreen(onNavigateBack: () -> Unit) {
    val tipCategories = listOf(
        Tip("Combat", listOf(
            "Always aim for headshots for maximum damage",
            "Use cover effectively during firefights",
            "Pre-fire around corners when you know enemy location",
            "Master recoil control for each weapon"
        )),
        Tip("Survival", listOf(
            "Stay in the safe zone, plan your rotations early",
            "Always carry healing items",
            "Use vehicles wisely - they attract attention",
            "Listen for footsteps and gunshots"
        )),
        Tip("Looting", listOf(
            "Prioritize armor and helmets first",
            "Carry a balanced loadout (AR + Sniper or SMG)",
            "Don't spend too long looting one area",
            "Mark good loot for teammates"
        )),
        Tip("Squad Play", listOf(
            "Communicate enemy positions clearly",
            "Revive teammates when safe",
            "Share resources with the team",
            "Coordinate pushes and retreats"
        ))
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.weight(1f).padding(16.dp)) {
            Text(
                text = "Tips & Tricks",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                items(tipCategories) { category ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A2E))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = category.category,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF00E5FF)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            category.tips.forEach { tip ->
                                Text(
                                    text = "• $tip",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.8f),
                                    modifier = Modifier.padding(vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(onClick = onNavigateBack, modifier = Modifier.fillMaxWidth()) {
                        Text("Back to Home")
                    }
                }
            }
        }
        BannerAdView()
    }
}
