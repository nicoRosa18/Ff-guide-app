package com.emulador.gameunlocker.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.emulador.gameunlocker.data.content.CompetitiveMapDetail
import com.emulador.gameunlocker.data.content.CompetitiveMapRepository
import com.emulador.gameunlocker.data.content.MapTempo
import com.emulador.gameunlocker.ui.components.CoachAdSlot
import com.emulador.gameunlocker.ui.components.CoachScaffold
import com.emulador.gameunlocker.ui.components.CoachSectionHeader

typealias FFMap = CompetitiveMapDetail

@Composable
fun MapsMenuScreen(
    onMapClick: (FFMap) -> Unit,
    onNavigateBack: () -> Unit
) {
    val maps = remember { CompetitiveMapRepository().allMaps() }

    CoachScaffold(
        title = "Mapas",
        subtitle = "Rotaciones y drops",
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
                CoachSectionHeader(title = "Elige un mapa")
            }
            items(maps, key = { it.id }) { map ->
                CompetitiveMapCard(map = map, onClick = { onMapClick(map) })
            }
        }
    }
}

@Composable
private fun CompetitiveMapCard(map: CompetitiveMapDetail, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MiniMapPreview(
                    map = map,
                    modifier = Modifier.size(width = 112.dp, height = 88.dp)
                )
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(text = map.name, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                    Text(
                        text = map.summary,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        MapChip(map.sizeLabel)
                        MapChip(map.tempo.label())
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                map.terrain.take(3).forEach { terrain ->
                    MapChip(terrain)
                }
            }
        }
    }
}

fun mapArtRes(mapId: String): Int? = when (mapId) {
    "bermuda" -> com.emulador.gameunlocker.R.drawable.map_bermuda
    "purgatory" -> com.emulador.gameunlocker.R.drawable.map_purgatory
    "kalahari" -> com.emulador.gameunlocker.R.drawable.map_kalahari
    "alpine" -> com.emulador.gameunlocker.R.drawable.map_alpine
    "nexterra" -> com.emulador.gameunlocker.R.drawable.map_nexterra
    else -> null
}

@Composable
fun MiniMapPreview(map: CompetitiveMapDetail, modifier: Modifier = Modifier) {
    val art = mapArtRes(map.id)
    if (art != null) {
        androidx.compose.foundation.Image(
            painter = androidx.compose.ui.res.painterResource(id = art),
            contentDescription = map.name,
            contentScale = androidx.compose.ui.layout.ContentScale.Crop,
            modifier = modifier.clip(RoundedCornerShape(12.dp))
        )
        return
    }
    val palette = mapPalette(map.id)
    Box(
        modifier = modifier
            .background(color = palette.background, shape = RoundedCornerShape(12.dp))
            .padding(6.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val island = Path().apply {
                moveTo(w * 0.18f, h * 0.18f)
                quadraticBezierTo(w * 0.50f, h * 0.00f, w * 0.82f, h * 0.18f)
                quadraticBezierTo(w * 1.02f, h * 0.50f, w * 0.78f, h * 0.84f)
                quadraticBezierTo(w * 0.45f, h * 1.02f, w * 0.16f, h * 0.78f)
                quadraticBezierTo(w * -0.02f, h * 0.48f, w * 0.18f, h * 0.18f)
                close()
            }
            drawPath(
                path = island,
                brush = Brush.linearGradient(listOf(palette.landA, palette.landB))
            )
            drawPath(path = island, color = palette.line, style = Stroke(width = 2.dp.toPx()))

            drawLine(
                color = palette.route,
                start = Offset(w * 0.22f, h * 0.72f),
                end = Offset(w * 0.78f, h * 0.28f),
                strokeWidth = 2.dp.toPx()
            )
            drawLine(
                color = palette.route.copy(alpha = 0.65f),
                start = Offset(w * 0.26f, h * 0.28f),
                end = Offset(w * 0.72f, h * 0.70f),
                strokeWidth = 1.5.dp.toPx()
            )

            map.pointsOfInterest.take(6).forEach { poi ->
                val center = Offset(w * poi.x, h * poi.y)
                val radius = (3 + poi.risk).dp.toPx() / 2f
                drawCircle(color = palette.hot.copy(alpha = 0.22f), radius = radius * 2.5f, center = center)
                drawCircle(color = palette.hot, radius = radius, center = center)
                drawCircle(color = Color.White.copy(alpha = 0.85f), radius = radius / 2f, center = center)
            }

            drawRect(
                color = Color.White.copy(alpha = 0.14f),
                topLeft = Offset(w * 0.58f, h * 0.10f),
                size = Size(w * 0.24f, h * 0.12f)
            )
        }
    }
}

@Composable
fun MapChip(label: String) {
    Surface(
        shape = RoundedCornerShape(999.dp),
        color = MaterialTheme.colorScheme.secondaryContainer
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold,
            style = MaterialTheme.typography.labelSmall
        )
    }
}

@Composable
fun MapInfoRow(iconType: MapInfoIcon, title: String, body: String) {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.Top) {
        Surface(
            color = MaterialTheme.colorScheme.secondaryContainer,
            shape = RoundedCornerShape(10.dp)
        ) {
            Icon(
                imageVector = when (iconType) {
                    MapInfoIcon.HOT -> Icons.Default.Star
                    MapInfoIcon.INFO -> Icons.Default.Info
                },
                contentDescription = null,
                modifier = Modifier.padding(8.dp).size(18.dp),
                tint = MaterialTheme.colorScheme.primary
            )
        }
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(text = title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
            Text(text = body, color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
        }
    }
}

enum class MapInfoIcon {
    HOT,
    INFO
}

private data class MapPalette(
    val background: Color,
    val landA: Color,
    val landB: Color,
    val line: Color,
    val route: Color,
    val hot: Color
)

private fun mapPalette(id: String): MapPalette = when (id) {
    "purgatory" -> MapPalette(
        background = Color(0xFFEFE7D7),
        landA = Color(0xFFC5A46A),
        landB = Color(0xFF806A45),
        line = Color(0xFF604B31),
        route = Color(0xFF1B5CFF),
        hot = Color(0xFFD84D2A)
    )
    "kalahari" -> MapPalette(
        background = Color(0xFFF3DFB9),
        landA = Color(0xFFE0B66B),
        landB = Color(0xFF9C6934),
        line = Color(0xFF6D431F),
        route = Color(0xFF1B5CFF),
        hot = Color(0xFFC62828)
    )
    "alpine" -> MapPalette(
        background = Color(0xFFE8F1F7),
        landA = Color(0xFFBBD7EA),
        landB = Color(0xFF6C8DA6),
        line = Color(0xFF4B687E),
        route = Color(0xFF1B5CFF),
        hot = Color(0xFF0E7490)
    )
    "nexterra" -> MapPalette(
        background = Color(0xFFE7EEF6),
        landA = Color(0xFFA6D8D0),
        landB = Color(0xFF5266A2),
        line = Color(0xFF34437A),
        route = Color(0xFF14B8A6),
        hot = Color(0xFFE11D48)
    )
    else -> MapPalette(
        background = Color(0xFFE8F2EA),
        landA = Color(0xFF8FC39D),
        landB = Color(0xFF4C7A5C),
        line = Color(0xFF345640),
        route = Color(0xFF1B5CFF),
        hot = Color(0xFFE8592A)
    )
}

private fun MapTempo.label(): String = when (this) {
    MapTempo.SLOW -> "Tempo lento"
    MapTempo.BALANCED -> "Balanceado"
    MapTempo.FAST -> "Tempo rapido"
}

