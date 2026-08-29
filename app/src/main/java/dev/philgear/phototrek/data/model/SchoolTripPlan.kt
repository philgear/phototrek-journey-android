package dev.philgear.phototrek.data.model

/**
 * COPPA & FERPA Compliant School Field Trip Data Models.
 * STRICT PRIVACY REQUIREMENT: ZERO Personally Identifiable Information (PII) is stored or transmitted.
 * Only anonymous numeric tallies and curriculum metadata are used.
 */

data class AnonymousHeadcount(
    val expectedCount: Int,
    val boardedCount: Int = 0,
    val lastVerifiedTimestamp: Long? = null
) {
    val isAllAccountedFor: Boolean get() = boardedCount == expectedCount
    val missingCount: Int get() = (expectedCount - boardedCount).coerceAtLeast(0)
}

data class SchoolBusBudget(
    val fuelPricePerGallon: Double = 4.25,
    val busMpg: Double = 7.5,
    val driverHourlyRate: Double = 28.50,
    val admissionFeePerStudent: Double = 8.00,
    val totalMiles: Double = 0.0,
    val totalHours: Double = 0.0,
    val studentCount: Int = 30
) {
    val estimatedFuelCost: Double get() = (totalMiles / busMpg) * fuelPricePerGallon
    val estimatedDriverCost: Double get() = totalHours * driverHourlyRate
    val totalAdmissionCost: Double get() = studentCount * admissionFeePerStudent
    val grandTotalCost: Double get() = estimatedFuelCost + estimatedDriverCost + totalAdmissionCost
    val costPerStudent: Double get() = if (studentCount > 0) grandTotalCost / studentCount else 0.0
}

data class TeachableMoment(
    val topic: String,
    val subjectArea: String, // STEM, Geology, History, Civics
    val intercomDiscussionPrompt: String,
    val curriculumStandardCode: String? = null
)

data class SchoolFieldTripWaypoint(
    val id: String,
    val name: String,
    val lat: Double,
    val lng: Double,
    val bookedTimeWindowStartMin: Int, // e.g. 570 (09:30 AM)
    val bookedTimeWindowEndMin: Int,   // e.g. 660 (11:00 AM)
    val parkingBusZoneInfo: String,
    val teachableMoment: TeachableMoment? = null
)
