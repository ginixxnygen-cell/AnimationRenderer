package com.example.animationrenderer.processing

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.media3.common.MediaItem
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import com.example.animationrenderer.effects.CartoonEffect
import com.example.animationrenderer.export.Media3ExportService

@UnstableApi
class VideoEditorController(private val activity: ComponentActivity) {
    val player: ExoPlayer = ExoPlayer.Builder(activity).build()
    private val exportService = Media3ExportService(activity)

    var state by mutableStateOf(EditorUiState())
        private set

    var onStateChanged: ((EditorUiState) -> Unit)? = null

    fun loadVideo(uri: Uri) {
        state = state.copy(selectedVideo = uri, status = "Video ready. Choose a look and render.")
        notifyStateChanged()
        player.setVideoEffects(listOf(makeEffect()))
        player.setMediaItem(MediaItem.fromUri(uri))
        player.prepare()
        player.playWhenReady = false
    }

    fun setPreset(preset: CartoonEffect.Preset) {
        updateState(state.copy(preset = preset))
        updatePreviewEffect()
    }

    fun setStrength(strength: Float) {
        updateState(state.copy(strength = strength))
        updatePreviewEffect()
    }

    fun setEdge(edge: Float) {
        updateState(state.copy(edge = edge))
        updatePreviewEffect()
    }

    fun setLevels(levels: Float) {
        updateState(state.copy(levels = levels))
        updatePreviewEffect()
    }

    fun startExport() {
        val uri = state.selectedVideo ?: return
        updateState(state.copy(isExporting = true, status = "Preparing GPU renderer…"))
        exportService.start(
            uri = uri,
            effect = makeEffect(),
            onExportCompleted = { savedVideo ->
                val status = if (savedVideo != null) {
                    "Finished! Saved to Movies/AnimationRenderer."
                } else {
                    "Render finished. The file is in the app's Movies folder."
                }
                updateState(state.copy(isExporting = false, status = status))
                Toast.makeText(activity, "Video rendered", Toast.LENGTH_LONG).show()
                if (savedVideo != null) shareVideo(savedVideo)
            },
            onExportError = { error ->
                updateState(
                    state.copy(
                        isExporting = false,
                        status = "Render failed: ${error.message ?: "Unsupported video or device limitation"}"
                    )
                )
            }
        )
        updateState(state.copy(status = "Rendering frames on your phone GPU… Keep the app open."))
    }

    fun pause() {
        player.pause()
    }

    fun release() {
        exportService.cancel()
        player.release()
    }

    private fun makeEffect() = CartoonEffect(state.strength, state.levels, state.edge, state.preset)

    private fun updatePreviewEffect() {
        if (state.selectedVideo != null) player.setVideoEffects(listOf(makeEffect()))
    }

    private fun updateState(newState: EditorUiState) {
        state = newState
        notifyStateChanged()
    }

    private fun notifyStateChanged() {
        onStateChanged?.invoke(state)
    }

    private fun shareVideo(uri: Uri) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "video/mp4"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        activity.startActivity(Intent.createChooser(intent, "Share rendered video"))
    }
}
