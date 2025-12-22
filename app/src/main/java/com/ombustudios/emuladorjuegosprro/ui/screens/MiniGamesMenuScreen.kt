package com.ombustudios.emuladorjuegosprro.ui.screens
import androidx.compose.material.icons.filled.ArrowBack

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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.ombustudios.emuladorjuegosprro.R

data class MiniGameItem(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val gradient: List<Color>,
    val onClick: () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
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
            title = stringResource(com.ombustudios.emuladorjuegosprro.R.string.game_memory),
            subtitle = stringResource(com.ombustudios.emuladorjuegosprro.R.string.game_memory_desc),
            icon = Icons.Default.Star,
            gradient = listOf(
                Color(0xFFFF10F0), // Neon Pink
                Color(0xFFBF40BF)
            ),
            onClick = onNavigateToMemoryMatch
        ),
        MiniGameItem(
            title = stringResource(com.ombustudios.emuladorjuegosprro.R.string.game_reflex),
            subtitle = stringResource(com.ombustudios.emuladorjuegosprro.R.string.game_reflex_desc),
            icon = Icons.Default.Done,
            gradient = listOf(
                Color(0xFF00FF88), // Success Green
                Color(0xFF39FF14)
            ),
            onClick = onNavigateToReflexTest
        ),
        MiniGameItem(
            title = stringResource(com.ombustudios.emuladorjuegosprro.R.string.game_target),
            subtitle = stringResource(com.ombustudios.emuladorjuegosprro.R.string.game_target_desc),
            icon = Icons.Default.Star,
            gradient = listOf(
                Color(0xFFFF3B3B), // Error Red
                Color(0xFFFF6B6B)
            ),
            onClick = onNavigateToTargetShooter
        ),
        MiniGameItem(
            title = stringResource(com.ombustudios.emuladorjuegosprro.R.string.game_loot),
            subtitle = stringResource(com.ombustudios.emuladorjuegosprro.R.string.game_loot_desc),
            icon = Icons.Default.Star,
            gradient = listOf(
                Color(0xFFFFD700), // Gold
                Color(0xFFFFA500)  // Orange
            ),
            onClick = onNavigateToLootCrate
        ),
        MiniGameItem(
            title = stringResource(com.ombustudios.emuladorjuegosprro.R.string.game_squad),
            subtitle = stringResource(com.ombustudios.emuladorjuegosprro.R.string.game_squad_desc),
            icon = Icons.Default.Star,
            gradient = listOf(
                Color(0xFF00C9FF), // Light Blue
                Color(0xFF92FE9D)  // Light Green
            ),
            onClick = onNavigateToSquadEvolution
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.games_title)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = androidx.compose.material.icons.Icons.Default.ArrowBack,
                            contentDescription = stringResource(com.ombustudios.emuladorjuegosprro.R.string.back)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1A1A2E).copy(alpha = 0.8f),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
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
                // Header Card - optional now that we have TopBar, but keeping for subtitle
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF1A1A2E).copy(alpha = 0.9f)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp)
                    ) {
                        Text(
                            text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.games_subtitle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.9f)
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
