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
fun SettingsScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        ScreenIntro("Application", "Settings", "Build and processing information.")
        FeatureCard(title = "Processing", description = "Video preview and stylisation run on-device using Media3 and OpenGL ES.")
        FeatureCard(title = "AI and vision models", description = "No model runtime is bundled or active in this build.")
        Text(
            "Additional user preferences will be added when their behavior is defined.",
            modifier = Modifier.padding(top = 8.dp),
            style = MaterialTheme.typography.bodySmall
        )
    }
}
