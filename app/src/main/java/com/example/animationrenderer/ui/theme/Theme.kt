package com.example.animationrenderer.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val RendererColorScheme = darkColorScheme(
    primary = Purple,
    onPrimary = Background,
    secondary = PurpleBright,
    background = Background,
    onBackground = TextPrimary,
    surface = Surface,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceElevated,
    onSurfaceVariant = TextSecondary,
    outline = Border
)

@Composable
fun AnimationRendererTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = RendererColorScheme,
        content = content
    )
}
