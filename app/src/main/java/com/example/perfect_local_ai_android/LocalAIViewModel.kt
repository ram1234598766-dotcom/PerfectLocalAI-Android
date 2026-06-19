package com.example.perfect_local_ai_android

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.mediapipe.tasks.genai.llminference.LlmInference
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File

class LocalAIViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<ChatUiState>(ChatUiState.Initial)
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    private var llmInference: LlmInference? = null
    
    // Default path for the model
    private var modelPath = "/data/local/tmp/gemma-2b-it-gpu.bin"

    private var isMockMode = false

    fun initialize(context: Context) {
        if (llmInference != null || isMockMode) return

        viewModelScope.launch {
            val internalModel = File(context.filesDir, "model.bin")
            val externalModel = File(modelPath)
            
            val finalPath = when {
                internalModel.exists() -> internalModel.absolutePath
                externalModel.exists() -> externalModel.absolutePath
                else -> null
            }

            if (finalPath == null) {
                // If model is missing, we enter MOCK MODE for demonstration purposes
                isMockMode = true
                _uiState.value = ChatUiState.Ready
                return@launch
            }

            try {
                val options = LlmInference.LlmInferenceOptions.builder()
                    .setModelPath(finalPath)
                    .setMaxTokens(1024)
                    .setMaxTopK(40)
                    .build()

                llmInference = LlmInference.createFromOptions(context, options)
                _uiState.value = ChatUiState.Ready
            } catch (e: Exception) {
                _uiState.value = ChatUiState.Error("Failed to initialize engine: ${e.message}")
            }
        }
    }

    fun sendMessage(prompt: String) {
        if (isMockMode) {
            simulateMockResponse(prompt)
            return
        }

        val currentLlm = llmInference
        if (currentLlm == null) {
            _uiState.value = ChatUiState.Error("Engine not initialized")
            return
        }

        _uiState.value = ChatUiState.Loading(prompt)

        viewModelScope.launch {
            try {
                // For "Autonomous Coding", we can add a system prompt or context
                val finalPrompt = "System: You are an autonomous coding assistant for Android.\nUser: $prompt"
                
                val response = currentLlm.generateResponse(finalPrompt)
                _uiState.value = ChatUiState.Success(prompt, response)
            } catch (e: Exception) {
                _uiState.value = ChatUiState.Error("Inference failed: ${e.message}")
            }
        }
    }

    private fun simulateMockResponse(prompt: String) {
        _uiState.value = ChatUiState.Loading(prompt)
        viewModelScope.launch {
            delay(2000) // Simulate processing time
            val response = when {
                prompt.contains("code", ignoreCase = true) || prompt.contains("function", ignoreCase = true) -> {
                    "```kotlin\nfun perfectLocalAI() {\n    println(\"This is a local AI generated function!\")\n}\n```\nI can help you with more code snippets or explanations."
                }
                else -> "I am your local AI assistant. (MOCK MODE: Model file missing at $modelPath). How can I help you with coding today?"
            }
            _uiState.value = ChatUiState.Success(prompt, response)
        }
    }
}

sealed class ChatUiState {
    data object Initial : ChatUiState()
    data object Ready : ChatUiState()
    data class Loading(val prompt: String) : ChatUiState()
    data class Success(val prompt: String, val response: String) : ChatUiState()
    data class Error(val message: String) : ChatUiState()
}
