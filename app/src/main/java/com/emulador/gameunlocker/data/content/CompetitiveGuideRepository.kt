package com.emulador.gameunlocker.data.content

class CompetitiveGuideRepository {
    private val guides = listOf(
        GuideSummary(
            id = "sensitivity-foundation",
            title = "Calibra tu sensibilidad",
            description = "Ajusta general, punto rojo y miras antes de copiar una configuracion ajena.",
            levels = allLevels,
            goals = setOf(ImprovementGoal.AIM, ImprovementGoal.HUD)
        ),
        GuideSummary(
            id = "beginner-ranked-mistakes",
            title = "Errores que te bajan en ranked",
            description = "Aprende cuando pelear, rotar y guardar recursos en tus primeras partidas serias.",
            levels = setOf(PlayerLevel.BEGINNER, PlayerLevel.INTERMEDIATE),
            goals = setOf(ImprovementGoal.RANKED)
        ),
        GuideSummary(
            id = "loadout-range-pairs",
            title = "Armas por rango y rol",
            description = "Combina un arma de presion cercana con cobertura estable para tu distancia fuerte.",
            levels = setOf(PlayerLevel.INTERMEDIATE, PlayerLevel.COMPETITIVE),
            goals = setOf(ImprovementGoal.LOADOUTS),
            patchSensitive = true,
            reviewedAt = "2026-05-22"
        ),
        GuideSummary(
            id = "rotation-basics",
            title = "Drops y rotaciones limpias",
            description = "Elige una caida, una ruta de loot y una salida antes de que cierre la zona.",
            levels = allLevels,
            goals = setOf(ImprovementGoal.MAPS)
        ),
        GuideSummary(
            id = "role-synergy",
            title = "Personajes para tu rol",
            description = "Piensa en informacion, entrada y soporte antes de elegir habilidades aisladas.",
            levels = setOf(PlayerLevel.INTERMEDIATE, PlayerLevel.COMPETITIVE),
            goals = setOf(ImprovementGoal.ROLES),
            patchSensitive = true,
            reviewedAt = "2026-05-22"
        ),
        GuideSummary(
            id = "warmup-routine",
            title = "Rutina corta antes de ranked",
            description = "Activa drag, tracking y control de pared gloo en pocos minutos.",
            levels = allLevels,
            goals = setOf(ImprovementGoal.TRAINING, ImprovementGoal.AIM)
        )
    )

    private val routines = listOf(
        TrainingRoutineSummary(
            id = "warmup-5",
            title = "Warm-up de 5 minutos",
            minutes = 5,
            levels = allLevels,
            steps = listOf(
                "Un minuto de arrastres controlados a corta distancia.",
                "Dos minutos siguiendo objetivos sin perder la mira.",
                "Un minuto de pared gloo y reposicionamiento.",
                "Una ronda corta para validar la sensibilidad."
            )
        ),
        TrainingRoutineSummary(
            id = "aim-10",
            title = "Aim y decision de 10 minutos",
            minutes = 10,
            levels = setOf(PlayerLevel.INTERMEDIATE, PlayerLevel.COMPETITIVE),
            steps = listOf(
                "Tres minutos de close range con movimiento lateral.",
                "Tres minutos de cambios de objetivo.",
                "Dos minutos revisando fallos de mira.",
                "Dos minutos probando una sola correccion."
            )
        )
    )

    private val details = listOf(
        GuideDetail(
            id = "sensitivity-foundation",
            title = "Calibra tu sensibilidad",
            summary = "Una buena sensibilidad no se copia: se prueba con tu pantalla, dedos y FPS. Cambia poco, juega y mide.",
            quickWins = listOf(
                "Si pasas la mira por encima del enemigo, baja punto rojo 4 a 6 puntos.",
                "Si no llegas a levantar mira en close range, sube general 5 puntos.",
                "Mantén 2x y 4x mas bajas que general para controlar spray a media distancia."
            ),
            drills = listOf(
                "Juega 3 duelos cortos enfocandote solo en primer disparo y drag limpio.",
                "Haz una partida casual sin cambiar valores; anota si fallas por exceso o por falta de velocidad."
            ),
            commonMistakes = listOf(
                "Cambiar seis valores despues de una sola partida mala.",
                "Usar configuracion de otro telefono sin considerar FPS, tamaño de pantalla y dedos."
            ),
            checkpoints = listOf(
                "Despues de una partida, debes poder explicar si el problema fue control, velocidad o decision.",
                "No ajustes mas de un valor por tanda de pruebas."
            ),
            premiumHook = "Desbloquea variantes por rol, HUD y plan de calibracion de tres partidas."
        ),
        GuideDetail(
            id = "beginner-ranked-mistakes",
            title = "Errores que te bajan en ranked",
            summary = "Subir no depende solo de ganar peleas. Lo que mas cuesta puntos es pelear sin informacion, rotar tarde y gastar recursos antes del cierre.",
            quickWins = listOf(
                "Antes de pelear, confirma cobertura, salida y posicion del tercer equipo.",
                "Si ya tienes loot suficiente, rota antes de que la zona te empuje.",
                "Guarda pared gloo para cruzar o resetear, no para decorar una pelea ganada."
            ),
            drills = listOf(
                "En tres partidas, marca mentalmente tu salida antes del minuto dos.",
                "Revisa cada muerte y clasificala: mala pelea, mala rotacion o falta de recurso."
            ),
            commonMistakes = listOf(
                "Correr hacia disparos solo porque escuchaste pelea cerca.",
                "Lootear demasiado despues de ganar una escuadra."
            ),
            checkpoints = listOf(
                "Termina una partida con al menos una rotacion hecha antes del cierre.",
                "Evita pelear si no sabes donde esta tu cobertura inmediata."
            )
        ),
        GuideDetail(
            id = "loadout-range-pairs",
            title = "Armas por rango y rol",
            summary = "El loadout fuerte cubre dos distancias. Si tus armas hacen lo mismo, cada pelea fuera de tu rango se vuelve loteria.",
            quickWins = listOf(
                "Combina presion cercana con arma estable de media distancia.",
                "Si juegas entrada, prioriza arma que permita burst rapido y movilidad.",
                "Si juegas soporte, lleva una opcion consistente para castigar rotaciones."
            ),
            drills = listOf(
                "Juega una partida usando solo tu distancia fuerte y evita duelos donde tu arma pierde.",
                "Prueba dos combinaciones y registra con cual sobrevives mas rotaciones."
            ),
            commonMistakes = listOf(
                "Llevar dos armas de close range y quedar vendido en campo abierto.",
                "Elegir por daño teorico e ignorar retroceso, cargador y control real."
            ),
            checkpoints = listOf(
                "Antes de ranked, tu loadout debe responder close, media distancia y salida.",
                "Si cambias arma, cambia tambien tu posicionamiento."
            ),
            premiumHook = "La version avanzada puede separar loadouts por rango, rol y mapa."
        ),
        GuideDetail(
            id = "rotation-basics",
            title = "Drops y rotaciones limpias",
            summary = "Una rotacion limpia empieza antes de caer: eliges loot, informacion y salida. El objetivo es entrar a zona con recursos, no llegar ultimo.",
            quickWins = listOf(
                "Cae con una ruta de salida, no solo sobre el mejor loot.",
                "Evita cruzar campo abierto cuando ya escuchaste equipos rotando.",
                "Usa vehiculo solo si la distancia lo justifica o ya fuiste visto."
            ),
            drills = listOf(
                "Elige un mapa y repite el mismo drop cinco veces para aprender tiempos.",
                "En cada partida, decide tu primera rotacion antes de abrir el segundo loot."
            ),
            commonMistakes = listOf(
                "Quedarse en el drop hasta que la zona obligue a correr.",
                "Entrar por el centro sin informacion ni paredes suficientes."
            ),
            checkpoints = listOf(
                "Llegas a zona con curas, paredes y una cobertura pensada.",
                "Puedes nombrar tu ruta de salida antes de pelear."
            )
        ),
        GuideDetail(
            id = "role-synergy",
            title = "Personajes para tu rol",
            summary = "La mejor habilidad es la que resuelve tu trabajo en el equipo: entrada, soporte, informacion o supervivencia.",
            quickWins = listOf(
                "Define tu rol antes de mirar personajes.",
                "No mezcles habilidades que pelean por el mismo momento de uso.",
                "Prioriza sinergias que te ayuden a entrar, resetear o detectar."
            ),
            drills = listOf(
                "Juega dos partidas cumpliendo un solo rol y mide si tu habilidad aparecio en momentos clave.",
                "Cambia una habilidad secundaria y compara si mejora tu decision principal."
            ),
            commonMistakes = listOf(
                "Copiar combinaciones pro sin jugar el mismo rol.",
                "Elegir personajes por popularidad aunque tu squad necesite soporte."
            ),
            checkpoints = listOf(
                "Tu set debe explicar que haces antes, durante y despues de la pelea.",
                "Si juegas solo, prioriza supervivencia y reset; si juegas squad, prioriza rol."
            ),
            premiumHook = "Desbloquea combinaciones por rol para solo, duo y squad."
        ),
        GuideDetail(
            id = "warmup-routine",
            title = "Rutina corta antes de ranked",
            summary = "Calentar no es jugar mucho: es activar el gesto exacto que vas a necesitar en ranked.",
            quickWins = listOf(
                "Empieza con movimiento suave antes de buscar headshots.",
                "Practica close range y tracking por separado.",
                "Cierra con una partida casual sin tocar configuracion."
            ),
            drills = listOf(
                "1 minuto de drag controlado, 2 de tracking, 1 de pared gloo y 1 de validacion.",
                "Si fallas tres veces por el mismo motivo, ajusta solo una variable."
            ),
            commonMistakes = listOf(
                "Entrar a ranked frio y cambiar sensibilidad por frustracion.",
                "Calentar solo disparando quieto."
            ),
            checkpoints = listOf(
                "Tu primera ranked debe sentirse estable antes del primer combate.",
                "Despues de una partida, anota un unico ajuste para probar."
            )
        )
    )

    fun allGuides(): List<GuideSummary> = guides

    fun guidesFor(level: PlayerLevel): List<GuideSummary> =
        guides.filter { level in it.levels }

    fun homeGuides(): List<GuideSummary> = guides.filter {
        ImprovementGoal.AIM in it.goals ||
            ImprovementGoal.LOADOUTS in it.goals ||
            ImprovementGoal.MAPS in it.goals ||
            ImprovementGoal.TRAINING in it.goals
    }

    fun trainingRoutines(): List<TrainingRoutineSummary> = routines

    fun guideDetail(id: String): GuideDetail =
        details.first { it.id == id }

    private companion object {
        val allLevels = PlayerLevel.entries.toSet()
    }
}
