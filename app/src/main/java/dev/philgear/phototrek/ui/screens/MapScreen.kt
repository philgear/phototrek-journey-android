package dev.philgear.phototrek.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import dev.philgear.phototrek.data.model.Waypoint
import dev.philgear.phototrek.ui.theme.*

@Composable
fun MapScreen(
    waypoints: List<Waypoint>,
    onWaypointSelected: (String) -> Unit
) {
    val context = LocalContext.current
    val usCenter = LatLng(41.5, -101.5)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(usCenter, 4.2f)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            properties = MapProperties(isMyLocationEnabled = false),
            uiSettings = MapUiSettings(zoomControlsEnabled = false, compassEnabled = true)
        ) {
            waypoints.forEach { wp ->
                Marker(
                    state = MarkerState(position = LatLng(wp.lat, wp.lng)),
                    title = wp.name,
                    snippet = "${wp.state} • ${wp.bestLightPhase.label}",
                    onClick = {
                        onWaypointSelected(wp.id)
                        true
                    }
                )
            }
        }

        // Top Telemetry Header
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .background(BackgroundDark.copy(alpha = 0.85f))
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("EXPEDITION ATLAS", style = Typography.labelSmall, color = AmberPrimary)
                    Text("${waypoints.size} WAYPOINTS PLOTTED", style = Typography.headlineMedium, color = TextPrimary)
                }
                Button(
                    onClick = {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps/contrib/113942925087551181722"))
                        context.startActivity(intent)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CyanSecondary)
                ) {
                    Text("Local Guide Profile", style = Typography.labelSmall, color = BackgroundDark)
                }
            }
        }
    }
}
