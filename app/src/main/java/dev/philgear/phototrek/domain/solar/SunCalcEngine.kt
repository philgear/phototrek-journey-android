package dev.philgear.phototrek.domain.solar

import dev.philgear.phototrek.data.model.SunPosition
import java.util.Calendar
import java.util.Date
import kotlin.math.*

/**
 * Pure Kotlin astronomical solar calculation engine.
 * Computes exact sun azimuth, altitude, sunrise, sunset, golden hour, and blue hour.
 */
object SunCalcEngine {

    private const val RAD = Math.PI / 180.0
    private const val DEG = 180.0 / Math.PI
    private const val J0 = 0.0009
    private const val J1970 = 2440588.0
    private const val J2000 = 2451545.0
    private const val E = RAD * 23.4397 // obliquity of the Earth

    fun calculateSunPosition(date: Date, lat: Double, lng: Double): SunPosition {
        val lw = -lng * RAD
        val phi = lat * RAD
        val d = toDays(date)

        val c = getSunCoords(d)
        val h = siderealTime(d, lw) - c.ra

        val azimuth = atan2(sin(h), cos(h) * sin(phi) - tan(c.dec) * cos(phi))
        val altitude = asin(sin(phi) * sin(c.dec) + cos(phi) * cos(c.dec) * cos(h))

        // Normalized azimuth in degrees clockwise from North (0° = N, 90° = E, 180° = S, 270° = W)
        var azDeg = (azimuth * DEG + 180.0) % 360.0
        if (azDeg < 0) azDeg += 360.0

        val altDeg = altitude * DEG

        // Calculate Solar Transit and Phases for the day
        val cal = Calendar.getInstance().apply {
            time = date
            set(Calendar.HOUR_OF_DAY, 12)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
        }
        val noonDate = cal.time
        val noonDays = toDays(noonDate)
        val n = julianCycle(noonDays, lw)
        val ds = approxTransit(0.0, lw, n)
        val m = solarMeanAnomaly(ds)
        val l = eclipticLongitude(m)
        val dec = declination(l, 0.0)
        val jnoon = solarTransitJ(ds, m, l)

        // Geometric angles for sun events:
        // -0.833° = Standard Sunrise / Sunset
        // 6.0° = Golden Hour boundary (+6° to -4°)
        // -4.0° to -8.0° = Blue Hour boundary
        val sunriseJ = getSetJ(-0.833 * RAD, lw, phi, dec, n, m, l)
        val sunsetJ = jnoon + (jnoon - sunriseJ)

        val goldenMorningStartJ = getSetJ(-4.0 * RAD, lw, phi, dec, n, m, l)
        val goldenMorningEndJ = getSetJ(6.0 * RAD, lw, phi, dec, n, m, l)

        val goldenEveningStartJ = jnoon + (jnoon - goldenMorningEndJ)
        val goldenEveningEndJ = jnoon + (jnoon - goldenMorningStartJ)

        val blueEveningStartJ = goldenEveningEndJ
        val blueEveningEndJ = jnoon + (jnoon - getSetJ(-8.0 * RAD, lw, phi, dec, n, m, l))

        return SunPosition(
            azimuthDegrees = azDeg,
            altitudeDegrees = altDeg,
            sunriseTimestamp = fromJulian(sunriseJ),
            sunsetTimestamp = fromJulian(sunsetJ),
            goldenHourMorningStart = fromJulian(goldenMorningStartJ),
            goldenHourMorningEnd = fromJulian(goldenMorningEndJ),
            goldenHourEveningStart = fromJulian(goldenEveningStartJ),
            goldenHourEveningEnd = fromJulian(goldenEveningEndJ),
            blueHourEveningStart = fromJulian(blueEveningStartJ),
            blueHourEveningEnd = fromJulian(blueEveningEndJ)
        )
    }

    private fun toJulian(date: Date): Double = date.time / 86400000.0 - 0.5 + J1970
    private fun fromJulian(j: Double): Long = ((j + 0.5 - J1970) * 86400000.0).toLong()
    private fun toDays(date: Date): Double = toJulian(date) - J2000

    private fun rightAscension(l: Double, b: Double): Double = atan2(sin(l) * cos(E) - tan(b) * sin(E), cos(l))
    private fun declination(l: Double, b: Double): Double = asin(sin(b) * cos(E) + cos(b) * sin(E) * sin(l))

    private fun siderealTime(d: Double, lw: Double): Double = RAD * (280.16 + 360.9856235 * d) - lw
    private fun solarMeanAnomaly(d: Double): Double = RAD * (357.5291 + 0.98560028 * d)

    private fun eclipticLongitude(m: Double): Double {
        val c = RAD * (1.9148 * sin(m) + 0.02 * sin(2 * m) + 0.0003 * sin(3 * m))
        val p = RAD * 102.9372
        return m + c + p + Math.PI
    }

    private data class Coords(val ra: Double, val dec: Double)

    private fun getSunCoords(d: Double): Coords {
        val m = solarMeanAnomaly(d)
        val l = eclipticLongitude(m)
        return Coords(rightAscension(l, 0.0), declination(l, 0.0))
    }

    private fun julianCycle(d: Double, lw: Double): Double = round(d - J0 - lw / (2 * Math.PI))
    private fun approxTransit(ht: Double, lw: Double, n: Double): Double = J0 + (ht + lw) / (2 * Math.PI) + n
    private fun solarTransitJ(ds: Double, m: Double, l: Double): Double = J2000 + ds + 0.0053 * sin(m) - 0.0069 * sin(2 * l)

    private fun hourAngle(h: Double, phi: Double, d: Double): Double {
        val cosH = (sin(h) - sin(phi) * sin(d)) / (cos(phi) * cos(d))
        return if (cosH < -1.0) Math.PI else if (cosH > 1.0) 0.0 else acos(cosH)
    }

    private fun getSetJ(h: Double, lw: Double, phi: Double, dec: Double, n: Double, m: Double, l: Double): Double {
        val w = hourAngle(h, phi, dec)
        val a = approxTransit(w, lw, n)
        return solarTransitJ(a, m, l)
    }
}
