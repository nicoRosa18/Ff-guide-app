package com.ombustudios.emuladorjuegosprro.ui.screens
import androidx.compose.material.icons.filled.ArrowBack

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.stringArrayResource
import com.ombustudios.emuladorjuegosprro.ui.components.BannerAdView

data class Tip(val category: String, val tips: List<String>)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TipsScreen(onNavigateBack: () -> Unit) {
    val tipCategories = listOf(
        Tip(stringResource(com.ombustudios.emuladorjuegosprro.R.string.tips_combat_title),
            stringArrayResource(com.ombustudios.emuladorjuegosprro.R.array.tips_combat_list).toList()),
        Tip(stringResource(com.ombustudios.emuladorjuegosprro.R.string.tips_survival_title),
            stringArrayResource(com.ombustudios.emuladorjuegosprro.R.array.tips_survival_list).toList()),
        Tip(stringResource(com.ombustudios.emuladorjuegosprro.R.string.tips_looting_title),
            stringArrayResource(com.ombustudios.emuladorjuegosprro.R.array.tips_looting_list).toList()),
        Tip(stringResource(com.ombustudios.emuladorjuegosprro.R.string.tips_squad_title),
            stringArrayResource(com.ombustudios.emuladorjuegosprro.R.array.tips_squad_list).toList())
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.tips_tricks)) },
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
            .padding(paddingValues)) {
            Column(modifier = Modifier.weight(1f).padding(16.dp)) {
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
                }
            }
            BannerAdView()
        }
    }
}
