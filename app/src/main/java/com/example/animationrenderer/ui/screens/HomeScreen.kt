package com.example.animationrenderer.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.animationrenderer.navigation.AppDestination
import com.example.animationrenderer.ui.theme.TextSecondary

@Composable
fun HomeScreen(onNavigate: (AppDestination) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Make every frame yours.", style = MaterialTheme.typography.headlineMedium)
        Text(
            "A creative workspace for video effects and transformations.",
            style = MaterialTheme.typography.bodyLarge,
            color = TextSecondary
        )
        Button(
            onClick = { onNavigate(AppDestination.EDITOR) },
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        ) {
            Text("Open video editor")
        }
        ScreenIntro("Workspace", "Explore", "Choose a tool to start creating.")
        AppDestination.entries.filter { it != AppDestination.HOME }.forEach { destination ->
            FeatureCard(
                title = destination.title,
                description = when (destination) {
                    AppDestination.EDITOR -> "Import a clip, preview a GPU look and render a video."
                    AppDestination.EFFECTS -> "Browse the built-in shader looks and choose one."
                    AppDestination.AI_ASSISTANT -> "Offline language-model workspace. Runtime integration is planned."
                    AppDestination.MASKING -> "Masking workspace. Segmentation engine is not connected."
                    AppDestination.TRACKING -> "Tracking workspace. Tracking engine is not connected."
                    AppDestination.BACKGROUND_REMOVAL -> "Background removal workspace. Model is not connected."
                    AppDestination.EXPORT -> "Export workflow and destination information."
                    AppDestination.PROJECTS -> "Project library. Persistent project saving is not available yet."
                    AppDestination.SETTINGS -> "Application information and preferences."
                    AppDestination.HOME -> ""
                },
                eyebrow = if (destination in listOf(
                        AppDestination.AI_ASSISTANT,
                        AppDestination.MASKING,
                        AppDestination.TRACKING,
                        AppDestination.BACKGROUND_REMOVAL
                    )
                ) "Foundation only" else null,
                onClick = { onNavigate(destination) }
            )
        }
    }
}
