package com.emulador.gameunlocker.ui.sensitivity

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SensiRecommendationEngineTest {
    private val engine = SensiRecommendationEngine()

    @Test
    fun closeRangeThreeFingerProfileReturnsUsefulFreeResult() {
        val result = engine.recommend(
            SensiProfile(
                devicePerformance = DevicePerformance.STABLE,
                screenSize = ScreenSize.MEDIUM,
                controlStyle = ControlStyle.THREE_FINGERS,
                hudPreference = HudPreference.DRAG_HEADSHOT,
                playStyle = PlayStyle.RUSHER,
                combatRange = CombatRange.CLOSE,
                aimingProblem = AimingProblem.AIM_STAYS_LOW,
                playerLevel = PlayerLevelChoice.INTERMEDIATE
            )
        )

        assertEquals("close-range-drag", result.presetId)
        assertTrue(result.baseValues.general > result.baseValues.sniperScope)
        assertTrue(result.quickTestInstruction.isNotBlank())
        assertTrue(result.advancedVariants.isNotEmpty())
    }

    @Test
    fun missingOptionalLevelStillReturnsResult() {
        val result = engine.recommend(
            SensiProfile(
                devicePerformance = DevicePerformance.LIMITED,
                screenSize = ScreenSize.SMALL,
                controlStyle = ControlStyle.TWO_FINGERS,
                hudPreference = HudPreference.BALANCED,
                playStyle = PlayStyle.SUPPORT,
                combatRange = CombatRange.BALANCED,
                aimingProblem = AimingProblem.TRACKING_BREAKS,
                playerLevel = null
            )
        )

        assertNotNull(result)
        assertTrue(result.explanation.contains("tracking", ignoreCase = true))
    }

    @Test
    fun overshootingProblemLowersGeneralFromBasePreset() {
        val stable = SensiProfile(
            devicePerformance = DevicePerformance.STABLE,
            screenSize = ScreenSize.MEDIUM,
            controlStyle = ControlStyle.FOUR_PLUS_FINGERS,
            hudPreference = HudPreference.PRECISE_SCOPE,
            playStyle = PlayStyle.ANCHOR,
            combatRange = CombatRange.LONG,
            aimingProblem = AimingProblem.NONE,
            playerLevel = PlayerLevelChoice.COMPETITIVE
        )

        val overshooting = engine.recommend(stable.copy(aimingProblem = AimingProblem.OVERSHOOTS_HEAD))
        val base = engine.recommend(stable)

        assertTrue(overshooting.baseValues.general < base.baseValues.general)
    }

    @Test
    fun recommendationIncludesCalibrationPlanForAfterMatchAdjustment() {
        val result = engine.recommend(
            SensiProfile(
                devicePerformance = DevicePerformance.HIGH,
                screenSize = ScreenSize.LARGE,
                controlStyle = ControlStyle.FOUR_PLUS_FINGERS,
                hudPreference = HudPreference.DRAG_HEADSHOT,
                playStyle = PlayStyle.RUSHER,
                combatRange = CombatRange.CLOSE,
                aimingProblem = AimingProblem.DRAG_SHAKES,
                playerLevel = PlayerLevelChoice.COMPETITIVE
            )
        )

        assertTrue(result.calibrationPlan.size >= 3)
        assertTrue(result.calibrationPlan.any { it.whenThisHappens.contains("pasa", ignoreCase = true) })
        assertTrue(result.calibrationPlan.any { it.adjustment.contains("baja", ignoreCase = true) })
    }
}
