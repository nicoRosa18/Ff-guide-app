package com.example.ffguide.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ffguide.ui.components.BannerAdView

data class Pet(val name: String, val skill: String, val description: String)

@Composable
fun PetsScreen(onNavigateBack: () -> Unit) {
    val pets = listOf(
        Pet("Ottero", "Double Blubber", "Reduces damage taken while using medkits and treatment guns"),
        Pet("Falco", "Skyline Spree", "Increases gliding speed and diving speed"),
        Pet("Rockie", "Stay Chill", "Reduces cooldown time of active skills"),
        Pet("Poring", "Stitch and Patch", "Restores armor durability after using medkits"),
        Pet("Sensei Tig", "Nimble Ninja", "Reduces damage taken from falls"),
        Pet("Agent Hop", "Bouncing Bonus", "Increases EP conversion rate")
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.weight(1f).padding(16.dp)) {
            Text(
                text = "Pet Skills",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(pets) { pet ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A2E))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = pet.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.White)
                            Text(text = pet.skill, style = MaterialTheme.typography.titleSmall, color = Color(0xFF00E5FF))
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = pet.description, style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.8f))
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
