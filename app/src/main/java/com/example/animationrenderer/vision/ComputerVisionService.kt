package com.example.animationrenderer.vision

import android.graphics.Bitmap

data class FrameAnalysis(
    val timestampUs: Long,
    val labels: List<String>
)

/** Contract for future on-device frame analysis; no computer-vision engine is wired yet. */
interface ComputerVisionService {
    suspend fun analyze(frame: Bitmap, timestampUs: Long): FrameAnalysis
}
