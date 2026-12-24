package com.example.animationrenderer.masking

import android.graphics.Bitmap

data class SegmentationMask(
    val width: Int,
    val height: Int,
    val alpha: ByteArray
)

/** Model boundary for future segmentation; no segmentation model is bundled yet. */
interface SegmentationService {
    suspend fun segment(frame: Bitmap): SegmentationMask
}
