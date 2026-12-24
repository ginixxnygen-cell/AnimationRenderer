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
fun AiAssistantScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        ScreenIntro("Planned integration", "AI Assistant", "An offline language-model workspace for editing guidance.")
        FeatureCard(
            title = "No language model is connected",
            description = "This screen is navigation and product foundation only. Offline model runtime, prompts and project actions will be added in a later stage."
        )
        Text(
            "The app does not currently generate AI suggestions or modify edits from text prompts.",
            modifier = Modifier.padding(top = 8.dp),
            style = MaterialTheme.typography.bodySmall
        )
    }
}
