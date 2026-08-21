# Perfect Local AI - Android ðŸ¤–

[![Build](https://img.shields.io/badge/build-passing-brightgreen)]()
[![API](https://img.shields.io/badge/API-24%2B-blue)]()
[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-purple)]()
[![License](https://img.shields.io/badge/License-MIT-green)]()

**Offline-first AI assistant for Android with on-device LLM inference.**


## ⭐ Featured Model: MORPH-AI Cesium2 v6

This app now ships with **[MORPH-AI Cesium2 v6](https://huggingface.co/ram1234598766/Cesium2)** as the default recommended model (3GB+ RAM devices) — our own fine-tuned Qwen2.5-1.5B reasoning/code specialist with dynamic MoE and multi-head chain-of-thought.

| | |
|---|---|
| Download size | 1.65 GB (q8_0 GGUF) |
| Context | 32K |
| Strengths | Step-by-step reasoning, code, math |
| Also runs via | [Ollama](https://ollama.com/ram1234598766/Cesium2) · [VS Code extension](https://open-vsx.org/extension/ram1234598766/morph-ai-cesium2) |


## âœ¨ Features

- ðŸš€ **18 AI Models (1B-12B)** - From TinyLlama 1.1B to Mistral NeMo 12B
- â­ **1B to 12B Parameters** - Tiny (1-2B), Small (2-4B), Medium (4-8B), Large (10-12B)
- ðŸ“± **Device Detection** - Auto-optimizes for Samsung, Lenovo, Pixel, and all Android devices
- ðŸ”’ **100% Offline** - No internet required after model download
- âš¡ **Fast Inference** - MediaPipe LLM engine optimized for mobile
- ðŸ“Š **Real-time Progress** - Live download progress tracking
- ðŸŽ¯ **Smart Recommendations** - Suggests best model based on your device RAM
- ðŸŒ **Multi-language** - Supports multiple languages
- ðŸŽ¨ **Material You** - Beautiful adaptive UI with Material Design 3
- ðŸ›¡ï¸ **Background Stability** - Keeps app running during long AI tasks

## ðŸ“¸ Screenshots

<!-- Add screenshots here -->
<div align="center">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/1.png" width="200" />
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/2.png" width="200" />
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/3.png" width="200" />
</div>

## ðŸ“¥ Installation

### Option 1: Download Release APK
1. Go to [Releases](https://github.com/ram1234598766-dotcom/PerfectLocalAI-Android/releases)
2. Download latest `app-release.apk`
3. Install on your Android device (enable "Unknown Sources" if needed)

### Option 2: Build from Source
```bash
git clone https://github.com/ram1234598766-dotcom/PerfectLocalAI-Android.git
cd PerfectLocalAI-Android
./gradlew assembleRelease
```
APK will be in: `app/build/outputs/apk/release/app-release.apk`

## ðŸ¤– Available Models

### Quick Picks:
- **â­ Best Overall**: Phi-3 Mini 3.8B (4GB+ RAM)
- **ðŸ’° Best Budget**: Phi-2 2.7B (3GB RAM)
- **ðŸš€ Best Premium**: Llama 3 8B (6GB+ RAM)
- **âš¡ Fastest**: TinyLlama 1.1B (2GB RAM)

**Full library includes 18 models from 1.1B to 12B parameters!**

| Category | Models | Size Range | Best For |
|----------|--------|------------|----------|
| ðŸ”¹ Tiny (1-2B) | 5 models | 0.64-1.2 GB | Old devices, speed |
| ðŸ”¸ Small (2-4B) â­ | 4 models | 1.3-2.6 GB | Best balance |
| ðŸ”¶ Medium (4-8B) | 7 models | 2.4-4.7 GB | High quality |
| ðŸ”º Large (10-12B) | 2 models | 6.2-6.8 GB | Premium devices |

ðŸ“š **See complete list**: [Model Library Guide](../MODEL-LIBRARY-GUIDE.md)

## ðŸƒ Quick Start

1. **Install** the app on your device
2. **Open** the app and go to **Library** tab
3. **Download** your preferred model (Phi-3 Mini recommended)
4. **Select** the model
5. **Start chatting!** No internet required

## ðŸ› ï¸ Tech Stack

- **Language**: Kotlin
- **UI**: Jetpack Compose + Material Design 3
- **AI Engine**: MediaPipe LLM Inference
- **Architecture**: MVVM + Clean Architecture
- **DI**: Hilt (optional)
- **Async**: Kotlin Coroutines + Flow
- **Storage**: DataStore Preferences
- **Networking**: OkHttp + Retrofit (for model downloads)

## ðŸ“ Project Structure

```
app/
â”œâ”€â”€ src/main/java/com/example/perfect_local_ai_android/
â”‚   â”œâ”€â”€ MainActivity.kt              # Main UI with navigation
â”‚   â”œâ”€â”€ InferenceViewModel.kt        # AI inference logic
â”‚   â”œâ”€â”€ ModelLibraryViewModel.kt     # Model management
â”‚   â”œâ”€â”€ ModelLibrary.kt              # Model definitions
â”‚   â”œâ”€â”€ AIPreferences.kt             # Settings storage
â”‚   â”œâ”€â”€ DeviceDetector.kt            # Device detection
â”‚   â”œâ”€â”€ ChatUiState.kt               # UI state classes
â”‚   â””â”€â”€ ui/theme/                    # Theme customization
â”œâ”€â”€ build.gradle.kts                 # App-level build config
â””â”€â”€ proguard-rules.pro              # ProGuard rules
```

## ðŸ”§ Development

### Prerequisites
- Android Studio Hedgehog or newer
- JDK 17+
- Android SDK 37

### Build Commands
```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Run tests
./gradlew test

# Generate APK report
./gradlew assembleRelease --build-cache
```

### Configuration
Add your Gemini API key (optional, for cloud mode):
```properties
# local.properties
GEMINI_API_KEY=your_key_here
```

## ðŸŒŸ Device Compatibility

| Device Type | RAM | Recommended Model | Performance |
|-------------|-----|-------------------|-------------|
| Samsung Galaxy Tab | 4-8GB | Phi-3 Mini | â­â­â­â­â­ |
| Samsung Galaxy S | 8GB+ | Phi-3 Mini | â­â­â­â­â­ |
| Lenovo M11 | 4-8GB | Phi-3 Mini | â­â­â­â­â­ |
| Pixel Tablet | 8GB+ | Phi-3 Mini | â­â­â­â­â­ |
| Low-end devices | <4GB | TinyLlama | â­â­â­â­ |

Auto-detected and optimized for all Android devices!

## ðŸ“Š Performance Benchmarks

| Device | Model | Response Time | Memory Usage |
|--------|-------|---------------|--------------|
| Samsung S23 | Phi-3 Mini | ~2s | 1.8 GB |
| Pixel 7 | Phi-3 Mini | ~2.5s | 1.9 GB |
| Lenovo M11 | Phi-3 Mini | ~3-4s | 2.0 GB |
| OnePlus 9 | Phi-3 Mini | ~2.5s | 1.8 GB |

## ðŸ¤ Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

### Code Style
- Follow [Kotlin coding conventions](https://kotlinlang.org/docs/coding-conventions.html)
- Use meaningful variable and function names
- Add comments for complex logic
- Write tests for new features

## ðŸ“ License

This project is licensed under the [MIT License](LICENSE).

## ðŸ™ Acknowledgments

- [Microsoft Phi-3](https://azure.microsoft.com/en-us/blog/introducing-phi-3/) - Powerful small language model
- [Google Gemma](https://ai.google.dev/gemma) - Open LLM by Google DeepMind
- [MediaPipe](https://mediapipe.dev/) - On-device ML inference
- [TinyLlama](https://github.com/jzhang38/TinyLlama) - Lightweight 1.1B model
- [Hugging Face](https://huggingface.co/) - Model hosting

## ðŸ“¬ Contact

- **Project Link**: https://github.com/ram1234598766-dotcom/PerfectLocalAI-Android
- **Issues**: https://github.com/ram1234598766-dotcom/PerfectLocalAI-Android/issues

---

<div align="center">

**Made with â¤ï¸ for the Android community**

â­ Star this repo if you find it useful!

</div>
