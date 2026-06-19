package com.example.perfect_local_ai_android

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkInfo
import androidx.work.WorkManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UpdateViewModel : ViewModel() {

    private val _updateState = MutableStateFlow<UpdateUiState>(UpdateUiState.Idle)
    val updateState: StateFlow<UpdateUiState> = _updateState.asStateFlow()

    fun startUpdate(context: Context) {
        val workManager = WorkManager.getInstance(context)
        val updateRequest = OneTimeWorkRequestBuilder<ModelUpdateWorker>()
            .addTag("model_update")
            .build()

        workManager.enqueueUniqueWork(
            "model_update_job",
            ExistingWorkPolicy.REPLACE,
            updateRequest
        )

        viewModelScope.launch {
            workManager.getWorkInfoByIdFlow(updateRequest.id).collect { workInfo ->
                if (workInfo != null) {
                    when (workInfo.state) {
                        WorkInfo.State.RUNNING -> {
                            val progress = workInfo.progress.getInt("progress", 0)
                            val status = workInfo.progress.getString("status") ?: "Running..."
                            _updateState.value = UpdateUiState.Downloading(progress, status)
                        }
                        WorkInfo.State.SUCCEEDED -> {
                            _updateState.value = UpdateUiState.Success
                        }
                        WorkInfo.State.FAILED -> {
                            val error = workInfo.outputData.getString("error") ?: "Unknown error"
                            _updateState.value = UpdateUiState.Error(error)
                        }
                        else -> {}
                    }
                }
            }
        }
    }
}

sealed class UpdateUiState {
    data object Idle : UpdateUiState()
    data class Downloading(val progress: Int, val status: String) : UpdateUiState()
    data object Success : UpdateUiState()
    data class Error(val message: String) : UpdateUiState()
}
