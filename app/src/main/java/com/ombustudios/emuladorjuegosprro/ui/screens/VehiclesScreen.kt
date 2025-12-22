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

data class Vehicle(val name: String, val speed: String, val seats: Int, val terrain: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VehiclesScreen(onNavigateBack: () -> Unit) {
    val vehicles = listOf(
        Vehicle(stringResource(com.ombustudios.emuladorjuegosprro.R.string.veh_monster), stringResource(com.ombustudios.emuladorjuegosprro.R.string.speed_fast), 4, stringResource(com.ombustudios.emuladorjuegosprro.R.string.terr_all)),
        Vehicle(stringResource(com.ombustudios.emuladorjuegosprro.R.string.veh_sports), stringResource(com.ombustudios.emuladorjuegosprro.R.string.speed_vfast), 2, stringResource(com.ombustudios.emuladorjuegosprro.R.string.terr_road)),
        Vehicle(stringResource(com.ombustudios.emuladorjuegosprro.R.string.veh_moto), stringResource(com.ombustudios.emuladorjuegosprro.R.string.speed_fast), 2, stringResource(com.ombustudios.emuladorjuegosprro.R.string.terr_road)),
        Vehicle(stringResource(com.ombustudios.emuladorjuegosprro.R.string.veh_tuk), stringResource(com.ombustudios.emuladorjuegosprro.R.string.speed_med), 3, stringResource(com.ombustudios.emuladorjuegosprro.R.string.terr_road)),
        Vehicle(stringResource(com.ombustudios.emuladorjuegosprro.R.string.veh_amph), stringResource(com.ombustudios.emuladorjuegosprro.R.string.speed_med), 4, stringResource(com.ombustudios.emuladorjuegosprro.R.string.terr_land_water)),
        Vehicle(stringResource(com.ombustudios.emuladorjuegosprro.R.string.veh_snow), stringResource(com.ombustudios.emuladorjuegosprro.R.string.speed_fast), 1, stringResource(com.ombustudios.emuladorjuegosprro.R.string.terr_snow))
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.vehicles_title)) },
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
                    items(vehicles) { vehicle ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A2E))
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(text = vehicle.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.White)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(text = "${stringResource(com.ombustudios.emuladorjuegosprro.R.string.label_speed)} ${vehicle.speed} | ${stringResource(com.ombustudios.emuladorjuegosprro.R.string.label_seats)} ${vehicle.seats}", style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.8f))
                                Text(text = "${stringResource(com.ombustudios.emuladorjuegosprro.R.string.label_terrain)} ${vehicle.terrain}", style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.7f))
                            }
                        }
                    }
                }
            }
            BannerAdView()
        }
    }
}
