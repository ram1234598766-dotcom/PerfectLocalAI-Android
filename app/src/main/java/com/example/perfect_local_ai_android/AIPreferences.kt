package com.example.perfect_local_ai_android

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey

private val Context.dataStore by preferencesDataStore(name = "ai_prefs")

enum class InferenceMode { LOCAL, CLOUD }

class AIPreferences(private val context: Context) {
    companion object {
        val INFERENCE_MODE = stringPreferencesKey("inference_mode")
        val ACTIVE_MODEL_ID = stringPreferencesKey("active_model_id")
        val DOWNLOADED_MODELS = stringSetPreferencesKey("downloaded_models")
        val MEMORY_LIMIT_MB = intPreferencesKey("memory_limit_mb")
    }

    val inferenceMode: Flow<InferenceMode> = context.dataStore.data.map { prefs ->
        InferenceMode.valueOf(prefs[INFERENCE_MODE] ?: InferenceMode.LOCAL.name)
    }

    val activeModelId: Flow<String?> = context.dataStore.data.map { prefs ->
        prefs[ACTIVE_MODEL_ID]
    }

    val downloadedModelIds: Flow<Set<String>> = context.dataStore.data.map { prefs ->
        prefs[DOWNLOADED_MODELS] ?: emptySet()
    }

    val memoryLimitMb: Flow<Int> = context.dataStore.data.map { prefs ->
        prefs[MEMORY_LIMIT_MB] ?: 2048 // Default 2GB
    }

    suspend fun setInferenceMode(mode: InferenceMode) {
        context.dataStore.edit { prefs ->
            prefs[INFERENCE_MODE] = mode.name
        }
    }

    suspend fun setActiveModel(modelId: String?) {
        context.dataStore.edit { prefs ->
            if (modelId == null) prefs.remove(ACTIVE_MODEL_ID)
            else prefs[ACTIVE_MODEL_ID] = modelId
        }
    }

    suspend fun addDownloadedModel(modelId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[DOWNLOADED_MODELS] ?: emptySet()
            prefs[DOWNLOADED_MODELS] = current + modelId
        }
    }

    suspend fun removeDownloadedModel(modelId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[DOWNLOADED_MODELS] ?: emptySet()
            prefs[DOWNLOADED_MODELS] = current - modelId
        }
    }

    suspend fun setMemoryLimit(limitMb: Int) {
        context.dataStore.edit { prefs ->
            prefs[MEMORY_LIMIT_MB] = limitMb
        }
    }
}
