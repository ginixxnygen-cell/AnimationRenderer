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
fun ProjectsScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        ScreenIntro("Library", "Projects", "A home for editable timelines and saved looks.")
        FeatureCard(
            title = "Project persistence is not implemented",
            description = "The current renderer edits a selected video in memory and exports a finished file. It does not yet save project files or timelines."
        )
        Text(
            "Project data models and local storage will be introduced in a later migration stage.",
            modifier = Modifier.padding(top = 8.dp),
            style = MaterialTheme.typography.bodySmall
        )
    }
}
