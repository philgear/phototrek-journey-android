package dev.philgear.phototrek.data.repository

import dev.philgear.phototrek.data.local.WaypointDao
import dev.philgear.phototrek.data.local.WaypointEntity
import dev.philgear.phototrek.data.model.Category
import dev.philgear.phototrek.data.model.LightPhase
import dev.philgear.phototrek.data.model.Waypoint
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class WaypointRepository(private val dao: WaypointDao) {

    val allWaypoints: Flow<List<Waypoint>> = dao.getAllWaypoints().map { entities ->
        entities.map { it.toDomain() }
    }

    val capturedCount: Flow<Int> = dao.getCapturedCount()
    val totalCount: Flow<Int> = dao.getTotalCount()

    suspend fun getWaypointById(id: String): Waypoint? {
        return dao.getWaypointById(id)?.toDomain()
    }

    suspend fun toggleCaptured(id: String, currentStatus: Boolean) {
        val newStatus = !currentStatus
        val timestamp = if (newStatus) System.currentTimeMillis() else null
        dao.updateCaptureStatus(id, newStatus, timestamp)
    }

    suspend fun seedInitialWaypointsIfEmpty() {
        val initialEntities = INITIAL_WAYPOINTS.map { WaypointEntity.fromDomain(it) }
        dao.insertAll(initialEntities)
    }

    companion object {
        val INITIAL_WAYPOINTS = listOf(
            Waypoint(
                id = "shipwreck-peter-iredale",
                name = "Shipwreck of the Peter Iredale",
                state = "Oregon",
                region = "Pacific Coast (Clatsop County)",
                category = Category.COASTAL_LIGHTHOUSES,
                lat = 46.1784,
                lng = -123.9806,
                elevationFt = 12,
                bestLightPhase = LightPhase.SUNSET,
                recommendedLens = "16-35mm f/2.8 Ultra-Wide",
                fieldDossier = "Rusting 1906 four-masted steel barque skeleton embedded into the wave-swept sands of Fort Stevens State Park. Exceptional low-tide reflection photography.",
                localGuideProTip = "Check NOAA tide tables for Fort Stevens. Low tide aligned with sunset gives 45 minutes of glassy reflection pools across the wet sand.",
                googleMapsUrl = "https://maps.google.com/?cid=113942925087551181722",
                placeId = "ChIJ9W-o6hLnlVQRr7K9_sPsqjE",
                isCaptured = true
            ),
            Waypoint(
                id = "cape-kiwanda-dory",
                name = "Cape Kiwanda Dory Launch & Haystack Rock",
                state = "Oregon",
                region = "Pacific Coast (Tillamook County)",
                category = Category.COASTAL_LIGHTHOUSES,
                lat = 45.2164,
                lng = -123.9723,
                elevationFt = 45,
                bestLightPhase = LightPhase.GOLDEN_HOUR,
                recommendedLens = "70-200mm f/2.8 Telephoto",
                fieldDossier = "Golden sandstone sea stack amphitheater with the Pacific City dory boat fleet launching directly into roaring ocean surf.",
                localGuideProTip = "Climb the northern dune ridge for dramatic compression of the Pacific City Haystack Rock against breaking dory boat sprays.",
                googleMapsUrl = "https://maps.google.com/?cid=113942925087551181722",
                placeId = "ChIJ1b_v7A1glVQR_Q0b7t05Z_Y",
                isCaptured = true
            ),
            Waypoint(
                id = "timberline-mt-hood",
                name = "Timberline Lodge & Mount Hood Alpine Face",
                state = "Oregon",
                region = "Cascade Volcanic Arc (Clackamas County)",
                category = Category.VOLCANOES_PEAKS,
                lat = 45.3311,
                lng = -121.7111,
                elevationFt = 5960,
                bestLightPhase = LightPhase.BLUE_HOUR,
                recommendedLens = "24-70mm f/2.8 Standard Zoom",
                fieldDossier = "1937 WPA National Historic Landmark perched on the southern snowfields of Mount Hood. Extreme alpine weather and dramatic alpenglow.",
                localGuideProTip = "Blue hour illuminates the rustic lodge lighting while the 11,249-foot summit catches subtle pink atmospheric backlight.",
                googleMapsUrl = "https://maps.google.com/?cid=113942925087551181722",
                placeId = "ChIJQZf4U9VllVQRqG_vQ72vj5g",
                isCaptured = true
            ),
            Waypoint(
                id = "crater-lake-watchman",
                name = "Crater Lake Rim & Watchman Peak",
                state = "Oregon",
                region = "Southern Cascades (Klamath County)",
                category = Category.VOLCANOES_PEAKS,
                lat = 42.9464,
                lng = -122.1706,
                elevationFt = 8013,
                bestLightPhase = LightPhase.SUNRISE,
                recommendedLens = "14-24mm f/2.8 Ultra-Wide",
                fieldDossier = "The purest, deepest cobalt-blue caldera lake in North America, framed by 2,000-foot volcanic crater walls and Wizard Island.",
                localGuideProTip = "Hike to the Watchman Fire Lookout 45 minutes prior to astronomical dawn to catch the caldera morning inversion clouds.",
                googleMapsUrl = "https://maps.google.com/?cid=113942925087551181722",
                placeId = "ChIJX5U73FqxlVQRbYwX8uQnF78",
                isCaptured = true
            ),
            Waypoint(
                id = "grand-teton-mormon-row",
                name = "Mormon Row Barns & Teton Range",
                state = "Wyoming",
                region = "Northern Rocky Mountains (Teton County)",
                category = Category.HISTORIC_BYWAYS,
                lat = 43.6601,
                lng = -110.6624,
                elevationFt = 6450,
                bestLightPhase = LightPhase.SUNRISE,
                recommendedLens = "24-105mm f/4 Versatile Zoom",
                fieldDossier = "Iconic 1908 John Moulton homestead barn with the jagged 13,775-foot Grand Teton peak towering directly behind.",
                localGuideProTip = "Arrive 30 minutes before official sunrise. The first light strikes the highest peaks with fiery amber while the barn remains in cold blue shadow.",
                googleMapsUrl = "https://maps.google.com/?cid=113942925087551181722",
                placeId = "ChIJu6K15Wb_U1MRqXQ6hZzB7_0",
                isCaptured = false
            ),
            Waypoint(
                id = "sedona-cathedral-rock",
                name = "Cathedral Rock Reflection Vortex",
                state = "Arizona",
                region = "Red Rock Country (Coconino County)",
                category = Category.CANYONS_DESERTS,
                lat = 34.8251,
                lng = -111.7885,
                elevationFt = 4100,
                bestLightPhase = LightPhase.SUNSET,
                recommendedLens = "16-35mm f/2.8 Ultra-Wide",
                fieldDossier = "Massive Schnebly Hill Formation sandstone butte reflecting in the calm shallow pools of Oak Creek at Red Rock Crossing.",
                localGuideProTip = "Position tripod low to the water line at crescent pools 20 minutes before sunset when sandstone turns deep incandescent crimson.",
                googleMapsUrl = "https://maps.google.com/?cid=113942925087551181722",
                placeId = "ChIJq_j1j59LL4cR0E6sY5M7g9c",
                isCaptured = false
            ),
            Waypoint(
                id = "joshua-tree-arch-rock",
                name = "Arch Rock & Milky Way Celestial Arc",
                state = "California",
                region = "Mojave & Colorado Deserts (San Bernardino County)",
                category = Category.CANYONS_DESERTS,
                lat = 33.9852,
                lng = -116.0194,
                elevationFt = 3400,
                bestLightPhase = LightPhase.MILKY_WAY_ASTRO,
                recommendedLens = "14mm f/1.8 Prime Astro",
                fieldDossier = "Natural granite monzogranite arch surrounded by twisted Joshua trees under pristine Bortle Class 3 night skies.",
                localGuideProTip = "Plan around the new moon during summer months (June-August) when the Galactic Core aligns directly over the granite arch aperture.",
                googleMapsUrl = "https://maps.google.com/?cid=113942925087551181722",
                placeId = "ChIJi_Z2_V7S2oAR1p2Q0m-0d5g",
                isCaptured = false
            ),
            Waypoint(
                id = "painted-hills-john-day",
                name = "Painted Hills & Ancient Clay Stratigraphy",
                state = "Oregon",
                region = "John Day Fossil Beds (Wheeler County)",
                category = Category.CANYONS_DESERTS,
                lat = 44.6622,
                lng = -120.2744,
                elevationFt = 2120,
                bestLightPhase = LightPhase.GOLDEN_HOUR,
                recommendedLens = "70-300mm Telephoto Compression",
                fieldDossier = "Stratified volcanic ash and clay mounds layered in ochre, gold, and terracotta depicting 35 million years of climatic shifts.",
                localGuideProTip = "Late afternoon raking light exaggerates every delicate contour ridge and saturated band in the clay hills.",
                googleMapsUrl = "https://maps.google.com/?cid=113942925087551181722",
                placeId = "ChIJ77v3pU61llQR7qR0-fQ_m9A",
                isCaptured = true
            )
        )
    }
}
