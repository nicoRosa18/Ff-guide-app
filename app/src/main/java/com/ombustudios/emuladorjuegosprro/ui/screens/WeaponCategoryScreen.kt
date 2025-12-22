package com.ombustudios.emuladorjuegosprro.ui.screens

import androidx.compose.foundation.clickable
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
import androidx.compose.ui.res.stringResource
import com.ombustudios.emuladorjuegosprro.ui.components.BannerAdView

data class Weapon(
    val id: String,
    val nameRes: Int,
    val damage: Int,
    val fireRate: Int,
    val range: Int,
    val magazine: Int,
    val gradient: List<Color>
)

fun getWeaponsForCategory(categoryId: String): List<Weapon> {
    return when (categoryId) {
        "assault_rifles" -> listOf(
            Weapon("m4a1", com.ombustudios.emuladorjuegosprro.R.string.weapon_m4a1, 53, 56, 77, 30, listOf(Color(0xFFFF3B3B), Color(0xFFFF6B6B))),
            Weapon("ak47", com.ombustudios.emuladorjuegosprro.R.string.weapon_ak47, 61, 56, 72, 30, listOf(Color(0xFFFF3B3B), Color(0xFFFF6B6B))),
            Weapon("scar", com.ombustudios.emuladorjuegosprro.R.string.weapon_scar, 53, 61, 60, 30, listOf(Color(0xFFFF3B3B), Color(0xFFFF6B6B))),
            Weapon("groza", com.ombustudios.emuladorjuegosprro.R.string.weapon_groza, 61, 58, 77, 30, listOf(Color(0xFFFF3B3B), Color(0xFFFF6B6B))),
            Weapon("m14", com.ombustudios.emuladorjuegosprro.R.string.weapon_m14, 77, 35, 85, 15, listOf(Color(0xFFFF3B3B), Color(0xFFFF6B6B))),
            Weapon("an94", com.ombustudios.emuladorjuegosprro.R.string.weapon_an94, 60, 60, 75, 30, listOf(Color(0xFFFF3B3B), Color(0xFFFF6B6B)))
        )
        "sniper_rifles" -> listOf(
            Weapon("awm", com.ombustudios.emuladorjuegosprro.R.string.weapon_awm, 90, 27, 91, 5, listOf(Color(0xFF00D9FF), Color(0xFF0099FF))),
            Weapon("kar98k", com.ombustudios.emuladorjuegosprro.R.string.weapon_kar98k, 90, 27, 84, 5, listOf(Color(0xFF00D9FF), Color(0xFF0099FF))),
            Weapon("m82b", com.ombustudios.emuladorjuegosprro.R.string.weapon_m82b, 90, 30, 90, 8, listOf(Color(0xFF00D9FF), Color(0xFF0099FF))),
            Weapon("svd", com.ombustudios.emuladorjuegosprro.R.string.weapon_svd, 89, 35, 82, 10, listOf(Color(0xFF00D9FF), Color(0xFF0099FF)))
        )
        "smgs" -> listOf(
            Weapon("mp40", com.ombustudios.emuladorjuegosprro.R.string.weapon_mp40, 48, 83, 22, 20, listOf(Color(0xFF39FF14), Color(0xFF00FF88))),
            Weapon("thompson", com.ombustudios.emuladorjuegosprro.R.string.weapon_thompson, 48, 80, 26, 25, listOf(Color(0xFF39FF14), Color(0xFF00FF88))),
            Weapon("mp5", com.ombustudios.emuladorjuegosprro.R.string.weapon_mp5, 48, 78, 30, 30, listOf(Color(0xFF39FF14), Color(0xFF00FF88))),
            Weapon("vector", com.ombustudios.emuladorjuegosprro.R.string.weapon_vector, 45, 91, 18, 25, listOf(Color(0xFF39FF14), Color(0xFF00FF88)))
        )
        "shotguns" -> listOf(
            Weapon("m1887", com.ombustudios.emuladorjuegosprro.R.string.weapon_m1887, 94, 36, 10, 2, listOf(Color(0xFFFF9500), Color(0xFFFF6B00))),
            Weapon("m1014", com.ombustudios.emuladorjuegosprro.R.string.weapon_m1014, 94, 45, 12, 6, listOf(Color(0xFFFF9500), Color(0xFFFF6B00))),
            Weapon("spas12", com.ombustudios.emuladorjuegosprro.R.string.weapon_spas12, 94, 40, 11, 6, listOf(Color(0xFFFF9500), Color(0xFFFF6B00)))
        )
        else -> emptyList()
    }
}

fun getWeaponById(weaponId: String): Weapon? {
    val categories = listOf("assault_rifles", "sniper_rifles", "smgs", "shotguns")
    for (category in categories) {
        val weapon = getWeaponsForCategory(category).find { it.id == weaponId }
        if (weapon != null) return weapon
    }
    return null
}

@Composable
fun WeaponCategoryScreen(
    category: WeaponCategory,
    onWeaponClick: (Weapon) -> Unit,
    onNavigateBack: () -> Unit
) {
    val weapons = getWeaponsForCategory(category.id)

    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.weight(1f).padding(16.dp)) {
            Text(
                text = category.name,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(weapons) { weapon ->
                    WeaponCard(weapon, onClick = { onWeaponClick(weapon) })
                }
                
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(onClick = onNavigateBack, modifier = Modifier.fillMaxWidth()) {
                        Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.back_to_weapons))
                    }
                }
            }
        }
        BannerAdView()
    }
}

@Composable
fun WeaponCard(weapon: Weapon, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A2E))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(weapon.nameRes),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${stringResource(com.ombustudios.emuladorjuegosprro.R.string.damage)}: ${weapon.damage} | ${stringResource(com.ombustudios.emuladorjuegosprro.R.string.fire_rate)}: ${weapon.fireRate}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }
    }
}
