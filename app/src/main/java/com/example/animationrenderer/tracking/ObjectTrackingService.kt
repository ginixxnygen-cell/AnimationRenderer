package com.example.animationrenderer.tracking

import android.graphics.Bitmap

data class TrackedObject(
    val id: Long,
    val left: Float,
    val top: Float,
    val right: Float,
    val bottom: Float
)

/** Contract for future video tracking; no tracking engine is connected yet. */
interface ObjectTrackingService {
    suspend fun track(frame: Bitmap, timestampUs: Long): List<TrackedObject>
}
