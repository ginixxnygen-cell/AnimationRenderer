package com.example.animationrenderer.processing

import android.net.Uri
import com.example.animationrenderer.effects.CartoonEffect

data class EditorUiState(
    val selectedVideo: Uri? = null,
    val status: String = "Import a video to begin.",
    val isExporting: Boolean = false,
    val strength: Float = 0.82f,
    val levels: Float = 5f,
    val edge: Float = 1.35f,
    val preset: CartoonEffect.Preset = CartoonEffect.Preset.CARTOON
)
