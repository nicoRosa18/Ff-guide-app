package com.ombustudios.emuladorjuegosprro.ui.screens
import androidx.compose.material.icons.filled.ArrowBack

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

data class WeaponCategory(
    val id: String,
    val name: String,
    val description: String,
    val gradient: List<Color>
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeaponsMenuScreen(
    onCategoryClick: (WeaponCategory) -> Unit,
    onNavigateBack: () -> Unit
) {
    val categories = listOf(
        WeaponCategory(
            "assault_rifles",
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.assault_rifles),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.assault_rifles_desc),
            listOf(Color(0xFFFF3B3B), Color(0xFFFF6B6B))
        ),
        WeaponCategory(
            "sniper_rifles",
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.sniper_rifles),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.sniper_rifles_desc),
            listOf(Color(0xFF00D9FF), Color(0xFF0099FF))
        ),
        WeaponCategory(
            "smgs",
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.smgs),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.smgs_desc),
            listOf(Color(0xFF39FF14), Color(0xFF00FF88))
        ),
        WeaponCategory(
            "shotguns",
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.shotguns),
            stringResource(com.ombustudios.emuladorjuegosprro.R.string.shotguns_desc),
            listOf(Color(0xFFFF9500), Color(0xFFFF6B00))
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.weapons)) },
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
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(categories) { category ->
                        CategoryCard(category, onClick = { onCategoryClick(category) })
                    }
                }
            }
            BannerAdView()
        }
    }
}

@Composable
fun CategoryCard(category: WeaponCategory, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = category.gradient.map { it.copy(alpha = 0.8f) }
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Text(
                    text = category.name,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = category.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
        }
    }
}
