package dev.philgear.phototrek.data.model

data class SunPosition(
    val azimuthDegrees: Double,
    val altitudeDegrees: Double,
    val sunriseTimestamp: Long = 0,
    val sunsetTimestamp: Long = 0,
    val goldenHourMorningStart: Long = 0,
    val goldenHourMorningEnd: Long = 0,
    val goldenHourEveningStart: Long = 0,
    val goldenHourEveningEnd: Long = 0,
    val blueHourEveningStart: Long = 0,
    val blueHourEveningEnd: Long = 0
)
