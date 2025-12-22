package com.ombustudios.emuladorjuegosprro.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import com.ombustudios.emuladorjuegosprro.ui.components.BannerAdView

data class FFMap(
    val id: String,
    val name: String,
    val size: String,
    val description: String,
    val gradient: List<Color>
)

@Composable
fun MapsMenuScreen(
    onMapClick: (FFMap) -> Unit,
    onNavigateBack: () -> Unit
) {
    val maps = listOf(
        FFMap(
            "bermuda",
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.map_bermuda_name),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.size_large),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.map_bermuda_desc),
            listOf(Color(0xFF00D9FF), Color(0xFF0099FF))
        ),
        FFMap(
            "purgatory",
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.map_purgatory_name),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.size_large),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.map_purgatory_desc),
            listOf(Color(0xFFFF9500), Color(0xFFFF6B00))
        ),
        FFMap(
            "kalahari",
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.map_kalahari_name),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.size_medium),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.map_kalahari_desc),
            listOf(Color(0xFF39FF14), Color(0xFF00FF88))
        ),
        FFMap(
            "alpine",
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.map_alpine_name),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.size_small),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.map_alpine_desc),
            listOf(Color(0xFFBF40BF), Color(0xFFFF10F0))
        ),
        FFMap(
            "nexterra",
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.map_nexterra_name),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.size_large),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.map_nexterra_desc),
            listOf(Color(0xFF00C9FF), Color(0xFF92FE9D))
        )
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.weight(1f).padding(16.dp)) {
            Text(
                text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.maps),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(maps) { map ->
                    MapCard(map, onClick = { onMapClick(map) })
                }
                
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = onNavigateBack,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.back_to_home))
                    }
                }
            }
        }

        // AdMob Banner (Policy Compliant)
        BannerAdView()
    }
}

@Composable
fun MapCard(map: FFMap, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            // Dark background
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = map.gradient.map { it.copy(alpha = 0.8f) }
                        )
                    )
            )

            // Content
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = map.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color.White.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = map.size,
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = map.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
        }
    }
}
