package com.emulador.gameunlocker.ui.glossary

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.emulador.gameunlocker.ui.components.CoachAdSlot
import com.emulador.gameunlocker.ui.components.CoachScaffold
import com.emulador.gameunlocker.ui.components.CoachSectionHeader

data class GlossaryTerm(val term: String, val definition: String, val category: String)

object GlossaryRepository {
    val terms = listOf(
        GlossaryTerm("Booyah", "Ganar la partida: ser el ultimo jugador o escuadra en pie.", "Basicos"),
        GlossaryTerm("Zona segura", "Circulo azul que se cierra por fases. Fuera de ella pierdes vida cada segundo.", "Basicos"),
        GlossaryTerm("Airdrop", "Caja que cae del avion con loot de alto nivel. Atrae a muchos equipos: entra solo si tienes ventaja.", "Basicos"),
        GlossaryTerm("Loot", "Todo lo que recoges en el mapa: armas, chalecos, cascos, botiquines y municion.", "Basicos"),
        GlossaryTerm("Hot drop", "Zona de aterrizaje muy concurrida. Mucho loot y mucha pelea temprana.", "Basicos"),
        GlossaryTerm("Rush", "Avanzar de forma agresiva sobre un enemigo para cerrar la pelea rapido.", "Combate"),
        GlossaryTerm("Gloo wall", "Pared de hielo desplegable. Clave para cubrirte, curarte o cortar lineas de tiro.", "Combate"),
        GlossaryTerm("Drag headshot", "Arrastrar la mira hacia arriba al disparar para que las balas suban a la cabeza.", "Combate"),
        GlossaryTerm("One tap", "Matar o tumbar a un rival con un solo disparo a la cabeza, tipico de escopetas y Desert Eagle.", "Combate"),
        GlossaryTerm("Knock", "Tumbar a un enemigo. Queda en el suelo y su equipo puede revivirlo.", "Combate"),
        GlossaryTerm("Third party", "Un tercer equipo que entra a una pelea ya iniciada para aprovechar a los dos debilitados.", "Combate"),
        GlossaryTerm("Peek", "Asomarte desde una cobertura para disparar y volver a cubrirte.", "Combate"),
        GlossaryTerm("Pre-fire", "Disparar antes de ver al enemigo, en la esquina donde sabes que aparecera.", "Combate"),
        GlossaryTerm("Spray", "Disparo continuo en automatico. Necesita control de retroceso.", "Combate"),
        GlossaryTerm("Rotacion", "Moverte por el mapa hacia la proxima zona segura con un plan y coberturas.", "Estrategia"),
        GlossaryTerm("Camper", "Jugador que espera escondido en un punto en vez de moverse.", "Estrategia"),
        GlossaryTerm("High ground", "Posicion elevada. Da mejor vision y mas cobertura que el rival en el llano.", "Estrategia"),
        GlossaryTerm("Endgame", "Ultimas zonas de la partida. Importa mas la posicion que las kills.", "Estrategia"),
        GlossaryTerm("IGL", "In-game leader: el jugador que toma las decisiones de rotacion y ataque del equipo.", "Estrategia"),
        GlossaryTerm("Callout", "Informacion corta y precisa al equipo: direccion, distancia y cuantos enemigos.", "Estrategia"),
        GlossaryTerm("Sensibilidad", "Velocidad con la que se mueve la camara o la mira al deslizar el dedo.", "Configuracion"),
        GlossaryTerm("HUD", "Disposicion de botones en pantalla. Se personaliza en Ajustes > Controles.", "Configuracion"),
        GlossaryTerm("DPI", "Densidad de pixeles del telefono. Influye en cuanto recorre la mira con el mismo gesto.", "Configuracion"),
        GlossaryTerm("FPS", "Imagenes por segundo. Mas FPS hace el juego mas fluido y la mira mas predecible.", "Configuracion"),
        GlossaryTerm("Garras", "Jugar con 3 o 4 dedos para moverte, apuntar y disparar a la vez.", "Configuracion"),
        GlossaryTerm("Clasificatoria", "Modo ranked: sumas o pierdes puntos de rango segun tu posicion y kills.", "Modos"),
        GlossaryTerm("Duelo de escuadras", "Clash Squad: rondas 4v4 en mapa reducido, con economia para comprar armas.", "Modos"),
        GlossaryTerm("Pase Booyah", "Pase de temporada con recompensas cosmeticas que se desbloquean jugando.", "Modos"),
        GlossaryTerm("Habilidad activa", "Habilidad de personaje que se activa con un boton y tiene enfriamiento.", "Personajes"),
        GlossaryTerm("Habilidad pasiva", "Habilidad de personaje que funciona siempre, sin activarla.", "Personajes"),
        GlossaryTerm("Combo", "Combinacion de una habilidad activa y tres pasivas que se potencian entre si.", "Personajes")
    )
}

@Composable
fun GlossaryScreen(
    points: Int,
    onBack: () -> Unit
) {
    var query by remember { mutableStateOf("") }
    val filtered = remember(query) {
        GlossaryRepository.terms.filter {
            query.isBlank() || it.term.contains(query, ignoreCase = true) || it.definition.contains(query, ignoreCase = true)
        }
    }

    CoachScaffold(
        title = "Glosario",
        subtitle = "${GlossaryRepository.terms.size} terminos de Free Fire",
        points = points,
        onBack = onBack,
        adSlot = { CoachAdSlot() }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 20.dp, top = padding.calculateTopPadding(), end = 20.dp, bottom = 18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    label = { Text("Buscar termino") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            filtered.groupBy { it.category }.forEach { (category, terms) ->
                item(key = "h_$category") { CoachSectionHeader(title = category) }
                items(terms, key = { it.term }) { term ->
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(term.term, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            Text(term.definition, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f), modifier = Modifier.padding(top = 4.dp))
                        }
                    }
                }
            }
            if (filtered.isEmpty()) {
                item { Text("Sin resultados para \"$query\"", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)) }
            }
        }
    }
}
