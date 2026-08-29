package dev.philgear.phototrek

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import dev.philgear.phototrek.data.local.PhotoTrekDatabase
import dev.philgear.phototrek.data.repository.WaypointRepository
import dev.philgear.phototrek.sensors.CompassSensorManager
import dev.philgear.phototrek.ui.navigation.Screen
import dev.philgear.phototrek.ui.screens.*
import dev.philgear.phototrek.ui.theme.PhotoTrekTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private lateinit var compassManager: CompassSensorManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        compassManager = CompassSensorManager(this)

        val database = PhotoTrekDatabase.getDatabase(this)
        val repository = WaypointRepository(database.waypointDao())

        setContent {
            PhotoTrekTheme {
                val navController = rememberNavController()
                val coroutineScope = rememberCoroutineScope()
                val waypoints by repository.allWaypoints.collectAsState(initial = emptyList())

                LaunchedEffect(Unit) {
                    repository.seedInitialWaypointsIfEmpty()
                }

                Scaffold(
                    bottomBar = {
                        val navBackStackEntry by navController.currentBackStackEntryAsState()
                        val currentRoute = navBackStackEntry?.destination?.route

                        NavigationBar {
                            val items = listOf(Screen.Map, Screen.BucketList, Screen.RouteSolver, Screen.SchoolTrip, Screen.SolarAr)
                            items.forEach { screen ->
                                NavigationBarItem(
                                    icon = {
                                        when (screen) {
                                            Screen.Map -> Icon(Icons.Filled.Map, contentDescription = screen.title)
                                            Screen.BucketList -> Icon(Icons.Filled.Checklist, contentDescription = screen.title)
                                            Screen.RouteSolver -> Icon(Icons.Filled.Timeline, contentDescription = screen.title)
                                            Screen.SchoolTrip -> Icon(Icons.Filled.DirectionsBus, contentDescription = screen.title)
                                            Screen.SolarAr -> Icon(Icons.Filled.WbSunny, contentDescription = screen.title)
                                            else -> Icon(Icons.Filled.Info, contentDescription = screen.title)
                                        }
                                    },
                                    label = { Text(screen.title) },
                                    selected = currentRoute == screen.route,
                                    onClick = {
                                        navController.navigate(screen.route) {
                                            popUpTo(navController.graph.findStartDestination().id) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Map.route,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(Screen.Map.route) {
                            MapScreen(
                                waypoints = waypoints,
                                onWaypointSelected = { id ->
                                    navController.navigate(Screen.Dossier.createRoute(id))
                                }
                            )
                        }
                        composable(Screen.BucketList.route) {
                            BucketListScreen(
                                waypoints = waypoints,
                                onWaypointSelected = { id ->
                                    navController.navigate(Screen.Dossier.createRoute(id))
                                },
                                onToggleCaptured = { id, current ->
                                    coroutineScope.launch {
                                        repository.toggleCaptured(id, current)
                                    }
                                }
                            )
                        }
                        composable(Screen.RouteSolver.route) {
                            RouteSolverScreen(waypoints = waypoints)
                        }
                        composable(Screen.SchoolTrip.route) {
                            SchoolTripScreen()
                        }
                        composable(Screen.SolarAr.route) {
                            SolarArScreen(compassManager = compassManager)
                        }
                        composable(Screen.Dossier.route) { backStackEntry ->
                            val waypointId = backStackEntry.arguments?.getString("waypointId")
                            val waypoint = waypoints.find { it.id == waypointId }
                            DossierScreen(
                                waypoint = waypoint,
                                onNavigateBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        compassManager.startListening()
    }

    override fun onPause() {
        super.onPause()
        compassManager.stopListening()
    }
}
