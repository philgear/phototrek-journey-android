package dev.philgear.phototrek.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import dev.philgear.phototrek.data.model.Category
import dev.philgear.phototrek.data.model.LightPhase
import dev.philgear.phototrek.data.model.Waypoint

@Entity(tableName = "waypoints")
data class WaypointEntity(
    @PrimaryKey val id: String,
    val name: String,
    val state: String,
    val region: String,
    val category: String,
    val lat: Double,
    val lng: Double,
    val elevationFt: Int,
    val bestLightPhase: String,
    val recommendedLens: String,
    val fieldDossier: String,
    val localGuideProTip: String,
    val googleMapsUrl: String,
    val placeId: String,
    val isCaptured: Boolean = false,
    val capturedDate: Long? = null,
    val photoUri: String? = null
) {
    fun toDomain(): Waypoint {
        return Waypoint(
            id = id,
            name = name,
            state = state,
            region = region,
            category = try { Category.valueOf(category) } catch (e: Exception) { Category.ALL },
            lat = lat,
            lng = lng,
            elevationFt = elevationFt,
            bestLightPhase = try { LightPhase.valueOf(bestLightPhase) } catch (e: Exception) { LightPhase.GOLDEN_HOUR },
            recommendedLens = recommendedLens,
            fieldDossier = fieldDossier,
            localGuideProTip = localGuideProTip,
            googleMapsUrl = googleMapsUrl,
            placeId = placeId,
            isCaptured = isCaptured,
            capturedDate = capturedDate,
            photoUri = photoUri
        )
    }

    companion object {
        fun fromDomain(waypoint: Waypoint): WaypointEntity {
            return WaypointEntity(
                id = waypoint.id,
                name = waypoint.name,
                state = waypoint.state,
                region = waypoint.region,
                category = waypoint.category.name,
                lat = waypoint.lat,
                lng = waypoint.lng,
                elevationFt = waypoint.elevationFt,
                bestLightPhase = waypoint.bestLightPhase.name,
                recommendedLens = waypoint.recommendedLens,
                fieldDossier = waypoint.fieldDossier,
                localGuideProTip = waypoint.localGuideProTip,
                googleMapsUrl = waypoint.googleMapsUrl,
                placeId = waypoint.placeId,
                isCaptured = waypoint.isCaptured,
                capturedDate = waypoint.capturedDate,
                photoUri = waypoint.photoUri
            )
        }
    }
}
