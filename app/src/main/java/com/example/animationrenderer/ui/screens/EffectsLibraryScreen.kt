package com.example.animationrenderer.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.animationrenderer.effects.CartoonEffect

@Composable
fun EffectsLibraryScreen(
    selectedPreset: CartoonEffect.Preset,
    onSelectPreset: (CartoonEffect.Preset) -> Unit,
    onOpenEditor: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        ScreenIntro("GPU effects", "Effects Library", "Select a shader look. Your selection applies to preview and export.")
        CartoonEffect.Preset.entries.forEach { preset ->
            val selected = preset == selectedPreset
            FeatureCard(
                title = preset.displayName(),
                description = if (selected) "Selected for the current edit." else "Built-in real-time shader preset.",
                eyebrow = if (selected) "Selected" else null,
                onClick = { onSelectPreset(preset) }
            )
        }
        Text(
            "Layered effects, custom presets, keyframes and per-clip targeting are planned for later stages.",
            style = MaterialTheme.typography.bodySmall
        )
        Button(onClick = onOpenEditor) { Text("Open editor") }
    }
}

internal fun CartoonEffect.Preset.displayName(): String = when (this) {
    CartoonEffect.Preset.CARTOON -> "Cartoon"
    CartoonEffect.Preset.COMIC -> "Comic"
    CartoonEffect.Preset.CEL_SHADE -> "Cel shading"
    CartoonEffect.Preset.NEON -> "Neon illustration"
}
