package com.ombustudios.emuladorjuegosprro.ui.screens
import androidx.compose.material.icons.filled.ArrowBack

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
import androidx.compose.ui.res.stringResource
import com.ombustudios.emuladorjuegosprro.ui.components.BannerAdView

data class Character(
    val id: String,
    val name: String,
    val ability: String,
    val description: String,
    val gradient: List<Color>
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharactersMenuScreen(
    onCharacterClick: (Character) -> Unit,
    onNavigateBack: () -> Unit
) {
    val characters = listOf(
        Character(
            "alok",
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_alok_name),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_alok_ability),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_alok_desc),
            listOf(Color(0xFF00D9FF), Color(0xFF0099FF))
        ),
        Character(
            "k",
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_k_name),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_k_ability),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_k_desc),
            listOf(Color(0xFFFF9500), Color(0xFFFF6B00))
        ),
        Character(
            "chrono",
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_chrono_name),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_chrono_ability),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_chrono_desc),
            listOf(Color(0xFFBF40BF), Color(0xFFFF10F0))
        ),
        Character(
            "hayato",
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_hayato_name),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_hayato_ability),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_hayato_desc),
            listOf(Color(0xFFFF3B3B), Color(0xFFFF6B6B))
        ),
        Character(
            "kelly",
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_kelly_name),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_kelly_ability),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_kelly_desc),
            listOf(Color(0xFF39FF14), Color(0xFF00FF88))
        ),
        Character(
            "moco",
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_moco_name),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_moco_ability),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_moco_desc),
            listOf(Color(0xFFFFD700), Color(0xFFFFA500))
        ),
        Character(
            "wukong",
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_wukong_name),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_wukong_ability),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_wukong_desc),
            listOf(Color(0xFF00C9FF), Color(0xFF92FE9D))
        ),
        Character(
            "skyler",
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_skyler_name),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_skyler_ability),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.char_skyler_desc),
            listOf(Color(0xFF1E2749), Color(0xFF2A3A5F))
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.characters)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = androidx.compose.material.icons.Icons.Default.ArrowBack,
                            contentDescription = stringResource(com.ombustudios.emuladorjuegosprro.R.string.back)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1A1A2E),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
        ) {
            Column(modifier = Modifier.weight(1f).padding(16.dp)) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(characters) { character ->
                        CharacterCard(character, onClick = { onCharacterClick(character) })
                    }
                }
            }

            // AdMob Banner (Policy Compliant)
            BannerAdView()
        }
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
