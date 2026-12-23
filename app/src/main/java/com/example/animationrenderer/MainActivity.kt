package com.example.animationrenderer

import android.content.ContentValues
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.view.Gravity
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.LinearLayout
import android.widget.SeekBar
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.media3.common.MediaItem
import androidx.media3.common.util.UnstableApi
import androidx.media3.transformer.EditedMediaItem
import androidx.media3.transformer.Effects
import androidx.media3.transformer.ExportException
import androidx.media3.transformer.ExportResult
import androidx.media3.transformer.Transformer
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import java.io.File
import java.io.FileInputStream
import java.io.OutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@UnstableApi
class MainActivity : ComponentActivity() {
    private var selectedVideo: Uri? = null
    private var player: ExoPlayer? = null
    private var transformer: Transformer? = null
    private var strength = 0.82f
    private var levels = 5f
    private var edge = 1.35f
    private var preset = CartoonEffect.Preset.CARTOON
    private lateinit var playerView: PlayerView
    private lateinit var status: TextView
    private lateinit var exportButton: Button

    private val pickVideo = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            selectedVideo = uri
            preparePreview(uri)
            status.text = "Video ready. Choose a look and render."
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(15, 15, 24)
        window.navigationBarColor = android.graphics.Color.rgb(15, 15, 24)
        buildInterface()
        player = ExoPlayer.Builder(this).build()
        playerView.player = player
    }

    private fun buildInterface() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(18))
            setBackgroundColor(android.graphics.Color.rgb(15, 15, 24))
        }
        val title = TextView(this).apply {
            text = "ANIMATION RENDERER"
            textSize = 21f
            setTextColor(android.graphics.Color.WHITE)
            setTypeface(null, android.graphics.Typeface.BOLD)
        }
        val subtitle = TextView(this).apply {
            text = "GPU video stylisation • Offline rendering"
            textSize = 12f
            setTextColor(0xFFAAA9BC.toInt())
        }
        playerView = PlayerView(this).apply {
            useController = true
            setBackgroundColor(android.graphics.Color.BLACK)
        }
        val pick = makeButton("IMPORT VIDEO") { pickVideo.launch("video/*") }
        val presetLabel = makeLabel("RENDER STYLE")
        val spinner = Spinner(this).apply {
            adapter = ArrayAdapter(this@MainActivity, android.R.layout.simple_spinner_dropdown_item,
                listOf("Cartoon", "Comic", "Cel shading", "Neon illustration"))
            setSelection(0)
            setOnItemSelectedListener(object : android.widget.AdapterView.OnItemSelectedListener {
                override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
                override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: View?, position: Int, id: Long) {
                    preset = CartoonEffect.Preset.values()[position]
                    updatePreviewEffect()
                }
            })
        }
        val strengthLabel = makeLabel("CARTOON STRENGTH")
        val strengthBar = makeSeekBar(82) { strength = it / 100f; updatePreviewEffect() }
        val edgeLabel = makeLabel("OUTLINE STRENGTH")
        val edgeBar = makeSeekBar(45) { edge = it / 100f * 3f; updatePreviewEffect() }
        val levelsLabel = makeLabel("COLOUR SIMPLIFICATION")
        val levelsBar = makeSeekBar(30) { levels = 2f + it / 10f; updatePreviewEffect() }
        status = TextView(this).apply {
            text = "Import a video to begin."
            textSize = 12f
            setTextColor(0xFFB9B8C8.toInt())
            setPadding(0, dp(12), 0, dp(8))
        }
        exportButton = makeButton("RENDER VIDEO") { startExport() }.apply { isEnabled = false }

        root.addView(title)
        root.addView(subtitle)
        root.addView(playerView, LinearLayout.LayoutParams(-1, 0, 1.2f).apply { topMargin = dp(14); bottomMargin = dp(12) })
        root.addView(pick)
        root.addView(presetLabel)
        root.addView(spinner)
        root.addView(strengthLabel)
        root.addView(strengthBar)
        root.addView(edgeLabel)
        root.addView(edgeBar)
        root.addView(levelsLabel)
        root.addView(levelsBar)
        root.addView(status)
        root.addView(exportButton)
        setContentView(root)
    }

    private fun preparePreview(uri: Uri) {
        player?.apply {
            setVideoEffects(listOf(makeEffect()))
            setMediaItem(MediaItem.fromUri(uri))
            prepare()
            playWhenReady = false
        }
        exportButton.isEnabled = true
    }

    private fun updatePreviewEffect() {
        if (selectedVideo != null) player?.setVideoEffects(listOf(makeEffect()))
    }

    private fun makeEffect() = CartoonEffect(strength, levels, edge, preset)

    private fun startExport() {
        val uri = selectedVideo ?: return
        exportButton.isEnabled = false
        status.text = "Preparing GPU renderer…"
        val outputDir = getExternalFilesDir(Environment.DIRECTORY_MOVIES) ?: filesDir
        val outputFile = File(outputDir, "animation_${System.currentTimeMillis()}.mp4")
        val editedItem = EditedMediaItem.Builder(MediaItem.fromUri(uri))
            .setEffects(Effects(emptyList(), listOf(makeEffect())))
            .build()
        val listener = object : Transformer.Listener {
            override fun onCompleted(composition: androidx.media3.transformer.Composition, exportResult: ExportResult) {
                runOnUiThread {
                    try {
                        val saved = copyToGallery(outputFile)
                        status.text = "Finished! Saved to Movies/AnimationRenderer."
                        Toast.makeText(this@MainActivity, "Video rendered and saved", Toast.LENGTH_LONG).show()
                        if (saved != null) shareVideo(saved)
                    } catch (e: Exception) {
                        status.text = "Render finished, but gallery save failed: ${e.message}"
                    }
                    exportButton.isEnabled = true
                }
            }
            override fun onError(composition: androidx.media3.transformer.Composition, exportResult: ExportResult, exportException: ExportException) {
                runOnUiThread {
                    status.text = "Render failed: ${exportException.message ?: "Unsupported video or device limitation"}"
                    exportButton.isEnabled = true
                }
            }
        }
        transformer = Transformer.Builder(this).addListener(listener).build()
        status.text = "Rendering frames on your phone GPU… Keep the app open."
        transformer?.start(editedItem, outputFile.absolutePath)
    }

    private fun copyToGallery(file: File): Uri? {
        if (!file.exists()) return null
        if (Build.VERSION.SDK_INT >= 29) {
            val values = ContentValues().apply {
                put(MediaStore.Video.Media.DISPLAY_NAME, "Animation_${SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date())}.mp4")
                put(MediaStore.Video.Media.MIME_TYPE, "video/mp4")
                put(MediaStore.Video.Media.RELATIVE_PATH, Environment.DIRECTORY_MOVIES + "/AnimationRenderer")
                put(MediaStore.Video.Media.IS_PENDING, 1)
            }
            val uri = contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, values) ?: return null
            contentResolver.openOutputStream(uri).use { output -> FileInputStream(file).use { input -> input.copyTo(output!!) } }
            values.clear(); values.put(MediaStore.Video.Media.IS_PENDING, 0)
            contentResolver.update(uri, values, null, null)
            file.delete()
            return uri
        }
        return null // On older Android, output remains in the app's Movies folder.
    }

    private fun shareVideo(uri: Uri) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "video/mp4"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        startActivity(Intent.createChooser(intent, "Share rendered video"))
    }

    private fun makeButton(text: String, action: () -> Unit) = Button(this).apply {
        this.text = text
        isAllCaps = false
        setTextColor(android.graphics.Color.WHITE)
        backgroundTintList = ContextCompat.getColorStateList(this@MainActivity, android.R.color.holo_purple)
        setOnClickListener { action() }
    }

    private fun makeLabel(text: String) = TextView(this).apply {
        this.text = text
        textSize = 11f
        setTextColor(0xFFCAC9D8.toInt())
        setPadding(0, dp(9), 0, 0)
    }

    private fun makeSeekBar(initial: Int, changed: (Int) -> Unit) = SeekBar(this).apply {
        max = 100
        progress = initial
        setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) { if (fromUser) changed(progress) }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
    }

    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()

    override fun onStop() {
        super.onStop()
        player?.pause()
    }

    override fun onDestroy() {
        transformer?.cancel()
        player?.release()
        player = null
        super.onDestroy()
    }
}
