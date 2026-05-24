package com.emulador.gameunlocker.ui.sensitivity

class SensiRecommendationEngine {
    fun recommend(profile: SensiProfile): SensiRecommendation {
        val base = baseValues(profile)
        val adjusted = applyProblemAdjustment(base, profile.aimingProblem)
        val preset = presetId(profile)

        return SensiRecommendation(
            presetId = preset,
            title = presetTitle(profile),
            explanation = explanation(profile.aimingProblem),
            quickTestInstruction = quickTestInstruction(profile),
            baseValues = adjusted,
            calibrationPlan = calibrationPlan(profile.aimingProblem, profile.combatRange),
            advancedVariants = variantsFor(adjusted)
        )
    }

    private fun baseValues(profile: SensiProfile): SensitivityValues {
        val general = when (profile.combatRange) {
            CombatRange.CLOSE -> 192
            CombatRange.BALANCED -> 180
            CombatRange.LONG -> 164
        } + controlOffset(profile.controlStyle) + deviceOffset(profile.devicePerformance)

        val screenOffset = when (profile.screenSize) {
            ScreenSize.SMALL -> 4
            ScreenSize.MEDIUM -> 0
            ScreenSize.LARGE -> -4
        }

        val dragOffset = if (profile.hudPreference == HudPreference.DRAG_HEADSHOT) 5 else 0
        val scopeOffset = if (profile.hudPreference == HudPreference.PRECISE_SCOPE) -8 else 0

        return SensitivityValues(
            general = clamp(general + screenOffset + dragOffset),
            redDot = clamp(general - 8 + dragOffset),
            twoXScope = clamp(general - 18 + scopeOffset),
            fourXScope = clamp(general - 30 + scopeOffset),
            sniperScope = clamp(general - 58 + scopeOffset),
            freeLook = clamp(general - 10)
        )
    }

    private fun applyProblemAdjustment(values: SensitivityValues, problem: AimingProblem): SensitivityValues =
        when (problem) {
            AimingProblem.AIM_STAYS_LOW -> values.bump(general = 7, redDot = 5)
            AimingProblem.OVERSHOOTS_HEAD -> values.bump(general = -9, redDot = -7)
            AimingProblem.DRAG_SHAKES -> values.bump(general = -4, redDot = -4, twoX = -3)
            AimingProblem.TRACKING_BREAKS -> values.bump(general = -2, redDot = 4, twoX = 4)
            AimingProblem.NONE -> values
        }

    private fun presetId(profile: SensiProfile): String =
        when {
            profile.combatRange == CombatRange.CLOSE && profile.hudPreference == HudPreference.DRAG_HEADSHOT ->
                "close-range-drag"
            profile.combatRange == CombatRange.LONG -> "long-range-control"
            else -> "balanced-ranked"
        }

    private fun presetTitle(profile: SensiProfile): String =
        when (presetId(profile)) {
            "close-range-drag" -> "Close range drag"
            "long-range-control" -> "Control de larga distancia"
            else -> "Ranked balanceado"
        }

    private fun explanation(problem: AimingProblem): String =
        when (problem) {
            AimingProblem.AIM_STAYS_LOW ->
                "Subimos la respuesta inicial para que el drag llegue mejor a cabeza."
            AimingProblem.OVERSHOOTS_HEAD ->
                "Bajamos la respuesta para que el drag no se pase de la cabeza."
            AimingProblem.DRAG_SHAKES ->
                "Suavizamos el drag para ganar estabilidad antes de subir velocidad."
            AimingProblem.TRACKING_BREAKS ->
                "Equilibramos tracking y punto rojo para seguir objetivos sin perder control."
            AimingProblem.NONE ->
                "Este punto de partida equilibra control, respuesta y ajuste fino."
        }

    private fun quickTestInstruction(profile: SensiProfile): String =
        when (profile.combatRange) {
            CombatRange.CLOSE -> "Prueba tres duelos cortos y ajusta general de 3 en 3 si te pasas."
            CombatRange.BALANCED -> "Juega una partida completa y valida close range y punto rojo antes de cambiar."
            CombatRange.LONG -> "Prueba dos intercambios con mira y cambia 2x/4x antes de tocar general."
        }

    private fun variantsFor(values: SensitivityValues): List<SensiVariant> = listOf(
        SensiVariant(
            title = "Mas agresivo",
            focus = "Drag y close range",
            values = values.bump(general = 5, redDot = 4)
        ),
        SensiVariant(
            title = "Mas estable",
            focus = "Tracking y control",
            values = values.bump(general = -5, redDot = -3, twoX = -2, fourX = -2)
        )
    )

    private fun calibrationPlan(problem: AimingProblem, range: CombatRange): List<SensiCalibrationStep> {
        val rangeStep = when (range) {
            CombatRange.CLOSE -> SensiCalibrationStep(
                whenThisHappens = "En close range no llegas a cabeza con el primer drag.",
                adjustment = "Sube General 3 puntos y prueba otra partida."
            )
            CombatRange.BALANCED -> SensiCalibrationStep(
                whenThisHappens = "El spray se abre en media distancia aunque el primer tiro entra.",
                adjustment = "Baja Mira 2x y Mira 4x 2 puntos."
            )
            CombatRange.LONG -> SensiCalibrationStep(
                whenThisHappens = "Con mira se mueve demasiado al corregir.",
                adjustment = "Baja Mira 4x y Sniper 3 puntos antes de tocar General."
            )
        }

        val problemStep = when (problem) {
            AimingProblem.AIM_STAYS_LOW -> SensiCalibrationStep(
                whenThisHappens = "La mira se queda en pecho despues de levantar.",
                adjustment = "Sube Punto rojo 3 puntos."
            )
            AimingProblem.OVERSHOOTS_HEAD -> SensiCalibrationStep(
                whenThisHappens = "La mira pasa por arriba de la cabeza.",
                adjustment = "Baja General 3 puntos y Punto rojo 2 puntos."
            )
            AimingProblem.DRAG_SHAKES -> SensiCalibrationStep(
                whenThisHappens = "El drag tiembla o pasa de lado en el duelo.",
                adjustment = "Baja General 2 puntos y no cambies HUD todavia."
            )
            AimingProblem.TRACKING_BREAKS -> SensiCalibrationStep(
                whenThisHappens = "Pierdes seguimiento cuando el rival corre lateral.",
                adjustment = "Sube Punto rojo 2 puntos y baja General 1 punto."
            )
            AimingProblem.NONE -> SensiCalibrationStep(
                whenThisHappens = "Ganas control pero sientes lenta la respuesta.",
                adjustment = "Sube General 2 puntos, solo una vez por tanda."
            )
        }

        return listOf(
            rangeStep,
            problemStep,
            SensiCalibrationStep(
                whenThisHappens = "Despues de una partida completa no sabes que fallo.",
                adjustment = "No cambies numeros: revisa si fue decision, cobertura o distancia."
            )
        )
    }

    private fun controlOffset(controlStyle: ControlStyle): Int =
        when (controlStyle) {
            ControlStyle.TWO_FINGERS -> -6
            ControlStyle.THREE_FINGERS -> 0
            ControlStyle.FOUR_PLUS_FINGERS -> 4
        }

    private fun deviceOffset(devicePerformance: DevicePerformance): Int =
        when (devicePerformance) {
            DevicePerformance.LIMITED -> -8
            DevicePerformance.STABLE -> 0
            DevicePerformance.HIGH -> 4
        }

    private fun SensitivityValues.bump(
        general: Int = 0,
        redDot: Int = 0,
        twoX: Int = 0,
        fourX: Int = 0
    ): SensitivityValues = copy(
        general = clamp(this.general + general),
        redDot = clamp(this.redDot + redDot),
        twoXScope = clamp(this.twoXScope + twoX),
        fourXScope = clamp(this.fourXScope + fourX)
    )

    private fun clamp(value: Int): Int = value.coerceIn(0, 200)
}
