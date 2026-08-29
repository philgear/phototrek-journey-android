package dev.philgear.phototrek.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.philgear.phototrek.domain.solar.SunCalcEngine
import dev.philgear.phototrek.sensors.CompassSensorManager
import dev.philgear.phototrek.ui.theme.*
import java.util.Date
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun SolarArScreen(compassManager: CompassSensorManager) {
    val heading by compassManager.azimuthHeading.collectAsState()
    val pitch by compassManager.pitch.collectAsState()

    // Calculated sun for current time (default lat/lng: Oregon Coast 45.5, -123.9)
    val sunPos = remember {
        SunCalcEngine.calculateSunPosition(Date(), 45.5, -123.9)
    }

    val deltaAzimuth = (sunPos.azimuthDegrees.toFloat() - heading)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("AUGMENTED REALITY SOLAR HUD", style = Typography.labelSmall, color = AmberPrimary)
        Text("Sun Azimuth Compass", style = Typography.headlineLarge, color = TextPrimary)

        Spacer(modifier = Modifier.height(24.dp))

        Box(
            modifier = Modifier
                .size(280.dp)
                .background(SurfaceDark, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val center = Offset(size.width / 2, size.height / 2)
                val radius = size.width / 2 - 20

                // Compass Ring
                drawCircle(color = BorderGlass, radius = radius, center = center, style = androidx.compose.ui.graphics.drawscope.Stroke(2f))

                // Sun Vector
                val sunAngleRad = Math.toRadians((sunPos.azimuthDegrees - heading - 90))
                val sunX = center.x + radius * cos(sunAngleRad).toFloat()
                val sunY = center.y + radius * sin(sunAngleRad).toFloat()

                drawLine(color = AmberPrimary, start = center, end = Offset(sunX, sunY), strokeWidth = 3f)
                drawCircle(color = AmberGlow, radius = 12f, center = Offset(sunX, sunY))
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("${heading.toInt()}°", style = Typography.headlineLarge, color = TextPrimary)
                Text("HEADING", style = Typography.labelSmall, color = TextSecondary)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("SUN AZIMUTH", style = Typography.labelSmall, color = TextSecondary)
                Text("${sunPos.azimuthDegrees.toInt()}°", style = Typography.headlineMedium, color = AmberPrimary)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("SUN ALTITUDE", style = Typography.labelSmall, color = TextSecondary)
                Text("${sunPos.altitudeDegrees.toInt()}°", style = Typography.headlineMedium, color = CyanSecondary)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("OFFSET TO SUN", style = Typography.labelSmall, color = TextSecondary)
                Text("${deltaAzimuth.toInt()}°", style = Typography.headlineMedium, color = if (kotlin.math.abs(deltaAzimuth) < 15) GreenSuccess else TextPrimary)
            }
        }
    }
}
