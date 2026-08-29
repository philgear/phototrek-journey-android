package dev.philgear.phototrek

import dev.philgear.phototrek.data.model.Category
import dev.philgear.phototrek.data.model.LightPhase
import dev.philgear.phototrek.data.model.Waypoint
import dev.philgear.phototrek.domain.vrp.VrpOptimizer
import org.junit.Assert.*
import org.junit.Test

class VrpOptimizerTest {

    @Test
    fun testHaversineDistanceCalculatesKnownDistance() {
        // Portland to Seattle (~145 miles)
        val dist = VrpOptimizer.calculateHaversineDistanceMiles(45.5152, -122.6784, 47.6062, -122.3321)
        assertTrue("Distance should be approximately 145 miles", dist in 140.0..150.0)
    }

    @Test
    fun testSolveExpeditionItineraryOrdersWaypoints() {
        val origin = Waypoint(
            id = "origin",
            name = "Portland Base",
            state = "Oregon",
            region = "Northwest",
            category = Category.ALL,
            lat = 45.5152,
            lng = -122.6784,
            elevationFt = 50,
            bestLightPhase = LightPhase.GOLDEN_HOUR,
            recommendedLens = "24-70mm",
            fieldDossier = "Base",
            localGuideProTip = "Start early",
            googleMapsUrl = "",
            placeId = ""
        )
        val wp1 = origin.copy(id = "wp1", name = "Coast", lat = 45.9936, lng = -123.9226)
        val wp2 = origin.copy(id = "wp2", name = "Mountain", lat = 45.3311, lng = -121.7111)

        val plan = VrpOptimizer.solveExpeditionItinerary(origin, listOf(origin, wp1, wp2))

        assertEquals("All waypoints should be visited", 3, plan.orderedWaypoints.size)
        assertEquals("Origin should be first", "origin", plan.orderedWaypoints.first().id)
        assertTrue("Total distance should be positive", plan.totalDistanceMiles > 0)
        assertEquals("Should contain 2 route legs", 2, plan.legs.size)
    }
}
