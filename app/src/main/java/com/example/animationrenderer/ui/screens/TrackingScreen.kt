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
fun TrackingScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        ScreenIntro("Planned integration", "Tracking Workspace", "A future workspace for following subjects through a clip.")
        FeatureCard(
            title = "Tracking engine not connected",
            description = "No computer-vision tracker, motion data model or tracking-to-mask pipeline is integrated yet."
        )
        Text(
            "The screen is a navigation foundation and does not analyze video.",
            modifier = Modifier.padding(top = 8.dp),
            style = MaterialTheme.typography.bodySmall
        )
    }
}
