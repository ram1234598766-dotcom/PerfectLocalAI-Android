package com.example.perfect_local_ai_android

import kotlinx.serialization.Serializable
import androidx.navigation3.runtime.NavKey

@Serializable
sealed interface NavRoute : NavKey {
    @Serializable
    data object Home : NavRoute
    
    @Serializable
    data object Chat : NavRoute
    
    @Serializable
    data object Settings : NavRoute
    
    @Serializable
    data object Updates : NavRoute
}
