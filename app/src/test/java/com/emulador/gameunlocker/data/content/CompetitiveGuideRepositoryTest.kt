package com.emulador.gameunlocker.data.content

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CompetitiveGuideRepositoryTest {
    private val repository = CompetitiveGuideRepository()

    @Test
    fun guidesForFiltersByPlayerLevel() {
        val guides = repository.guidesFor(PlayerLevel.BEGINNER)

        assertFalse(guides.isEmpty())
        assertTrue(guides.all { PlayerLevel.BEGINNER in it.levels })
    }

    @Test
    fun patchSensitiveGuidesExposeReviewedDate() {
        val patchSensitiveGuides = repository.allGuides().filter { it.patchSensitive }

        assertFalse(patchSensitiveGuides.isEmpty())
        assertTrue(patchSensitiveGuides.all { !it.reviewedAt.isNullOrBlank() })
    }

    @Test
    fun homeGuidesExposeFourImprovementGoals() {
        val homeGoals = repository.homeGuides().flatMap { it.goals }.toSet()

        assertTrue(ImprovementGoal.AIM in homeGoals)
        assertTrue(ImprovementGoal.LOADOUTS in homeGoals)
        assertTrue(ImprovementGoal.MAPS in homeGoals)
        assertTrue(ImprovementGoal.TRAINING in homeGoals)
    }

    @Test
    fun trainingRoutinesIncludeShortWarmup() {
        val routine = repository.trainingRoutines().first { it.id == "warmup-5" }

        assertEquals(5, routine.minutes)
        assertTrue(PlayerLevel.BEGINNER in routine.levels)
        assertTrue(routine.steps.size >= 3)
    }

    @Test
    fun guideDetailsExposeActionableSections() {
        val detail = repository.guideDetail("sensitivity-foundation")

        assertEquals("sensitivity-foundation", detail.id)
        assertTrue(detail.quickWins.size >= 3)
        assertTrue(detail.drills.size >= 2)
        assertTrue(detail.commonMistakes.size >= 2)
        assertTrue(detail.checkpoints.any { it.contains("partida", ignoreCase = true) })
    }
}
