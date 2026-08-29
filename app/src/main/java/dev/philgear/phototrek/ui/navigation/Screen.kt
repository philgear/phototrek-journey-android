package dev.philgear.phototrek.ui.navigation

sealed class Screen(val route: String, val title: String, val iconName: String) {
    data object Map : Screen("map", "Map Atlas", "Map")
    data object BucketList : Screen("bucket_list", "Bucket List", "Checklist")
    data object RouteSolver : Screen("route_solver", "VRP Solver", "Timeline")
    data object SolarAr : Screen("solar_ar", "Solar AR HUD", "WbSunny")
    data object SchoolTrip : Screen("school_trip", "Field Trip", "DirectionsBus")
    data object Dossier : Screen("dossier/{waypointId}", "Field Dossier", "Info") {
        fun createRoute(waypointId: String) = "dossier/$waypointId"
    }
}
