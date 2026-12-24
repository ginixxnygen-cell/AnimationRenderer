package com.example.animationrenderer.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ExportScreen(onOpenEditor: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        ScreenIntro("Delivery", "Export", "Render the current clip with its selected built-in GPU look.")
        FeatureCard(
            title = "Media3 Transformer",
            description = "The existing single-clip MP4 export remains available from the Video Editor. Android 10+ exports are copied to Movies/AnimationRenderer."
        )
        Text(
            "Export profiles, queue management and project-level render settings are not part of this foundation stage.",
            modifier = Modifier.padding(vertical = 12.dp),
            style = MaterialTheme.typography.bodySmall
        )
        Button(onClick = onOpenEditor) { Text("Open editor") }
    }
}
