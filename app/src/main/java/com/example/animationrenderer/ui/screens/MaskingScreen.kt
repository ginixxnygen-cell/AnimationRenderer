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
fun MaskingScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        ScreenIntro("Planned integration", "Masking Workspace", "A dedicated space for selective effect application.")
        FeatureCard(
            title = "Masking engine not connected",
            description = "No segmentation model, brush engine or mask renderer is integrated yet. Existing video effects remain global to the clip."
        )
        Text(
            "The screen is a navigation foundation, not a working masking tool.",
            modifier = Modifier.padding(top = 8.dp),
            style = MaterialTheme.typography.bodySmall
        )
    }
}
