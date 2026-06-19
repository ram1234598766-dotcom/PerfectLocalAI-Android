package com.example.perfect_local_ai_android

import android.app.ActivityManager
import android.content.Context
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi

data class DeviceInfo(
    val manufacturer: String,
    val model: String,
    val androidVersion: String,
    val ramGb: Float,
    val isLowRamDevice: Boolean,
    val recommendedModelId: String
)

object DeviceDetector {
    
    fun getDeviceInfo(context: android.content.Context): DeviceInfo {
        val manufacturer = Build.MANUFACTURER
        val model = Build.MODEL
        val androidVersion = Build.VERSION.RELEASE
        val ramMb = getTotalRam(context)
        val ramGb = ramMb / 1024f
        val isLowRam = ramGb < 4.0f
        
        // Recommend model based on RAM and device type
        val recommendedModel = when {
            ramGb < 3.0f -> "tinyllama-1.1b"
            ramGb < 5.0f -> "phi-3-mini-3.8b"
            else -> "phi-3-mini-3.8b"
        }
        
        Log.d("DeviceDetector", "Device: $manufacturer $model, Android: $androidVersion, RAM: ${ramGb}GB")
        
        return DeviceInfo(
            manufacturer = manufacturer,
            model = model,
            androidVersion = androidVersion,
            ramGb = ramGb,
            isLowRamDevice = isLowRam,
            recommendedModelId = recommendedModel
        )
    }
    
    private fun getTotalRam(context: android.content.Context): Int {
        return try {
            val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
            val memInfo = ActivityManager.MemoryInfo()
            activityManager.getMemoryInfo(memInfo)
            // totalMem is in bytes, convert to MB
            (memInfo.totalMem / 1024 / 1024).toInt()
        } catch (e: Exception) {
            Log.e("DeviceDetector", "Error getting RAM info: ${e.message}")
            4096 // Default to 4GB if we can't determine
        }
    }
    
    fun isSamsungDevice(): Boolean {
        return Build.MANUFACTURER.equals("samsung", ignoreCase = true)
    }
    
    fun isTablet(context: android.content.Context): Boolean {
        return context.resources.configuration.screenLayout and android.content.res.Configuration.SCREENLAYOUT_SIZE_MASK >=
                android.content.res.Configuration.SCREENLAYOUT_SIZE_LARGE
    }
    
    @RequiresApi(Build.VERSION_CODES.N)
    fun isLowRamDevice(context: android.content.Context): Boolean {
        val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        return activityManager.isLowRamDevice
    }
}