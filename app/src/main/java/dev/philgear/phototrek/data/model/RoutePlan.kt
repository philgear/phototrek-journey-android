package dev.philgear.phototrek.data.model

data class RouteLeg(
    val fromWaypointId: String,
    val toWaypointId: String,
    val transitMinutes: Int,
    val arrivalTimeMinutes: Int,
    val departureTimeMinutes: Int,
    val lightPhaseMatch: Boolean
)

data class RoutePlan(
    val totalDistanceMiles: Double,
    val totalDurationMinutes: Int,
    val legs: List<RouteLeg>,
    val orderedWaypoints: List<Waypoint>,
    val feasibilityScore: Float
)
