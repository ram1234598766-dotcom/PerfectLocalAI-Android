package com.example.perfect_local_ai_android

import kotlinx.serialization.Serializable

@Serializable
data class AIModel(
    val id: String,
    val name: String,
    val category: String,
    val sizeMb: Int,
    val description: String,
    val parameters: String,
    val modelUrl: String,
    val status: ModelStatus = ModelStatus.AVAILABLE,
    val isRecommended: Boolean = false
)

enum class ModelStatus {
    AVAILABLE, DOWNLOADING, DOWNLOADED
}

enum class ModelSize(val minParams: Float, val displayName: String) {
    TINY(1.0f, "1-2B"),
    SMALL(2.0f, "2-4B"),
    MEDIUM(4.0f, "4-8B"),
    LARGE(10.0f, "10B+")
}

object ModelLibrary {
    val models = listOf(
        // ═══════════════════════════════════════════════════════════════
        // FEATURED - MORPH-AI CESIUM2 (our own model!)
        // ═══════════════════════════════════════════════════════════════

        AIModel(
            id = "cesium2-v6",
            name = "MORPH-AI Cesium2 v6 ⭐",
            category = "General",
            sizeMb = 1650,
            parameters = "1.5B",
            description = "Our flagship! Reasoning, code & math specialist with dynamic MoE and multi-head CoT. Default for 3GB+ devices.",
            modelUrl = "https://huggingface.co/ram1234598766/Cesium2/resolve/main/cesium2-v6-q8_0.gguf",
            isRecommended = true
        ),

        // ═══════════════════════════════════════════════════════════════
        // TINY MODELS (1B - 2B) - Ultra Fast
        // ═══════════════════════════════════════════════════════════════
        
        AIModel(
            id = "tinyllama-1.1b",
            name = "TinyLlama 1.1B",
            category = "General",
            sizeMb = 640,
            parameters = "1.1B",
            description = "Ultra-fast model for older devices. Perfect for basic chat.",
            modelUrl = "https://huggingface.co/TheBloke/TinyLlama-1.1B-Chat-v1.0-GGUF/resolve/main/tinyllama-1.1b-chat-v1.0.Q4_K_M.gguf"
        ),
        
        AIModel(
            id = "phi-1.5-1.3b",
            name = "Phi-1.5 1.3B",
            category = "Logic",
            sizeMb = 850,
            parameters = "1.3B",
            description = "Microsoft's reasoning model. Great for math and logic.",
            modelUrl = "https://huggingface.co/TheBloke/phi-1_5-GGUF/resolve/main/phi-1_5.Q4_K_M.gguf"
        ),
        
        AIModel(
            id = "gemma-2b-it",
            name = "Gemma 2B Instruct",
            category = "General",
            sizeMb = 1200,
            parameters = "2.0B",
            description = "Google's lightweight model with excellent instruction following.",
            modelUrl = "https://huggingface.co/google/gemma-2b-it-GGUF/resolve/main/gemma-2b-it-q4_k_m.gguf",
            isRecommended = true
        ),
        
        // ═══════════════════════════════════════════════════════════════
        // SMALL MODELS (2B - 4B) - Best Balance ⭐
        // ═══════════════════════════════════════════════════════════════
        
        AIModel(
            id = "phi-2-2.7b",
            name = "Phi-2 2.7B",
            category = "Logic",
            sizeMb = 1600,
            parameters = "2.7B",
            description = "Powerful 2.7B model with exceptional reasoning abilities.",
            modelUrl = "https://huggingface.co/TheBloke/phi-2-GGUF/resolve/main/phi-2.Q4_K_M.gguf"
        ),
        
        AIModel(
            id = "phi-3-mini-3.8b",
            name = "Phi-3 Mini 3.8B ⭐",
            category = "General",
            sizeMb = 2300,
            parameters = "3.8B",
            description = "Best overall model! Excellent for coding, math, and daily use.",
            modelUrl = "https://huggingface.co/microsoft/Phi-3-mini-4k-instruct-gguf/resolve/main/Phi-3-mini-4k-instruct-q4.gguf",
            isRecommended = true
        ),
        
        AIModel(
            id = "gemma-2-2b-it",
            name = "Gemma 2 2B Instruct",
            category = "Creative",
            sizeMb = 1300,
            parameters = "2.0B",
            description = "Latest Gemma model with improved creativity.",
            modelUrl = "https://huggingface.co/google/gemma-2-2b-it-GGUF/resolve/main/gemma-2-2b-it-q4_k_m.gguf"
        ),
        
        AIModel(
            id = "mistral-7b-instruct",
            name = "Mistral 7B Instruct",
            category = "Writing",
            sizeMb = 4100,
            parameters = "7.0B",
            description = "Powerful 7B model for advanced writing tasks.",
            modelUrl = "https://huggingface.co/TheBloke/Mistral-7B-Instruct-v0.2-GGUF/resolve/main/mistral-7b-instruct-v0.2.Q4_K_M.gguf"
        ),
        
        // ═══════════════════════════════════════════════════════════════
        // MEDIUM MODELS (4B - 8B) - High Quality
        // ═══════════════════════════════════════════════════════════════
        
        AIModel(
            id = "llama-3-8b-instruct",
            name = "Llama 3 8B Instruct ⭐",
            category = "General",
            sizeMb = 4700,
            parameters = "8.0B",
            description = "Meta's flagship model. Top-tier performance for high-end devices.",
            modelUrl = "https://huggingface.co/lmstudio-community/Meta-Llama-3-8B-Instruct-GGUF/resolve/main/Meta-Llama-3-8B-Instruct-Q4_K_M.gguf",
            isRecommended = true
        ),
        
        AIModel(
            id = "phi-3-small-3.8b",
            name = "Phi-3 Small 3.8B",
            category = "Analysis",
            sizeMb = 2400,
            parameters = "3.8B",
            description = "Extended 8K context for document analysis.",
            modelUrl = "https://huggingface.co/microsoft/Phi-3-small-8k-instruct-gguf/resolve/main/Phi-3-small-8k-instruct-q4.gguf"
        ),
        
        AIModel(
            id = "gemma-2-4b-it",
            name = "Gemma 2 4B Instruct",
            category = "Creative",
            sizeMb = 2600,
            parameters = "4.0B",
            description = "Google's latest 4B model with excellent creativity.",
            modelUrl = "https://huggingface.co/google/gemma-2-4b-it-GGUF/resolve/main/gemma-2-4b-it-q4_k_m.gguf"
        ),
        
        AIModel(
            id = "qwen-1.5-4b",
            name = "Qwen 1.5 4B",
            category = "Multilingual",
            sizeMb = 2400,
            parameters = "4.0B",
            description = "Excellent multilingual model, especially for Asian languages.",
            modelUrl = "https://huggingface.co/Qwen/Qwen1.5-4B-Chat-GGUF/resolve/main/qwen1.5-4b-chat-q4_k_m.gguf"
        ),
        
        AIModel(
            id = "starling-lm-7b",
            name = "Starling LM 7B",
            category = "General",
            sizeMb = 4200,
            parameters = "7.0B",
            description = "RLHF-optimized for helpfulness and safety.",
            modelUrl = "https://huggingface.co/TheBloke/Starling-LM-7B-alpha-GGUF/resolve/main/starling-lm-7b-alpha.Q4_K_M.gguf"
        ),
        
        AIModel(
            id = "openhermes-2.5-7b",
            name = "OpenHermes 2.5 7B",
            category = "Creative",
            sizeMb = 4100,
            parameters = "7.0B",
            description = "Fine-tuned for engaging conversations and roleplay.",
            modelUrl = "https://huggingface.co/TheBloke/OpenHermes-2.5-Mistral-7B-GGUF/resolve/main/openhermes-2.5-mistral-7b.Q4_K_M.gguf"
        ),
        
        // ═══════════════════════════════════════════════════════════════
        // LARGE MODELS (10B - 12B) - Maximum Quality
        // ═══════════════════════════════════════════════════════════════
        
        AIModel(
            id = "solar-10.7b",
            name = "SOLAR 10.7B",
            category = "Analysis",
            sizeMb = 6200,
            parameters = "10.7B",
            description = "Powerful 10.7B model for complex reasoning (8GB+ RAM).",
            modelUrl = "https://huggingface.co/upstage/SOLAR-10.7B-Instruct-v1.0-GGUF/resolve/main/solar-10.7b-instruct-v1.0.Q4_K_M.gguf"
        ),
        
        AIModel(
            id = "mistral-nemo-12b",
            name = "Mistral NeMo 12B",
            category = "Professional",
            sizeMb = 6800,
            parameters = "12B",
            description = "Professional-grade 12B model (8GB+ RAM required).",
            modelUrl = "https://huggingface.co/mistralai/Mistral-Nemo-Instruct-2407-GGUF/resolve/main/Mistral-Nemo-Instruct-2407-Q4_K_M.gguf"
        )
    )
    
    fun getRecommendedModel(ramGb: Float): AIModel? {
        return when {
            ramGb < 3.0f -> models.find { it.id == "tinyllama-1.1b" }
            else -> models.find { it.id == "cesium2-v6" }
        }
    }
    
    fun getModelsByCategory(category: String): List<AIModel> {
        return models.filter { it.category.equals(category, ignoreCase = true) }
    }
    
    fun getRecommendedModels(): List<AIModel> {
        return models.filter { it.isRecommended }
    }
}