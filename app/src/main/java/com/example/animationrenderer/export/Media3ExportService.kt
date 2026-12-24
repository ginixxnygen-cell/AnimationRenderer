package com.example.animationrenderer.export

import android.content.Context
import android.net.Uri
import android.os.Environment
import androidx.media3.common.MediaItem
import androidx.media3.common.util.UnstableApi
import androidx.media3.transformer.EditedMediaItem
import androidx.media3.transformer.Effects
import androidx.media3.transformer.ExportException
import androidx.media3.transformer.ExportResult
import androidx.media3.transformer.Transformer
import com.example.animationrenderer.effects.CartoonEffect
import com.example.animationrenderer.storage.MediaStoreVideoStore
import java.io.File

@UnstableApi
class Media3ExportService(context: Context) {
    private val appContext = context.applicationContext
    private val videoStore = MediaStoreVideoStore(context)
    private var transformer: Transformer? = null

    fun start(
        uri: Uri,
        effect: CartoonEffect,
        onExportCompleted: (Uri?) -> Unit,
        onExportError: (Throwable) -> Unit
    ) {
        val outputDirectory = appContext.getExternalFilesDir(Environment.DIRECTORY_MOVIES)
            ?: appContext.filesDir
        val outputFile = File(outputDirectory, "animation_${System.currentTimeMillis()}.mp4")
        val editedItem = EditedMediaItem.Builder(MediaItem.fromUri(uri))
            .setEffects(Effects(emptyList(), listOf(effect)))
            .build()

        val listener = object : Transformer.Listener {
            override fun onCompleted(composition: androidx.media3.transformer.Composition, exportResult: ExportResult) {
                try {
                    onExportCompleted(videoStore.saveToGallery(outputFile))
                } catch (exception: Exception) {
                    onExportError(exception)
                }
            }

            override fun onError(
                composition: androidx.media3.transformer.Composition,
                exportResult: ExportResult,
                exportException: ExportException
            ) {
                onExportError(exportException)
            }
        }

        transformer = Transformer.Builder(appContext).addListener(listener).build()
        transformer?.start(editedItem, outputFile.absolutePath)
    }

    fun cancel() {
        transformer?.cancel()
        transformer = null
    }
}
