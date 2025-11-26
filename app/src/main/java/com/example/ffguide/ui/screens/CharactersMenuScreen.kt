package com.example.ffguide.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ffguide.ui.components.BannerAdView

data class Character(
    val id: String,
    val name: String,
    val ability: String,
    val description: String,
    val gradient: List<Color>
)

@Composable
fun CharactersMenuScreen(
    onCharacterClick: (Character) -> Unit,
    onNavigateBack: () -> Unit
) {
    val characters = listOf(
        Character(
            "alok",
            "DJ Alok",
            "Drop the Beat",
            "Creates a 5m aura that increases ally movement speed by 10% and restores 5 HP/s for 5 seconds.",
            listOf(Color(0xFF00D9FF), Color(0xFF0099FF))
        ),
        Character(
            "k",
            "Captain Booyah (K)",
            "Master of All",
            "In Jiu-jitsu mode, allies within 6m get a 500% increase in EP conversion rate. In Psychology mode, recover 2 EP every 2 seconds up to 100 EP.",
            listOf(Color(0xFFFF9500), Color(0xFFFF6B00))
        ),
        Character(
            "chrono",
            "Chrono",
            "Time Turner",
            "Creates a force field that blocks 600 damage from enemies. Shooting from inside is possible. Allies' movement speed increases by 15%.",
            listOf(Color(0xFFBF40BF), Color(0xFFFF10F0))
        ),
        Character(
            "hayato",
            "Hayato",
            "Bushido",
            "Armor penetration increases by 7.5% with every 10% decrease in maximum HP.",
            listOf(Color(0xFFFF3B3B), Color(0xFFFF6B6B))
        ),
        Character(
            "kelly",
            "Kelly",
            "Dash",
            "Sprinting speed increased by 1%. Increases by 1% per level.",
            listOf(Color(0xFF39FF14), Color(0xFF00FF88))
        ),
        Character(
            "moco",
            "Moco",
            "Hacker's Eye",
            "Tags enemies hit for 2 seconds. Tagged location visible to teammates.",
            listOf(Color(0xFFFFD700), Color(0xFFFFA500))
        ),
        Character(
            "wukong",
            "Wukong",
            "Camouflage",
            "Transform into a bush for 10 seconds. Cooldown resets with each kill.",
            listOf(Color(0xFF00C9FF), Color(0xFF92FE9D))
        ),
        Character(
            "skyler",
            "Skyler",
            "Riptide Rhythm",
            "Unleashes a sonic wave that damages 5 gloo walls within 50m. Each gloo wall deployed will result in HP recovery.",
            listOf(Color(0xFF1E2749), Color(0xFF2A3A5F))
        )
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.weight(1f).padding(16.dp)) {
            Text(
                text = "Characters",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(characters) { character ->
                    CharacterCard(character, onClick = { onCharacterClick(character) })
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onNavigateBack,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Back to Home")
            }
        }

        // AdMob Banner (Policy Compliant)
        BannerAdView()
    }
}

@Composable
fun CharacterCard(character: Character, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Dark background
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color(0xCC1A1A2E), Color(0xCC0F0F1E))
                        )
                    )
            )

            // Gradient accent
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = character.gradient.map { it.copy(alpha = 0.6f) }
                        )
                    )
            )

            // Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = character.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Text(
                    text = character.ability,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }
    }
}
