package dev.philgear.phototrek.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.philgear.phototrek.data.model.AnonymousHeadcount
import dev.philgear.phototrek.data.model.SchoolFieldTripWaypoint
import dev.philgear.phototrek.data.model.TeachableMoment
import dev.philgear.phototrek.domain.vrp.SchoolBusVrpOptimizer
import dev.philgear.phototrek.ui.theme.*

@Composable
fun SchoolTripScreen() {
    var headcount by remember { mutableStateOf(AnonymousHeadcount(expectedCount = 28, boardedCount = 28)) }
    var citizenSciCount by remember { mutableStateOf(64) }

    val sampleStops = remember {
        listOf(
            SchoolFieldTripWaypoint(
                id = "omsi-science",
                name = "OMSI Science & Planetarium Dome",
                lat = 45.5085,
                lng = -122.6658,
                bookedTimeWindowStartMin = 570, // 09:30 AM
                bookedTimeWindowEndMin = 675,   // 11:15 AM
                parkingBusZoneInfo = "Bus Bay 3 (South Lot, Free Bus Pass)",
                teachableMoment = TeachableMoment(
                    topic = "Optics & Planetary Astronomy",
                    subjectArea = "Physics / Space STEM",
                    intercomDiscussionPrompt = "Notice how the Willamette River submarine uses periscopes—our camera lenses use similar total internal reflection prisms!"
                ),
                citizenScienceProject = dev.philgear.phototrek.data.model.CitizenScienceProject(
                    id = "zoo-wildlife",
                    name = "Zooniverse: Snapshot USA Camera Traps",
                    platform = "Zooniverse",
                    taskDescription = "Classify native Pacific Northwest mammals in camera trap photos",
                    completedCount = 64,
                    targetCount = 100,
                    microGrantPerUnit = 0.50,
                    sponsorName = "Pacific NW STEM Foundation Micro-Grant"
                )
            ),
            SchoolFieldTripWaypoint(
                id = "bonneville-fish-hatchery",
                name = "Bonneville Dam & Sturgeon Center",
                lat = 45.6443,
                lng = -121.9442,
                bookedTimeWindowStartMin = 720, // 12:00 PM (Lunch & Tour)
                bookedTimeWindowEndMin = 810,   // 01:30 PM
                parkingBusZoneInfo = "Commercial Bus Loop at Visitor Center",
                teachableMoment = TeachableMoment(
                    topic = "Hydroelectric Energy & Columbia River Ecology",
                    subjectArea = "Earth Science & Ecology",
                    intercomDiscussionPrompt = "The Bonneville Dam generates 1.2 gigawatts of zero-carbon power—how many homes does that power?"
                )
            )
        )
    }

    val basePlan = remember(sampleStops) {
        SchoolBusVrpOptimizer.planFieldTrip(
            schoolLat = 45.5152,
            schoolLng = -122.6784,
            schoolName = "Lincoln High School",
            stops = sampleStops,
            studentCount = 28
        )
    }

    val earnedGrantOffset = citizenSciCount * 0.50
    val updatedBudget = basePlan.budget.copy(citizenScienceFundingOffset = earnedGrantOffset)
    val tripPlan = basePlan.copy(budget = updatedBudget)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .padding(16.dp)
    ) {
        Text("COPPA-SAFE EDUCATOR & BUS DISPATCH", style = Typography.labelSmall, color = CyanSecondary)
        Text("Teachable Field Trip Planner", style = Typography.headlineLarge, color = TextPrimary)

        Spacer(modifier = Modifier.height(12.dp))

        // Anonymous Headcount HUD (COPPA Compliant - 0 PII)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(SurfaceDark, RoundedCornerShape(8.dp))
                .border(1.dp, if (headcount.isAllAccountedFor) GreenSuccess.copy(alpha = 0.5f) else AmberPrimary, RoundedCornerShape(8.dp))
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("ANONYMOUS BUS HEADCOUNT", style = Typography.labelSmall, color = TextSecondary)
                Text(
                    if (headcount.isAllAccountedFor) "ALL ${headcount.boardedCount}/${headcount.expectedCount} ACCOUNTED FOR" else "ALERT: ${headcount.missingCount} MISSING",
                    style = Typography.headlineMedium,
                    color = if (headcount.isAllAccountedFor) GreenSuccess else AmberPrimary
                )
                Text("COPPA Privacy: Zero Student PII Stored", style = Typography.labelSmall, color = CyanSecondary)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                IconButton(
                    onClick = { if (headcount.boardedCount > 0) headcount = headcount.copy(boardedCount = headcount.boardedCount - 1) },
                    modifier = Modifier.background(SurfaceVariant, RoundedCornerShape(4.dp))
                ) {
                    Icon(Icons.Filled.Remove, contentDescription = "Decrease", tint = TextPrimary)
                }
                IconButton(
                    onClick = { if (headcount.boardedCount < headcount.expectedCount) headcount = headcount.copy(boardedCount = headcount.boardedCount + 1) },
                    modifier = Modifier.background(SurfaceVariant, RoundedCornerShape(4.dp))
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "Increase", tint = TextPrimary)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Citizen Science Fundraiser & Research HUD (Zooniverse / SciStarter)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(SurfaceDark, RoundedCornerShape(8.dp))
                .border(1.dp, Color(0xFF10B981).copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                .padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("🔬 CITIZEN SCIENCE QUEST & FUNDRAISER", style = Typography.labelSmall, color = GreenSuccess)
                    Text("Zooniverse: Snapshot USA Wildlife", style = Typography.titleMedium, color = TextPrimary)
                }
                Button(
                    onClick = { citizenSciCount = (citizenSciCount + 5).coerceAtMost(100) },
                    colors = ButtonDefaults.buttonColors(containerColor = GreenSuccess),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text("+5 Quests", style = Typography.labelSmall, color = Color.Black)
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = { (citizenSciCount / 100f).coerceIn(0f, 1f) },
                modifier = Modifier.fillMaxWidth().height(6.dp),
                color = GreenSuccess,
                trackColor = SurfaceVariant
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("${citizenSciCount}/100 Classifications", style = Typography.labelSmall, color = TextSecondary)
                Text("+$${String.format("%.2f", earnedGrantOffset)} Micro-Grant Offset", style = Typography.labelSmall, color = GreenSuccess)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Schedule & Budget Card
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(SurfaceDark, RoundedCornerShape(8.dp))
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("RETURN TIME", style = Typography.labelSmall, color = TextSecondary)
                Text(
                    SchoolBusVrpOptimizer.formatMinutesToClock(tripPlan.estimatedReturnTimeMinutes),
                    style = Typography.headlineMedium,
                    color = if (tripPlan.isBeforeDismissalBell) GreenSuccess else Color(0xFFEF4444)
                )
                Text("Bell Buffer: ${tripPlan.marginMinutesBeforeBell}m", style = Typography.labelSmall, color = TextSecondary)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("NET TRIP COST", style = Typography.labelSmall, color = TextSecondary)
                Text("$${String.format("%.2f", tripPlan.budget.netTotalCost)}", style = Typography.headlineMedium, color = AmberPrimary)
                Text("$${String.format("%.2f", tripPlan.budget.costPerStudent)} / student", style = Typography.labelSmall, color = AmberGlow)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("TEACHABLE STOPS & CITIZEN SCIENCE LOCATIONS", style = Typography.labelSmall, color = TextSecondary)
        Spacer(modifier = Modifier.height(6.dp))

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(tripPlan.itinerary) { item ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .background(SurfaceVariant, RoundedCornerShape(8.dp))
                        .border(1.dp, BorderGlass, RoundedCornerShape(8.dp))
                        .padding(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(item.waypoint.name, style = Typography.titleMedium, color = TextPrimary)
                        Text(
                            "${SchoolBusVrpOptimizer.formatMinutesToClock(item.arrivalTimeMin)} - ${SchoolBusVrpOptimizer.formatMinutesToClock(item.departureTimeMin)}",
                            style = Typography.labelSmall,
                            color = CyanSecondary
                        )
                    }
                    Text("🚌 ${item.waypoint.parkingBusZoneInfo}", style = Typography.labelSmall, color = AmberGlow)
                    
                    if (item.waypoint.teachableMoment != null) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("🎙️ TEACHABLE PROMPT: ${item.waypoint.teachableMoment.topic} (${item.waypoint.teachableMoment.subjectArea})", style = Typography.labelSmall, color = GreenSuccess)
                        Text(item.waypoint.teachableMoment.intercomDiscussionPrompt, style = Typography.bodyMedium, color = TextPrimary)
                    }
                }
            }
        }
    }
}
