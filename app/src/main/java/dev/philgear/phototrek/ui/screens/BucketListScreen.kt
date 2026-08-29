package dev.philgear.phototrek.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.philgear.phototrek.data.model.Waypoint
import dev.philgear.phototrek.ui.components.WaypointCard
import dev.philgear.phototrek.ui.theme.*

@Composable
fun BucketListScreen(
    waypoints: List<Waypoint>,
    onWaypointSelected: (String) -> Unit,
    onToggleCaptured: (String, Boolean) -> Unit
) {
    val capturedCount = waypoints.count { it.isCaptured }
    val progress = if (waypoints.isNotEmpty()) capturedCount.toFloat() / waypoints.size else 0f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .padding(16.dp)
    ) {
        Text("THE GREAT AMERICAN BUCKET LIST", style = Typography.labelSmall, color = AmberPrimary)
        Text("Expedition Checkpoints", style = Typography.headlineLarge, color = TextPrimary)

        Spacer(modifier = Modifier.height(12.dp))

        // Progress Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("QUEST COMPLETION", style = Typography.labelSmall, color = TextSecondary)
            Text("$capturedCount OF ${waypoints.size} (${(progress * 100).toInt()}%)", style = Typography.labelSmall, color = AmberGlow)
        }
        Spacer(modifier = Modifier.height(6.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxWidth().height(8.dp),
            color = AmberPrimary,
            trackColor = SurfaceVariant
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(waypoints) { wp ->
                WaypointCard(
                    waypoint = wp,
                    onClick = { onWaypointSelected(wp.id) },
                    onToggleCaptured = { onToggleCaptured(wp.id, wp.isCaptured) }
                )
            }
        }
    }
}
