package com.example.perfect_local_ai_android

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.ai.client.generativeai.GenerativeModel
import com.google.mediapipe.tasks.genai.llminference.LlmInference
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.io.File

class InferenceViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = AIPreferences(application)
    private val webSearch = WebSearchManager()
    
    private val _uiState = MutableStateFlow<ChatUiState>(ChatUiState.Initial)
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    // Using MediaPipe LlmInference for on-device inference
    private var llmInference: LlmInference? = null
    private var isLocalMockMode = false
    private var currentModelPath: String? = null

    private val modelPath = "/data/local/tmp/model.gguf"

    init {
        initializeEngine()
    }

    private fun initializeEngine() {
        viewModelScope.launch {
            combine(
                prefs.inferenceMode,
                prefs.activeModelId
            ) { mode, activeId ->
                mode to activeId
            }.collect { (mode, activeId) ->
                if (mode == InferenceMode.LOCAL) {
                    initLocal(activeId)
                } else {
                    _uiState.value = ChatUiState.Ready
                }
            }
        }
    }

    private fun externalModelPath(): String? {
        val externalModel = File(modelPath)
        return if (externalModel.exists()) externalModel.absolutePath else null
    }

    private fun initLocal(specificModelId: String? = null) {
        viewModelScope.launch {
            // Clean up existing engine
            try {
                llmInference?.close()
            } catch (e: Exception) {
                Log.w("InferenceViewModel", "Error closing previous engine: ${e.message}")
            }
            llmInference = null
            
            val internalModel = File(getApplication<Application>().filesDir, "model.bin")
            
            val finalPath = when {
                specificModelId != null && internalModel.exists() -> {
                    Log.d("InferenceViewModel", "Loading specific model: $specificModelId from internal storage")
                    internalModel.absolutePath
                }
                internalModel.exists() -> {
                    Log.d("InferenceViewModel", "Loading model from internal storage")
                    internalModel.absolutePath
                }
                externalModelPath() != null -> {
                    Log.d("InferenceViewModel", "Loading model from external path: ${externalModelPath()}")
                    externalModelPath()
                }
                else -> {
                    Log.w("InferenceViewModel", "No model file found. Entering mock mode.")
                    null
                }
            }

            if (finalPath == null) {
                isLocalMockMode = true
                currentModelPath = null
                _uiState.value = ChatUiState.Ready
                return@launch
            }

            try {
                Log.d("InferenceViewModel", "Initializing LlmInference with path: $finalPath")
                val options = LlmInference.LlmInferenceOptions.builder()
                    .setModelPath(finalPath)
                    .setMaxTokens(1024)
                    .setMaxTopK(40)
                    .build()
                llmInference = LlmInference.createFromOptions(getApplication(), options)
                currentModelPath = finalPath
                _uiState.value = ChatUiState.Ready
                isLocalMockMode = false
                Log.d("InferenceViewModel", "Engine initialized successfully")
            } catch (e: Exception) {
                Log.e("InferenceViewModel", "Failed to initialize engine: ${e.message}", e)
                isLocalMockMode = true
                currentModelPath = null
                _uiState.value = ChatUiState.Ready
            }
        }
    }

    fun sendMessage(prompt: String, useLearningAssistant: Boolean = false) {
        _uiState.value = ChatUiState.Loading(prompt)
        
        viewModelScope.launch {
            try {
                var finalPrompt = prompt
                if (useLearningAssistant) {
                    val searchResult = webSearch.searchAndRetrieve(prompt)
                    finalPrompt = "Context: $searchResult\n\nUser Question: $prompt"
                }

                val mode = prefs.inferenceMode.first()
                if (mode == InferenceMode.LOCAL) {
                    processLocal(finalPrompt)
                } else {
                    processCloud(finalPrompt)
                }
            } catch (e: Exception) {
                Log.e("InferenceViewModel", "Inference failed: ${e.message}", e)
                _uiState.value = ChatUiState.Error("Inference failed: ${e.message}")
            }
        }
    }

    private suspend fun processLocal(prompt: String) {
        if (isLocalMockMode) {
            delay(1500)
            val mockResponse = when {
                prompt.contains("code", ignoreCase = true) || prompt.contains("function", ignoreCase = true) -> {
                    "```kotlin\nfun example() {\n    println(\"Mock response - model file not found\")\n}\n```\nNote: No model file was found. Please download a model from the Library tab."
                }
                prompt.contains("help", ignoreCase = true) -> {
                    "I'm in MOCK MODE because no model file was found.\n\nTo enable real AI:\n1. Go to Library tab\n2. Download Phi-3 Mini (3.8B) or TinyLlama (1.1B)\n3. Select the model\n4. Try again!"
                }
                else -> "MOCK MODE: I'm responding without a real AI model. Download a model from the Library to get real AI responses. Recommended: Phi-3 Mini (3.8B) for best results on your Lenovo M11 tablet."
            }
            _uiState.value = ChatUiState.Success(prompt, mockResponse)
            return
        }
        
        try {
            val response = llmInference?.generateResponse(prompt) ?: "Engine not ready"
            _uiState.value = ChatUiState.Success(prompt, response)
        } catch (e: Exception) {
            Log.e("InferenceViewModel", "Generation failed: ${e.message}", e)
            _uiState.value = ChatUiState.Error("Generation failed: ${e.message}")
        }
    }

    private suspend fun processCloud(prompt: String) {
        val apiKey = try {
            val field = Class.forName("${getApplication<Application>().packageName}.BuildConfig").getField("GEMINI_API_KEY")
            field.get(null) as String
        } catch (e: Exception) {
            Log.w("InferenceViewModel", "Cloud API key not found")
            ""
        }

        if (apiKey.isBlank()) {
            _uiState.value = ChatUiState.Error("Cloud API Key missing. Please add GEMINI_API_KEY to local.properties and rebuild.")
            return
        }

        val generativeModel = GenerativeModel(
            modelName = "gemini-1.5-flash",
            apiKey = apiKey
        )
        
        val response = generativeModel.generateContent(prompt)
        _uiState.value = ChatUiState.Success(prompt, response.text ?: "No response from cloud")
    }

    fun setMode(mode: InferenceMode) {
        viewModelScope.launch {
            prefs.setInferenceMode(mode)
        }
    }
    
    fun reloadEngine() {
        viewModelScope.launch {
            Log.d("InferenceViewModel", "Reloading engine...")
            val activeId = prefs.activeModelId.first()
            initLocal(activeId)
        }
    }
}