package com.emulador.gameunlocker.ui.extras

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.unit.dp
import com.emulador.gameunlocker.ui.components.CoachAdSlot
import com.emulador.gameunlocker.ui.components.CoachGuideCard
import com.emulador.gameunlocker.ui.components.CoachScaffold
import com.emulador.gameunlocker.ui.components.CoachSectionHeader

@Composable
fun ExtrasHubScreen(
    points: Int,
    onBack: () -> Unit,
    onAccounts: () -> Unit,
    onSkins: () -> Unit,
    onDiamonds: () -> Unit,
    onMacros: () -> Unit,
    onCollab: () -> Unit,
    onPrivacy: () -> Unit
) {
    CoachScaffold(
        title = "Extras",
        subtitle = "Fuera del foco competitivo",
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
            item { CoachSectionHeader(title = "Coleccion") }
            item {
                CoachGuideCard(
                    title = "Cuentas",
                    description = "Explora la seccion de cuentas y objetos desbloqueables.",
                    metadata = "Coleccion",
                    onClick = onAccounts
                )
            }
            item {
                CoachGuideCard(
                    title = "Skins y diamantes",
                    description = "Mantiene estos contenidos disponibles sin ocupar el inicio de mejora.",
                    metadata = "Extras",
                    onClick = onSkins
                )
            }
            item {
                CoachGuideCard(
                    title = "Diamantes",
                    description = "Accede al contenido heredado de diamantes.",
                    metadata = "Extras",
                    onClick = onDiamonds
                )
            }
            item { CoachSectionHeader(title = "Utilidades") }
            item {
                CoachGuideCard(
                    title = "Macros",
                    description = "Revisa la utilidad existente desde una zona secundaria.",
                    metadata = "Utilidad",
                    onClick = onMacros
                )
            }
            item {
                CoachGuideCard(
                    title = "Colaboracion",
                    description = "Contenido de evento y guia complementaria.",
                    metadata = "Evento",
                    onClick = onCollab
                )
            }
            item {
                CoachGuideCard(
                    title = "Privacidad",
                    description = "Consulta politicas y notas legales.",
                    metadata = "Legal",
                    onClick = onPrivacy
                )
            }
        }
    }
}
