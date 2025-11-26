package com.example.ffguide.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.ffguide.R

data class MiniGameItem(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val gradient: List<Color>,
    val onClick: () -> Unit
)

@Composable
fun MiniGamesMenuScreen(
    onNavigateToMemoryMatch: () -> Unit,
    onNavigateToReflexTest: () -> Unit,
    onNavigateToTargetShooter: () -> Unit,
    onNavigateToLootCrate: () -> Unit,
    onNavigateToSquadEvolution: () -> Unit,
    onNavigateBack: () -> Unit
) {
    val games = listOf(
        MiniGameItem(
            title = "Memory Match",
            subtitle = "Test Your Memory",
            icon = Icons.Default.Star,
            gradient = listOf(
                Color(0xFFFF10F0), // Neon Pink
                Color(0xFFBF40BF)
            ),
            onClick = onNavigateToMemoryMatch
        ),
        MiniGameItem(
            title = "Reflex Test",
            subtitle = "Speed Challenge",
            icon = Icons.Default.Done,
            gradient = listOf(
                Color(0xFF00FF88), // Success Green
                Color(0xFF39FF14)
            ),
            onClick = onNavigateToReflexTest
        ),
        MiniGameItem(
            title = "Target Shooter",
            subtitle = "Aim & Shoot",
            icon = Icons.Default.Star,
            gradient = listOf(
                Color(0xFFFF3B3B), // Error Red
                Color(0xFFFF6B6B)
            ),
            onClick = onNavigateToTargetShooter
        ),
        MiniGameItem(
            title = "Loot Crate",
            subtitle = "Open & Collect",
            icon = Icons.Default.Star,
            gradient = listOf(
                Color(0xFFFFD700), // Gold
                Color(0xFFFFA500)  // Orange
            ),
            onClick = onNavigateToLootCrate
        ),
        MiniGameItem(
            title = "Squad Evolution",
            subtitle = "Grow & Survive",
            icon = Icons.Default.Star, // Placeholder until extended icons added
            gradient = listOf(
                Color(0xFF00C9FF), // Light Blue
                Color(0xFF92FE9D)  // Light Green
            ),
            onClick = onNavigateToSquadEvolution
        )
    )

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Space Background
        Image(
            painter = painterResource(id = R.drawable.game_background),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Header Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1A1A2E)
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    Text(
                        text = "🎮 Mini Games",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Play, Earn Points & Have Fun!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.7f)
                    )
                }
            }

        // Games Grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(games.size) { index ->
                GameCard(games[index])
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Back Button
        Button(
            onClick = onNavigateBack,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Text("Back to Home")
        }
    }
    }
}

@Composable
fun GameCard(game: MiniGameItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clickable(onClick = game.onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            // Dark semi-transparent background
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color(0xCC1A1A2E),
                                Color(0xCC0F0F1E)
                            )
                        )
                    )
            )
            
            // Gradient accent on top
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = game.gradient.map { it.copy(alpha = 0.6f) }
                        )
                    )
            )
            
            // Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Icon(
                    imageVector = game.icon,
                    contentDescription = game.title,
                    tint = Color.White,
                    modifier = Modifier.size(36.dp)
                )
                
                Column {
                    Text(
                        text = game.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = game.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }
            }
        }
    }
}
