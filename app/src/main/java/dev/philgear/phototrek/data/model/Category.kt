package dev.philgear.phototrek.data.model

enum class Category(val displayName: String, val iconRes: String) {
    ALL("All Horizons", "globe"),
    VOLCANOES_PEAKS("Volcanoes & Alpine Peaks", "mountain"),
    COASTAL_LIGHTHOUSES("Coastal Lighthouses & Sea Stacks", "water"),
    CANYONS_DESERTS("Canyons & Deserts", "sun"),
    HISTORIC_BYWAYS("Historic Byways & Landmarks", "route"),
    WATERFALLS_FORESTS("Old-Growth & Waterfalls", "tree"),
    URBAN_AMERICANA("Urban Americana & Bridges", "city")
}
