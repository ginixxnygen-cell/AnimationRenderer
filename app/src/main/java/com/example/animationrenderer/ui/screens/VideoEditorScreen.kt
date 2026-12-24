package com.example.animationrenderer.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.example.animationrenderer.processing.EditorUiState
import com.example.animationrenderer.ui.theme.SurfaceElevated

@UnstableApi
@Composable
fun VideoEditorScreen(
    state: EditorUiState,
    player: ExoPlayer,
    onPickVideo: () -> Unit,
    onOpenEffects: () -> Unit,
    onStrengthChange: (Float) -> Unit,
    onEdgeChange: (Float) -> Unit,
    onLevelsChange: (Float) -> Unit,
    onExport: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ScreenIntro("Edit", "Video Editor", "Preview the selected GPU look and render your clip.")
        Card(
            modifier = Modifier.fillMaxWidth().height(230.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceElevated)
        ) {
            AndroidView(
                factory = { context ->
                    PlayerView(context).apply {
                        useController = true
                        this.player = player
                    }
                },
                update = { it.player = player },
                modifier = Modifier.fillMaxSize()
            )
        }
        Text(state.status, style = MaterialTheme.typography.bodyMedium)
        if (state.isExporting) LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        Button(onClick = onPickVideo, modifier = Modifier.fillMaxWidth()) {
            Text(if (state.selectedVideo == null) "Import video" else "Choose another video")
        }
        OutlinedButton(onClick = onOpenEffects, modifier = Modifier.fillMaxWidth()) {
            Text("Look: ${state.preset.displayName()} · Change effect")
        }
        EditorSlider("Cartoon strength", state.strength, onStrengthChange)
        EditorSlider("Outline strength", state.edge / 3f, { onEdgeChange(it * 3f) })
        EditorSlider("Colour simplification", (state.levels - 2f) / 10f, { onLevelsChange(2f + it * 10f) })
        Button(
            onClick = onExport,
            enabled = state.selectedVideo != null && !state.isExporting,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (state.isExporting) "Rendering…" else "Render video")
        }
    }
}

@Composable
private fun EditorSlider(label: String, value: Float, onValueChange: (Float) -> Unit) {
    Column {
        Text(label, style = MaterialTheme.typography.labelLarge)
        Slider(value = value.coerceIn(0f, 1f), onValueChange = onValueChange)
    }
}
