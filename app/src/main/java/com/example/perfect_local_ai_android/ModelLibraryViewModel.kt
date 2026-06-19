package com.example.perfect_local_ai_android

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL

class ModelLibraryViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = AIPreferences(application)
    
    private val _downloadingIds = MutableStateFlow<Set<String>>(emptySet())
    private val _downloadProgress = MutableStateFlow<Map<String, Float>>(emptyMap())
    
    val uiState: StateFlow<ModelLibraryUiState> = combine(
        prefs.downloadedModelIds,
        prefs.activeModelId,
        _downloadingIds,
        prefs.memoryLimitMb
    ) { downloaded, active, downloading, memoryLimit ->
        val models = ModelLibrary.models.map { model ->
            val status = when {
                downloading.contains(model.id) -> ModelStatus.DOWNLOADING
                downloaded.contains(model.id) -> ModelStatus.DOWNLOADED
                else -> ModelStatus.AVAILABLE
            }
            model.copy(status = status)
        }
        ModelLibraryUiState(
            models = models,
            activeModelId = active,
            memoryLimitMb = memoryLimit,
            downloadProgress = _downloadProgress.value
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ModelLibraryUiState()
    )

    fun downloadModel(modelId: String) {
        viewModelScope.launch {
            val model = ModelLibrary.models.find { it.id == modelId }
            if (model == null) {
                Log.e("ModelLibraryViewModel", "Model not found: $modelId")
                return@launch
            }
            
            _downloadingIds.value = _downloadingIds.value + modelId
            _downloadProgress.value = _downloadProgress.value + (modelId to 0f)
            
            try {
                withContext(Dispatchers.IO) {
                    downloadModelFile(model)
                }
                prefs.addDownloadedModel(modelId)
                Log.d("ModelLibraryViewModel", "Model downloaded successfully: $modelId")
            } catch (e: Exception) {
                Log.e("ModelLibraryViewModel", "Download failed: ${e.message}", e)
            } finally {
                _downloadingIds.value = _downloadingIds.value - modelId
                _downloadProgress.value = _downloadProgress.value - modelId
            }
        }
    }

    private suspend fun downloadModelFile(model: AIModel) {
        val modelFile = File(getApplication<Application>().filesDir, "model.gguf")
        
        Log.d("ModelLibraryViewModel", "Downloading ${model.name} to ${modelFile.absolutePath}")
        
        val url = URL(model.modelUrl)
        val connection = url.openConnection() as HttpURLConnection
        connection.requestMethod = "GET"
        connection.connectTimeout = 30000
        connection.readTimeout = 30000
        
        val contentLength = connection.contentLengthLong
        var downloadedBytes = 0L
        
        connection.inputStream.use { input ->
            FileOutputStream(modelFile).use { output ->
                val buffer = ByteArray(8192)
                var bytesRead: Int
                
                while (input.read(buffer).also { bytesRead = it } != -1) {
                    output.write(buffer, 0, bytesRead)
                    downloadedBytes += bytesRead
                    
                    // Update progress
                    val progress = if (contentLength > 0) {
                        (downloadedBytes.toFloat() / contentLength) * 100
                    } else {
                        0f
                    }
                    _downloadProgress.value = _downloadProgress.value + (model.id to progress)
                }
            }
        }
        
        connection.disconnect()
        Log.d("ModelLibraryViewModel", "Download complete: ${modelFile.length()} bytes")
    }

    fun deleteModel(modelId: String) {
        viewModelScope.launch {
            prefs.removeDownloadedModel(modelId)
            if (uiState.value.activeModelId == modelId) {
                prefs.setActiveModel(null)
            }
            
            // Delete the model file
            withContext(Dispatchers.IO) {
                val modelFile = File(getApplication<Application>().filesDir, "model.gguf")
                if (modelFile.exists()) {
                    modelFile.delete()
                    Log.d("ModelLibraryViewModel", "Model file deleted")
                }
            }
        }
    }

    fun selectModel(modelId: String) {
        viewModelScope.launch {
            prefs.setActiveModel(modelId)
            // Trigger engine reload in InferenceViewModel
            // This is handled by the combine flow in InferenceViewModel
        }
    }

    fun updateMemoryLimit(limitMb: Int) {
        viewModelScope.launch {
            prefs.setMemoryLimit(limitMb)
        }
    }
}

data class ModelLibraryUiState(
    val models: List<AIModel> = emptyList(),
    val activeModelId: String? = null,
    val memoryLimitMb: Int = 2048,
    val downloadProgress: Map<String, Float> = emptyMap()
)
