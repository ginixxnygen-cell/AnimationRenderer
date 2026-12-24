package com.example.animationrenderer.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BackgroundRemovalScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        ScreenIntro("Planned integration", "Background Removal", "A future segmentation-based subject isolation workspace.")
        FeatureCard(
            title = "Segmentation model not connected",
            description = "Background removal requires an integrated segmentation model and frame-processing pipeline; neither is included in this stage."
        )
        Text(
            "No background is currently removed or replaced.",
            modifier = Modifier.padding(top = 8.dp),
            style = MaterialTheme.typography.bodySmall
        )
    }
}
