package com.example.animationrenderer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.media3.common.util.UnstableApi
import com.example.animationrenderer.navigation.AnimationRendererApp
import com.example.animationrenderer.processing.VideoEditorController
import com.example.animationrenderer.ui.theme.AnimationRendererTheme

@UnstableApi
class MainActivity : ComponentActivity() {
    private lateinit var editorController: VideoEditorController
    private var onVideoSelected: (() -> Unit)? = null

    private val pickVideo = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            editorController.loadVideo(it)
            onVideoSelected?.invoke()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(15, 13, 23)
        window.navigationBarColor = android.graphics.Color.rgb(15, 13, 23)
        editorController = VideoEditorController(this)

        setContent {
            AnimationRendererTheme {
                AnimationRendererApp(
                    editorController = editorController,
                    onPickVideo = { pickVideo.launch("video/*") },
                    setOnVideoSelected = { onVideoSelected = it }
                )
            }
        }
    }

    override fun onStop() {
        super.onStop()
        if (::editorController.isInitialized) editorController.pause()
    }

    override fun onDestroy() {
        if (::editorController.isInitialized) editorController.release()
        super.onDestroy()
    }
}
