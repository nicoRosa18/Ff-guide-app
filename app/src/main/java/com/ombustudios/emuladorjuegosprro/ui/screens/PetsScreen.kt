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
import com.ombustudios.emuladorjuegosprro.ui.components.BannerAdView

data class Pet(val name: String, val skill: String, val description: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetsScreen(onNavigateBack: () -> Unit) {
    val pets = listOf(
        Pet(stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_ottero_name), stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_ottero_skill), stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_ottero_desc)),
        Pet(stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_falco_name), stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_falco_skill), stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_falco_desc)),
        Pet(stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_rockie_name), stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_rockie_skill), stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_rockie_desc)),
        Pet(stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_poring_name), stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_poring_skill), stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_poring_desc)),
        Pet(stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_sensei_name), stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_sensei_skill), stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_sensei_desc)),
        Pet(stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_hop_name), stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_hop_skill), stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_hop_desc))
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.pet_skills)) },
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
                }
            }
            BannerAdView()
        }
    }
}
