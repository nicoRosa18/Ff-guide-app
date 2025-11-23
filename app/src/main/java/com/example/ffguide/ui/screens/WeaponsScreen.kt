package com.example.ffguide.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Weapon(val name: String, val damage: Int, val rateOfFire: Int, val range: Int)

@Composable
fun WeaponsScreen() {
    val weapons = listOf(
        Weapon("M4A1", 53, 56, 77),
        Weapon("AK47", 61, 56, 72),
        Weapon("SCAR", 53, 61, 60),
        Weapon("GROZA", 61, 58, 77),
        Weapon("AWM", 90, 27, 91),
        Weapon("MP40", 48, 83, 22)
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Weapons Guide",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        LazyColumn {
            items(weapons) { weapon ->
                WeaponItem(weapon)
            }
        }
    }
}

@Composable
fun WeaponItem(weapon: Weapon) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = weapon.name, style = MaterialTheme.typography.titleMedium)
            Text(text = "Damage: ${weapon.damage}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Rate of Fire: ${weapon.rateOfFire}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Range: ${weapon.range}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
