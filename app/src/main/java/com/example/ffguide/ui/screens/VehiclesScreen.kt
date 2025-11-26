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

data class Vehicle(val name: String, val speed: String, val seats: Int, val terrain: String)

@Composable
fun VehiclesScreen(onNavigateBack: () -> Unit) {
    val vehicles = listOf(
        Vehicle("Monster Truck", "Fast", 4, "All-terrain"),
        Vehicle("Sports Car", "Very Fast", 2, "Road"),
        Vehicle("Motorcycle", "Fast", 2, "Road"),
        Vehicle("Tuk Tuk", "Medium", 3, "Road"),
        Vehicle("Amphibious", "Medium", 4, "Land & Water"),
        Vehicle("Snowboard", "Fast", 1, "Snow")
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.weight(1f).padding(16.dp)) {
            Text(
                text = "Vehicles",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(vehicles) { vehicle ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A2E))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = vehicle.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.White)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = "Speed: ${vehicle.speed} | Seats: ${vehicle.seats}", style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.8f))
                            Text(text = "Terrain: ${vehicle.terrain}", style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.7f))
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
