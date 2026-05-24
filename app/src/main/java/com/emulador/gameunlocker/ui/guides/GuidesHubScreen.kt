package com.emulador.gameunlocker.ui.guides

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.emulador.gameunlocker.data.content.CompetitiveGuideRepository
import com.emulador.gameunlocker.data.content.GuideDetail
import com.emulador.gameunlocker.data.content.GuideSummary
import com.emulador.gameunlocker.data.content.PlayerLevel
import com.emulador.gameunlocker.ui.components.CoachAdSlot
import com.emulador.gameunlocker.ui.components.CoachGuideCard
import com.emulador.gameunlocker.ui.components.CoachScaffold
import com.emulador.gameunlocker.ui.components.CoachSectionHeader
import com.emulador.gameunlocker.ui.components.CoachShortcutCard

@Composable
fun GuidesHubScreen(
    points: Int,
    onBack: () -> Unit,
    onSensitivity: () -> Unit,
    onWeapons: () -> Unit,
    onMaps: () -> Unit,
    onCharacters: () -> Unit,
    onTips: () -> Unit,
    onTraining: () -> Unit
) {
    val repository = remember { CompetitiveGuideRepository() }
    var level by remember { mutableStateOf(PlayerLevel.INTERMEDIATE) }
    var selectedGuideId by remember { mutableStateOf<String?>(null) }
    val selectedGuide = selectedGuideId?.let { repository.guideDetail(it) }

    CoachScaffold(
        title = selectedGuide?.title ?: "Guias",
        subtitle = selectedGuide?.let { "Plan accionable" } ?: "Mejora por nivel",
        points = points,
        onBack = if (selectedGuide != null) {
            { selectedGuideId = null }
        } else {
            onBack
        },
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
            if (selectedGuide != null) {
                guideDetailContent(
                    detail = selectedGuide,
                    onSensitivity = onSensitivity,
                    onWeapons = onWeapons,
                    onMaps = onMaps,
                    onCharacters = onCharacters,
                    onTips = onTips,
                    onTraining = onTraining
                )
                return@LazyColumn
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    PlayerLevel.entries.forEach { option ->
                        OutlinedButton(
                            onClick = { level = option },
                            modifier = Modifier.weight(1f),
                            enabled = level != option
                        ) {
                            Text(option.label())
                        }
                    }
                }
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CoachShortcutCard(
                        icon = Icons.Default.Star,
                        title = "Sensi",
                        description = "Ajuste y HUD",
                        onClick = onSensitivity,
                        modifier = Modifier.weight(1f)
                    )
                    CoachShortcutCard(
                        icon = Icons.Default.Info,
                        title = "Meta",
                        description = "Armas y mapa",
                        onClick = onWeapons,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            item {
                CoachSectionHeader(title = "Seleccion para ${level.label()}")
            }
            repository.guidesFor(level).forEach { guide ->
                item(key = guide.id) {
                    CoachGuideCard(
                        title = guide.title,
                        description = guide.description,
                        metadata = guide.metadata(),
                        onClick = { selectedGuideId = guide.id }
                    )
                }
            }
        }
    }
}

private fun androidx.compose.foundation.lazy.LazyListScope.guideDetailContent(
    detail: GuideDetail,
    onSensitivity: () -> Unit,
    onWeapons: () -> Unit,
    onMaps: () -> Unit,
    onCharacters: () -> Unit,
    onTips: () -> Unit,
    onTraining: () -> Unit
) {
    item {
        CoachGuideCard(
            title = "Como usar esta guia",
            description = detail.summary,
            metadata = "Metodo",
            onClick = {}
        )
    }
    item {
        GuideActionSection(title = "Quick wins", items = detail.quickWins)
    }
    item {
        GuideActionSection(title = "Practica recomendada", items = detail.drills)
    }
    item {
        GuideActionSection(title = "Errores comunes", items = detail.commonMistakes)
    }
    item {
        GuideActionSection(title = "Checkpoint", items = detail.checkpoints)
    }
    detail.premiumHook?.let { hook ->
        item {
            CoachGuideCard(
                title = "Avanzado",
                description = hook,
                metadata = "Desbloqueable",
                onClick = detail.destination(
                    onSensitivity = onSensitivity,
                    onWeapons = onWeapons,
                    onMaps = onMaps,
                    onCharacters = onCharacters,
                    onTips = onTips,
                    onTraining = onTraining
                )
            )
        }
    }
    item {
        Button(
            onClick = detail.destination(
                onSensitivity = onSensitivity,
                onWeapons = onWeapons,
                onMaps = onMaps,
                onCharacters = onCharacters,
                onTips = onTips,
                onTraining = onTraining
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Abrir herramienta relacionada")
        }
    }
}

@Composable
private fun GuideActionSection(title: String, items: List<String>) {
    CoachGuideCard(
        title = title,
        description = items.joinToString(separator = "\n") { item -> "- $item" },
        metadata = "${items.size} pasos",
        onClick = {}
    )
}

private fun PlayerLevel.label(): String = when (this) {
    PlayerLevel.BEGINNER -> "Inicio"
    PlayerLevel.INTERMEDIATE -> "Inter"
    PlayerLevel.COMPETITIVE -> "Comp"
}

private fun GuideSummary.metadata(): String {
    val patch = if (patchSensitive && reviewedAt != null) " · Rev $reviewedAt" else ""
    return goals.joinToString(separator = " · ") { it.name.lowercase().replaceFirstChar(Char::uppercase) } + patch
}

private fun GuideSummary.destination(
    onSensitivity: () -> Unit,
    onWeapons: () -> Unit,
    onMaps: () -> Unit,
    onCharacters: () -> Unit,
    onTips: () -> Unit,
    onTraining: () -> Unit
): () -> Unit = id.destination(onSensitivity, onWeapons, onMaps, onCharacters, onTips, onTraining)

private fun GuideDetail.destination(
    onSensitivity: () -> Unit,
    onWeapons: () -> Unit,
    onMaps: () -> Unit,
    onCharacters: () -> Unit,
    onTips: () -> Unit,
    onTraining: () -> Unit
): () -> Unit = id.destination(onSensitivity, onWeapons, onMaps, onCharacters, onTips, onTraining)

private fun String.destination(
    onSensitivity: () -> Unit,
    onWeapons: () -> Unit,
    onMaps: () -> Unit,
    onCharacters: () -> Unit,
    onTips: () -> Unit,
    onTraining: () -> Unit
): () -> Unit = when (this) {
    "sensitivity-foundation" -> onSensitivity
    "loadout-range-pairs" -> onWeapons
    "rotation-basics" -> onMaps
    "role-synergy" -> onCharacters
    "warmup-routine" -> onTraining
    else -> onTips
}
