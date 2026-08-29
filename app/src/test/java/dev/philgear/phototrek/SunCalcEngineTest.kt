package dev.philgear.phototrek

import dev.philgear.phototrek.domain.solar.SunCalcEngine
import org.junit.Assert.*
import org.junit.Test
import java.util.Calendar

class SunCalcEngineTest {

    @Test
    fun testSunPositionCalculatesCorrectAzimuthAndAltitude() {
        val cal = Calendar.getInstance().apply {
            set(2026, Calendar.JUNE, 21, 12, 0, 0) // Summer Solstice Solar Noon
        }
        val sunPos = SunCalcEngine.calculateSunPosition(cal.time, 45.5152, -122.6784) // Portland, OR

        assertTrue("Azimuth should be positive degrees", sunPos.azimuthDegrees in 0.0..360.0)
        assertTrue("Summer solar noon altitude should be high in Northern hemisphere", sunPos.altitudeDegrees > 60.0)
        assertTrue("Sunrise timestamp should be valid", sunPos.sunriseTimestamp > 0)
        assertTrue("Sunset timestamp should be valid", sunPos.sunsetTimestamp > sunPos.sunriseTimestamp)
    }
}
