package com.emulador.gameunlocker.data.content

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CompetitiveMapRepositoryTest {
    private val repository = CompetitiveMapRepository()

    @Test
    fun allMapsIncludeCompetitiveCoverage() {
        val maps = repository.allMaps()

        assertTrue(maps.any { it.id == "bermuda" })
        assertTrue(maps.any { it.id == "purgatory" })
        assertTrue(maps.any { it.id == "kalahari" })
        assertTrue(maps.any { it.id == "alpine" })
        assertTrue(maps.any { it.id == "nexterra" })
    }

    @Test
    fun mapDetailContainsHotDropsLootAndRotations() {
        val detail = repository.mapDetail("bermuda")

        assertEquals("Bermuda", detail.name)
        assertFalse(detail.hotDrops.isEmpty())
        assertFalse(detail.lootPlan.isEmpty())
        assertFalse(detail.rotationPlan.isEmpty())
        assertTrue(detail.pointsOfInterest.size >= 5)
    }

    @Test
    fun unknownMapFallsBackToBermuda() {
        val detail = repository.mapDetail("unknown")

        assertEquals("bermuda", detail.id)
    }
}
