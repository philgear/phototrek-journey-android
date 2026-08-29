package dev.philgear.phototrek.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import dev.philgear.phototrek.data.model.Waypoint
import dev.philgear.phototrek.ui.components.TelemetryBadge
import dev.philgear.phototrek.ui.theme.*

@Composable
fun DossierScreen(
    waypoint: Waypoint?,
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current

    if (waypoint == null) {
        Box(modifier = Modifier.fillMaxSize().background(BackgroundDark), contentAlignment = androidx.compose.ui.Alignment.Center) {
            Text("Waypoint Not Found", color = TextPrimary)
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Button(onClick = onNavigateBack, colors = ButtonDefaults.buttonColors(containerColor = SurfaceVariant)) {
            Text("← Back to Atlas", style = Typography.labelSmall, color = TextPrimary)
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(waypoint.region.uppercase(), style = Typography.labelSmall, color = AmberPrimary)
        Text(waypoint.name, style = Typography.headlineLarge, color = TextPrimary)

        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TelemetryBadge(label = "ELEVATION", value = "${waypoint.elevationFt} FT", color = CyanSecondary)
            TelemetryBadge(label = "LIGHT", value = waypoint.bestLightPhase.label, color = AmberGlow)
            TelemetryBadge(label = "LENS", value = waypoint.recommendedLens, color = TextPrimary)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("FIELD DOSSIER", style = Typography.labelSmall, color = TextSecondary)
        Text(waypoint.fieldDossier, style = Typography.bodyMedium, color = TextPrimary)

        Spacer(modifier = Modifier.height(16.dp))

        Text("LOCAL GUIDE PRO TIP", style = Typography.labelSmall, color = AmberPrimary)
        Text(waypoint.localGuideProTip, style = Typography.bodyMedium, color = TextPrimary)

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                val gmmIntentUri = Uri.parse("google.navigation:q=${waypoint.lat},${waypoint.lng}")
                val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri).apply {
                    setPackage("com.google.android.apps.maps")
                }
                context.startActivity(mapIntent)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = AmberPrimary)
        ) {
            Text("Launch Google Maps Turn-by-Turn", style = Typography.titleMedium, color = BackgroundDark)
        }
    }
}
