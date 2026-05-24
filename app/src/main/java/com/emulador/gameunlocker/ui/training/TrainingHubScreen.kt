package com.emulador.gameunlocker.ui.training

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
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.emulador.gameunlocker.data.content.CompetitiveGuideRepository
import com.emulador.gameunlocker.ui.components.CoachAdSlot
import com.emulador.gameunlocker.ui.components.CoachGuideCard
import com.emulador.gameunlocker.ui.components.CoachPrimaryToolCard
import com.emulador.gameunlocker.ui.components.CoachScaffold
import com.emulador.gameunlocker.ui.components.CoachSectionHeader
import com.emulador.gameunlocker.ui.components.CoachShortcutCard

@Composable
fun TrainingHubScreen(
    points: Int,
    onBack: () -> Unit,
    onSensitivity: () -> Unit,
    onTargetShooter: () -> Unit,
    onReflexTest: () -> Unit,
    onMiniGames: () -> Unit
) {
    val repository = remember { CompetitiveGuideRepository() }

    CoachScaffold(
        title = "Entrenamiento",
        subtitle = "Practica con foco",
        points = points,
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
                    eyebrow = "Antes de ranked",
                    title = "Valida tu sensibilidad",
                    description = "Ajusta una base primero y cambia solo una variable por tanda de partidas.",
                    primaryAction = "Abrir Sensi",
                    onPrimaryAction = onSensitivity,
                    secondaryAction = "Minijuegos",
                    onSecondaryAction = onMiniGames
                )
            }
            item {
                CoachSectionHeader(title = "Herramientas rapidas")
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CoachShortcutCard(
                        icon = Icons.Default.Star,
                        title = "Aim",
                        description = "Target shooter",
                        onClick = onTargetShooter,
                        modifier = Modifier.weight(1f)
                    )
                    CoachShortcutCard(
                        icon = Icons.Default.AddCircle,
                        title = "Reflejos",
                        description = "Reaccion corta",
                        onClick = onReflexTest,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            item {
                CoachSectionHeader(title = "Rutinas")
            }
            repository.trainingRoutines().forEach { routine ->
                item(key = routine.id) {
                    CoachGuideCard(
                        title = routine.title,
                        description = routine.steps.joinToString(separator = " "),
                        metadata = "${routine.minutes} min · ${routine.levels.size} niveles",
                        onClick = onTargetShooter
                    )
                }
            }
        }
    }
}
