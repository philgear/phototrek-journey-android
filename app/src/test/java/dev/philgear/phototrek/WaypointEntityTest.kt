package dev.philgear.phototrek

import dev.philgear.phototrek.data.local.WaypointEntity
import dev.philgear.phototrek.data.model.Category
import dev.philgear.phototrek.data.model.LightPhase
import dev.philgear.phototrek.data.model.Waypoint
import org.junit.Assert.*
import org.junit.Test

class WaypointEntityTest {

    @Test
    fun testDomainToEntityRoundtrip() {
        val domain = Waypoint(
            id = "crater-lake",
            name = "Crater Lake Rim",
            state = "Oregon",
            region = "Southern Cascades",
            category = Category.VOLCANOES_PEAKS,
            lat = 42.9464,
            lng = -122.1706,
            elevationFt = 8013,
            bestLightPhase = LightPhase.SUNRISE,
            recommendedLens = "14-24mm f/2.8",
            fieldDossier = "Cobalt caldera",
            localGuideProTip = "Watchman tower",
            googleMapsUrl = "https://maps.google.com",
            placeId = "ChIJX5U73FqxlVQRbYwX8uQnF78",
            isCaptured = true
        )

        val entity = WaypointEntity.fromDomain(domain)
        val convertedBack = entity.toDomain()

        assertEquals(domain.id, convertedBack.id)
        assertEquals(domain.name, convertedBack.name)
        assertEquals(domain.category, convertedBack.category)
        assertEquals(domain.bestLightPhase, convertedBack.bestLightPhase)
        assertTrue(convertedBack.isCaptured)
    }
}
