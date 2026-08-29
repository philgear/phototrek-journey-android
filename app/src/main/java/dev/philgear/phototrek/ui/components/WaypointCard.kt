package dev.philgear.phototrek.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.Circle
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.philgear.phototrek.data.model.Waypoint
import dev.philgear.phototrek.ui.theme.*

@Composable
fun WaypointCard(
    waypoint: Waypoint,
    onClick: () -> Unit,
    onToggleCaptured: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .background(SurfaceDark, RoundedCornerShape(8.dp))
            .border(
                1.dp,
                if (waypoint.isCaptured) AmberPrimary.copy(alpha = 0.5f) else BorderGlass,
                RoundedCornerShape(8.dp)
            )
            .clickable { onClick() }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onToggleCaptured) {
            Icon(
                imageVector = if (waypoint.isCaptured) Icons.Filled.CheckCircle else Icons.Outlined.Circle,
                contentDescription = "Capture status",
                tint = if (waypoint.isCaptured) AmberPrimary else TextSecondary
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = waypoint.name,
                style = Typography.titleMedium,
                color = TextPrimary
            )
            Text(
                text = "${waypoint.region} • ${waypoint.elevationFt} FT",
                style = Typography.labelSmall,
                color = TextSecondary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                TelemetryBadge(label = "LIGHT", value = waypoint.bestLightPhase.label, color = Color(waypoint.bestLightPhase.colorHex))
                TelemetryBadge(label = "OPTICS", value = waypoint.recommendedLens.split(" ").firstOrNull() ?: "Lens", color = CyanSecondary)
            }
        }
    }
}
