package dev.philgear.phototrek.data.model

enum class LightPhase(val label: String, val colorHex: Long) {
    GOLDEN_HOUR("Golden Hour", 0xFFF59E0B),
    BLUE_HOUR("Blue Hour", 0xFF06B6D4),
    MILKY_WAY_ASTRO("Milky Way Astro", 0xFF8B5CF6),
    SUNSET("Sunset", 0xFFEF4444),
    SUNRISE("Sunrise", 0xFFF97316),
    MISTY_MORNING("Misty Morning", 0xFF64748B)
}
