package com.example.animationrenderer.navigation

enum class AppDestination(val route: String, val title: String, val shortLabel: String) {
    HOME("home", "Home", "H"),
    EFFECTS("effects", "Effects Library", "FX"),
    EDITOR("editor", "Video Editor", "ED"),
    AI_ASSISTANT("ai-assistant", "AI Assistant", "AI"),
    MASKING("masking", "Masking", "MK"),
    TRACKING("tracking", "Tracking", "TR"),
    BACKGROUND_REMOVAL("background-removal", "Background Removal", "BG"),
    EXPORT("export", "Export", "EX"),
    PROJECTS("projects", "Projects", "PR"),
    SETTINGS("settings", "Settings", "ST")
}
