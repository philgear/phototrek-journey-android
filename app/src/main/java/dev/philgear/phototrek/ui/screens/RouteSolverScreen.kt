package dev.philgear.phototrek.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.philgear.phototrek.data.model.Waypoint
import dev.philgear.phototrek.domain.vrp.VrpOptimizer
import dev.philgear.phototrek.ui.theme.*

@Composable
fun RouteSolverScreen(waypoints: List<Waypoint>) {
    val routePlan = remember(waypoints) {
        if (waypoints.isNotEmpty()) {
            VrpOptimizer.solveExpeditionItinerary(waypoints.first(), waypoints)
        } else null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .padding(16.dp)
    ) {
        Text("OR-TOOLS EXPEDITION ROUTER", style = Typography.labelSmall, color = CyanSecondary)
        Text("Optimized Itinerary", style = Typography.headlineLarge, color = TextPrimary)

        Spacer(modifier = Modifier.height(12.dp))

        if (routePlan != null) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SurfaceDark, RoundedCornerShape(8.dp))
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Column {
                    Text("TOTAL DISTANCE", style = Typography.labelSmall, color = TextSecondary)
                    Text("${routePlan.totalDistanceMiles.toInt()} MI", style = Typography.headlineMedium, color = AmberPrimary)
                }
                Column {
                    Text("DRIVE + SHOOT TIME", style = Typography.labelSmall, color = TextSecondary)
                    Text("${routePlan.totalDurationMinutes / 60}H ${routePlan.totalDurationMinutes % 60}M", style = Typography.headlineMedium, color = CyanSecondary)
                }
                Column {
                    Text("FEASIBILITY", style = Typography.labelSmall, color = TextSecondary)
                    Text("${(routePlan.feasibilityScore * 100).toInt()}%", style = Typography.headlineMedium, color = GreenSuccess)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                itemsIndexed(routePlan.orderedWaypoints) { index, wp ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .background(SurfaceVariant, RoundedCornerShape(6.dp))
                            .border(1.dp, BorderGlass, RoundedCornerShape(6.dp))
                            .padding(10.dp)
                    ) {
                        Text("STEP ${index + 1}", style = Typography.labelSmall, color = AmberPrimary)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(wp.name, style = Typography.titleMedium, color = TextPrimary)
                            Text("${wp.state} • Target: ${wp.bestLightPhase.label}", style = Typography.labelSmall, color = TextSecondary)
                        }
                    }
                }
            }
        }
    }
}
