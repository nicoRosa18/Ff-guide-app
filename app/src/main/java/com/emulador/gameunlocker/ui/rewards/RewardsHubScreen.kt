package com.emulador.gameunlocker.ui.rewards

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.emulador.gameunlocker.ui.components.CoachAdSlot
import com.emulador.gameunlocker.ui.components.CoachGuideCard
import com.emulador.gameunlocker.ui.components.CoachPrimaryToolCard
import com.emulador.gameunlocker.ui.components.CoachScaffold
import com.emulador.gameunlocker.ui.components.CoachSectionHeader
import com.emulador.gameunlocker.ui.components.CoachShortcutCard

@Composable
fun RewardsHubScreen(
    points: Int,
    onBack: () -> Unit,
    onEarnPoints: () -> Unit,
    onDailyReward: () -> Unit,
    onDailyCodes: () -> Unit,
    onRanking: () -> Unit
) {
    CoachScaffold(
        title = "Recompensas",
        subtitle = "Puntos y progreso",
        points = points,
        onPointsClick = onEarnPoints,
        onBack = onBack,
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
                CoachPrimaryToolCard(
                    eyebrow = "Monetizacion",
                    title = "Gana puntos",
                    description = "Mira anuncios y desbloquea contenido avanzado cuando ya recibiste valor gratis.",
                    primaryAction = "Conseguir puntos",
                    onPrimaryAction = onEarnPoints,
                    secondaryAction = "Ranking",
                    onSecondaryAction = onRanking
                )
            }
            item {
                CoachSectionHeader(title = "Diario")
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CoachShortcutCard(
                        icon = Icons.Default.Star,
                        title = "Reward",
                        description = "Reclamo diario",
                        onClick = onDailyReward,
                        modifier = Modifier.weight(1f)
                    )
                    CoachShortcutCard(
                        icon = Icons.Default.AddCircle,
                        title = "Codigos",
                        description = "Revisa novedades",
                        onClick = onDailyCodes,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            item {
                CoachGuideCard(
                    title = "Usa puntos con criterio",
                    description = "Prioriza configuraciones avanzadas, rutinas y extras que ya sabes que vas a usar.",
                    metadata = "Progreso",
                    onClick = onEarnPoints
                )
            }
        }
    }
}
