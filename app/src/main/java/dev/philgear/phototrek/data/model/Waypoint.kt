package dev.philgear.phototrek.data.model

data class Waypoint(
    val id: String,
    val name: String,
    val state: String,
    val region: String,
    val category: Category,
    val lat: Double,
    val lng: Double,
    val elevationFt: Int,
    val bestLightPhase: LightPhase,
    val recommendedLens: String,
    val fieldDossier: String,
    val localGuideProTip: String,
    val googleMapsUrl: String,
    val placeId: String,
    val isCaptured: Boolean = false,
    val capturedDate: Long? = null,
    val photoUri: String? = null
)
