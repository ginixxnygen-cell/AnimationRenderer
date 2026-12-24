package com.example.animationrenderer.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.animationrenderer.ui.theme.SurfaceElevated
import com.example.animationrenderer.ui.theme.TextSecondary

@Composable
internal fun FeatureCard(
    title: String,
    description: String,
    modifier: Modifier = Modifier,
    eyebrow: String? = null,
    onClick: (() -> Unit)? = null
) {
    val cardModifier = modifier
        .fillMaxWidth()
        .padding(vertical = 5.dp)
    val colors = CardDefaults.cardColors(containerColor = SurfaceElevated)
    if (onClick == null) {
        Card(modifier = cardModifier, shape = RoundedCornerShape(18.dp), colors = colors) {
            FeatureCardContent(title, description, eyebrow)
        }
    } else {
        Card(
            onClick = onClick,
            modifier = cardModifier,
            shape = RoundedCornerShape(18.dp),
            colors = colors
        ) {
            FeatureCardContent(title, description, eyebrow)
        }
    }
}

@Composable
private fun FeatureCardContent(title: String, description: String, eyebrow: String?) {
    Column(
        modifier = Modifier.padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        if (eyebrow != null) {
            Text(
                eyebrow.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Text(title, style = MaterialTheme.typography.titleMedium)
        Text(description, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
    }
}

@Composable
internal fun ScreenIntro(eyebrow: String, title: String, description: String) {
    Column(modifier = Modifier.padding(bottom = 14.dp)) {
        Text(
            eyebrow.uppercase(),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.height(6.dp))
        Text(title, style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(5.dp))
        Text(description, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
    }
}

@Composable
internal fun SettingsRow(title: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(title, style = MaterialTheme.typography.bodyLarge)
        Text(value, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
    }
}
