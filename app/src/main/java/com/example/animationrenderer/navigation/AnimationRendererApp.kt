package com.example.animationrenderer.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.media3.common.util.UnstableApi
import com.example.animationrenderer.effects.CartoonEffect
import com.example.animationrenderer.processing.EditorUiState
import com.example.animationrenderer.processing.VideoEditorController
import com.example.animationrenderer.ui.screens.AiAssistantScreen
import com.example.animationrenderer.ui.screens.BackgroundRemovalScreen
import com.example.animationrenderer.ui.screens.EffectsLibraryScreen
import com.example.animationrenderer.ui.screens.ExportScreen
import com.example.animationrenderer.ui.screens.HomeScreen
import com.example.animationrenderer.ui.screens.MaskingScreen
import com.example.animationrenderer.ui.screens.ProjectsScreen
import com.example.animationrenderer.ui.screens.SettingsScreen
import com.example.animationrenderer.ui.screens.TrackingScreen
import com.example.animationrenderer.ui.screens.VideoEditorScreen

private val bottomDestinations = listOf(
    AppDestination.HOME,
    AppDestination.EFFECTS,
    AppDestination.EDITOR,
    AppDestination.PROJECTS,
    AppDestination.SETTINGS
)

@OptIn(ExperimentalMaterial3Api::class)
@UnstableApi
@Composable
fun AnimationRendererApp(
    editorController: VideoEditorController,
    onPickVideo: () -> Unit,
    setOnVideoSelected: (((() -> Unit)?) -> Unit)
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val currentDestination = AppDestination.entries.firstOrNull { it.route == currentRoute }
        ?: AppDestination.HOME
    var editorState by remember { mutableStateOf(editorController.state) }

    DisposableEffect(editorController) {
        val listener: (EditorUiState) -> Unit = { editorState = it }
        editorController.onStateChanged = listener
        setOnVideoSelected { navController.navigate(AppDestination.EDITOR.route) }
        onDispose {
            editorController.onStateChanged = null
            setOnVideoSelected(null)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        currentDestination.title,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            )
        },
        bottomBar = {
            NavigationBar {
                bottomDestinations.forEach { destination ->
                    NavigationBarItem(
                        selected = currentRoute == destination.route,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Text(destination.shortLabel, fontWeight = FontWeight.Bold) },
                        label = { Text(destination.title) }
                    )
                }
            }
        }
    ) { contentPadding ->
        NavHost(
            navController = navController,
            startDestination = AppDestination.HOME.route,
            modifier = Modifier.padding(contentPadding)
        ) {
            composable(AppDestination.HOME.route) {
                HomeScreen(onNavigate = { navController.navigate(it.route) })
            }
            composable(AppDestination.EFFECTS.route) {
                EffectsLibraryScreen(
                    selectedPreset = editorState.preset,
                    onSelectPreset = editorController::setPreset,
                    onOpenEditor = { navController.navigate(AppDestination.EDITOR.route) }
                )
            }
            composable(AppDestination.EDITOR.route) {
                VideoEditorScreen(
                    state = editorState,
                    player = editorController.player,
                    onPickVideo = onPickVideo,
                    onOpenEffects = { navController.navigate(AppDestination.EFFECTS.route) },
                    onStrengthChange = editorController::setStrength,
                    onEdgeChange = editorController::setEdge,
                    onLevelsChange = editorController::setLevels,
                    onExport = editorController::startExport
                )
            }
            composable(AppDestination.AI_ASSISTANT.route) { AiAssistantScreen() }
            composable(AppDestination.MASKING.route) { MaskingScreen() }
            composable(AppDestination.TRACKING.route) { TrackingScreen() }
            composable(AppDestination.BACKGROUND_REMOVAL.route) { BackgroundRemovalScreen() }
            composable(AppDestination.EXPORT.route) {
                ExportScreen(onOpenEditor = { navController.navigate(AppDestination.EDITOR.route) })
            }
            composable(AppDestination.PROJECTS.route) { ProjectsScreen() }
            composable(AppDestination.SETTINGS.route) { SettingsScreen() }
        }
    }
}
