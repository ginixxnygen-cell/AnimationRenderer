package com.example.animationrenderer.ai

data class AiRequest(
    val prompt: String,
    val projectContext: String? = null
)

data class AiSuggestion(
    val text: String
)

/** Contract for a future on-device language model; no model runtime is provided yet. */
interface OfflineLlmService {
    suspend fun suggest(request: AiRequest): AiSuggestion
}
