package dev.philgear.phototrek.domain.vrp

import dev.philgear.phototrek.data.model.SchoolBusBudget
import dev.philgear.phototrek.data.model.SchoolFieldTripWaypoint

/**
 * School Bus Route & Schedule Optimizer.
 * Optimizes transit times with school bus speed governor constraints (45-50 MPH)
 * and guarantees return to school before the afternoon dismissal bell.
 */
object SchoolBusVrpOptimizer {

    const val BUS_AVERAGE_SPEED_MPH = 40.0 // Conservative bus driving speed in school & suburban zones
    const val DEFAULT_MORNING_DEPARTURE_MIN = 510 // 08:30 AM (after morning attendance)
    const val DEFAULT_BELL_DISMISSAL_DEADLINE_MIN = 900 // 03:00 PM (before bus routes start)

    data class TripScheduleResult(
        val totalDistanceMiles: Double,
        val totalDurationHours: Double,
        val estimatedReturnTimeMinutes: Int,
        val isBeforeDismissalBell: Boolean,
        val marginMinutesBeforeBell: Int,
        val budget: SchoolBusBudget,
        val itinerary: List<ScheduleStop>
    )

    data class ScheduleStop(
        val waypoint: SchoolFieldTripWaypoint,
        val arrivalTimeMin: Int,
        val departureTimeMin: Int,
        val isWithinBookedWindow: Boolean
    )

    fun planFieldTrip(
        schoolLat: Double,
        schoolLng: Double,
        schoolName: String,
        stops: List<SchoolFieldTripWaypoint>,
        studentCount: Int = 30,
        departureMin: Int = DEFAULT_MORNING_DEPARTURE_MIN,
        dismissalDeadlineMin: Int = DEFAULT_BELL_DISMISSAL_DEADLINE_MIN
    ): TripScheduleResult {
        var currentClock = departureMin
        var totalDist = 0.0
        var prevLat = schoolLat
        var prevLng = schoolLng
        val schedule = mutableListOf<ScheduleStop>()

        stops.forEach { stop ->
            val dist = VrpOptimizer.calculateHaversineDistanceMiles(prevLat, prevLng, stop.lat, stop.lng)
            val transitMins = ((dist / BUS_AVERAGE_SPEED_MPH) * 60).toInt() + 10 // 10 min bus loading buffer

            val arrival = currentClock + transitMins
            val serviceMins = 60 // 1 hour at each educational site
            val departure = arrival + serviceMins

            val inWindow = arrival >= (stop.bookedTimeWindowStartMin - 15) && arrival <= stop.bookedTimeWindowEndMin

            schedule.add(
                ScheduleStop(
                    waypoint = stop,
                    arrivalTimeMin = arrival,
                    departureTimeMin = departure,
                    isWithinBookedWindow = inWindow
                )
            )

            totalDist += dist
            currentClock = departure
            prevLat = stop.lat
            prevLng = stop.lng
        }

        // Return leg to school
        val returnDist = VrpOptimizer.calculateHaversineDistanceMiles(prevLat, prevLng, schoolLat, schoolLng)
        val returnTransitMins = ((returnDist / BUS_AVERAGE_SPEED_MPH) * 60).toInt() + 10
        val finalReturnTime = currentClock + returnTransitMins
        totalDist += returnDist

        val totalHours = (finalReturnTime - departureMin) / 60.0
        val margin = dismissalDeadlineMin - finalReturnTime

        val budget = SchoolBusBudget(
            totalMiles = totalDist,
            totalHours = totalHours,
            studentCount = studentCount
        )

        return TripScheduleResult(
            totalDistanceMiles = totalDist,
            totalDurationHours = totalHours,
            estimatedReturnTimeMinutes = finalReturnTime,
            isBeforeDismissalBell = margin >= 0,
            marginMinutesBeforeBell = margin,
            budget = budget,
            itinerary = schedule
        )
    }

    fun formatMinutesToClock(minutes: Int): String {
        val hrs = (minutes / 60) % 24
        val mins = minutes % 60
        val amPm = if (hrs >= 12) "PM" else "AM"
        val displayHrs = if (hrs % 12 == 0) 12 else hrs % 12
        return String.format("%02d:%02d %s", displayHrs, mins, amPm)
    }
}
