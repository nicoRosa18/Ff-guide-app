package com.emulador.gameunlocker.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.emulador.gameunlocker.data.content.CompetitiveGuideRepository
import com.emulador.gameunlocker.data.content.GuideSummary
import com.emulador.gameunlocker.ui.components.CoachAdSlot
import com.emulador.gameunlocker.ui.components.CoachGuideCard
import com.emulador.gameunlocker.ui.components.CoachPrimaryToolCard
import com.emulador.gameunlocker.ui.components.CoachScaffold
import com.emulador.gameunlocker.ui.components.CoachSectionHeader
import com.emulador.gameunlocker.ui.components.CoachShortcutCard

@Composable
fun CoachHomeScreen(
    points: Int,
    onSensitivity: () -> Unit,
    onPresets: () -> Unit,
    onGuides: () -> Unit,
    onWeapons: () -> Unit,
    onMaps: () -> Unit,
    onTraining: () -> Unit,
    onCharacters: () -> Unit,
    onTips: () -> Unit,
    onEarnPoints: () -> Unit,
    onDailyReward: () -> Unit,
    onDailyCodes: () -> Unit,
    onRanking: () -> Unit,
    onRewards: () -> Unit,
    onExtras: () -> Unit
) {
    val repository = CompetitiveGuideRepository()
    val homeGuides = repository.homeGuides().take(3)
    val warmup = repository.trainingRoutines().first()

    CoachScaffold(
        title = "Mejora tu juego",
        subtitle = "Premios FF",
        points = points,
        onPointsClick = onEarnPoints,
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                CoachPrimaryToolCard(
                    eyebrow = "Pilar principal",
                    title = "Sensi Lab",
                    description = "Responde unas preguntas y prueba una configuracion inicial para tu control.",
                    primaryAction = "Iniciar asistente",
                    onPrimaryAction = onSensitivity,
                    secondaryAction = "Presets",
                    onSecondaryAction = onPresets
                )
            }

            item {
                CoachSectionHeader(title = "Mejora por objetivo", action = "Ver guias", onAction = onGuides)
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CoachShortcutCard(
                        icon = Icons.Default.Star,
                        title = "Meta",
                        description = "Armas y loadouts",
                        onClick = onWeapons,
                        modifier = Modifier.weight(1f)
                    )
                    CoachShortcutCard(
                        icon = Icons.Default.Info,
                        title = "Mapas",
                        description = "Drops y rotaciones",
                        onClick = onMaps,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CoachShortcutCard(
                        icon = Icons.Default.AddCircle,
                        title = "Entrena",
                        description = "Rutinas y practica",
                        onClick = onTraining,
                        modifier = Modifier.weight(1f)
                    )
                    CoachShortcutCard(
                        icon = Icons.Default.Star,
                        title = "Personajes",
                        description = "Roles y sinergia",
                        onClick = onCharacters,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                CoachSectionHeader(title = "Lo mas util ahora", action = "Ver tips", onAction = onTips)
            }

            homeGuides.forEach { guide ->
                item(key = guide.id) {
                    CoachGuideCard(
                        title = guide.title,
                        description = guide.description,
                        metadata = guideMetadata(guide),
                        onClick = guideDestination(
                            guide = guide,
                            onSensitivity = onSensitivity,
                            onWeapons = onWeapons,
                            onMaps = onMaps,
                            onTraining = onTraining
                        )
                    )
                }
            }

            item {
                CoachGuideCard(
                    title = warmup.title,
                    description = warmup.steps.first(),
                    metadata = "${warmup.minutes} min · Rutina",
                    onClick = onTraining
                )
            }

            item {
                CoachSectionHeader(title = "Recompensas", action = "Abrir", onAction = onRewards)
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CoachShortcutCard(
                        icon = Icons.Default.Star,
                        title = "Puntos",
                        description = "Gana y desbloquea",
                        onClick = onEarnPoints,
                        modifier = Modifier.weight(1f)
                    )
                    CoachShortcutCard(
                        icon = Icons.Default.AddCircle,
                        title = "Diario",
                        description = "Reward y codigos",
                        onClick = onDailyReward,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                CoachGuideCard(
                    title = "Codigos diarios",
                    description = "Revisa el area de recompensas sin perder el foco de mejora.",
                    metadata = "Recompensas",
                    onClick = onDailyCodes
                )
            }

            item {
                CoachGuideCard(
                    title = "Extras y coleccion",
                    description = "Skins, colaboraciones, cuentas y utilidades siguen disponibles fuera del foco competitivo.",
                    metadata = "Secundario",
                    onClick = onExtras
                )
            }
        }
    }
}

private fun guideMetadata(guide: GuideSummary): String =
    guide.goals.joinToString(separator = " · ") { goal -> goal.name.lowercase().replaceFirstChar(Char::uppercase) }

private fun guideDestination(
    guide: GuideSummary,
    onSensitivity: () -> Unit,
    onWeapons: () -> Unit,
    onMaps: () -> Unit,
    onTraining: () -> Unit
): () -> Unit = when (guide.id) {
    "sensitivity-foundation" -> onSensitivity
    "loadout-range-pairs" -> onWeapons
    "rotation-basics" -> onMaps
    else -> onTraining
}
