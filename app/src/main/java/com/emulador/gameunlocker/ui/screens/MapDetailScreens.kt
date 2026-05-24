package com.emulador.gameunlocker.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.emulador.gameunlocker.data.content.CompetitiveMapDetail
import com.emulador.gameunlocker.data.content.CompetitiveMapRepository
import com.emulador.gameunlocker.ui.components.CoachAdSlot
import com.emulador.gameunlocker.ui.components.CoachGuideCard
import com.emulador.gameunlocker.ui.components.CoachScaffold
import com.emulador.gameunlocker.ui.components.CoachSectionHeader

@Composable
fun MapDetailScreen(
    map: FFMap,
    onHotDropsClick: () -> Unit,
    onLootClick: () -> Unit,
    onRotationsClick: () -> Unit,
    onNavigateBack: () -> Unit
) {
    CoachScaffold(
        title = map.name,
        subtitle = "Mapa competitivo",
        onBack = onNavigateBack,
        adSlot = { CoachAdSlot() }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 20.dp,
                top = padding.calculateTopPadding(),
                end = 20.dp,
                bottom = 18.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                MapHero(map)
            }
            item {
                CoachGuideCard(
                    title = "Plan de juego",
                    description = map.summary,
                    metadata = map.bestFor,
                    onClick = {}
                )
            }
            item {
                CoachSectionHeader(title = "Puntos clave")
            }
            item {
                PointOfInterestGrid(map)
            }
            item {
                CoachSectionHeader(title = "Lectura rapida")
            }
            item {
                MapInfoBlock(
                    title = "Hot drops",
                    items = map.hotDrops,
                    onClick = onHotDropsClick
                )
            }
            item {
                MapInfoBlock(
                    title = "Loot",
                    items = map.lootPlan,
                    onClick = onLootClick
                )
            }
            item {
                MapInfoBlock(
                    title = "Rotaciones",
                    items = map.rotationPlan,
                    onClick = onRotationsClick
                )
            }
        }
    }
}

@Composable
private fun MapHero(map: CompetitiveMapDetail) {
    Card(
        shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(modifier = Modifier.fillMaxWidth().height(210.dp), contentAlignment = Alignment.Center) {
                MiniMapPreview(map = map, modifier = Modifier.fillMaxSize())
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                MapChip(map.sizeLabel)
                MapChip(map.terrain.joinToString(separator = " · "))
            }
        }
    }
}

@Composable
private fun PointOfInterestGrid(map: CompetitiveMapDetail) {
    Card(
        shape = androidx.compose.foundation.shape.RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            map.pointsOfInterest.forEach { poi ->
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = poi.name, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
                        Text(
                            text = "Riesgo ${poi.risk}/5",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    MapChip(if (poi.risk >= 5) "Hot" else if (poi.risk >= 4) "Disputado" else "Control")
                }
            }
        }
    }
}

@Composable
private fun MapInfoBlock(title: String, items: List<String>, onClick: () -> Unit) {
    CoachGuideCard(
        title = title,
        description = items.joinToString(separator = "\n") { "- $it" },
        metadata = "${items.size} tips",
        onClick = onClick
    )
}

@Composable
fun MapHotDropsScreen(mapName: String, onNavigateBack: () -> Unit) {
    MapPlanScreen(
        map = CompetitiveMapRepository().mapDetail(mapName),
        title = "Hot drops",
        subtitle = "Caidas de riesgo",
        items = CompetitiveMapRepository().mapDetail(mapName).hotDrops,
        onNavigateBack = onNavigateBack
    )
}

@Composable
fun MapLootScreen(mapName: String, onNavigateBack: () -> Unit) {
    MapPlanScreen(
        map = CompetitiveMapRepository().mapDetail(mapName),
        title = "Loot",
        subtitle = "Plan de recursos",
        items = CompetitiveMapRepository().mapDetail(mapName).lootPlan,
        onNavigateBack = onNavigateBack
    )
}

@Composable
fun MapRotationsScreen(mapName: String, onNavigateBack: () -> Unit) {
    MapPlanScreen(
        map = CompetitiveMapRepository().mapDetail(mapName),
        title = "Rotaciones",
        subtitle = "Entradas a zona",
        items = CompetitiveMapRepository().mapDetail(mapName).rotationPlan,
        onNavigateBack = onNavigateBack
    )
}

@Composable
private fun MapPlanScreen(
    map: CompetitiveMapDetail,
    title: String,
    subtitle: String,
    items: List<String>,
    onNavigateBack: () -> Unit
) {
    CoachScaffold(
        title = title,
        subtitle = "${map.name} · $subtitle",
        onBack = onNavigateBack,
        adSlot = { CoachAdSlot() }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 20.dp,
                top = padding.calculateTopPadding(),
                end = 20.dp,
                bottom = 18.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                MiniMapPreview(map = map, modifier = Modifier.fillMaxWidth().height(220.dp))
            }
            items.forEachIndexed { index, body ->
                item {
                    MapInfoRow(
                        iconType = if (index == 0) MapInfoIcon.HOT else MapInfoIcon.INFO,
                        title = "Paso ${index + 1}",
                        body = body
                    )
                }
            }
        }
    }
}
