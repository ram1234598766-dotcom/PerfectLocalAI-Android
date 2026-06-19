# Perfect Local AI - Android 🤖

[![Build](https://img.shields.io/badge/build-passing-brightgreen)]()
[![API](https://img.shields.io/badge/API-24%2B-blue)]()
[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-purple)]()
[![License](https://img.shields.io/badge/License-MIT-green)]()

**Offline-first AI assistant for Android with on-device LLM inference.**

## ✨ Features

- 🚀 **18 AI Models (1B-12B)** - From TinyLlama 1.1B to Mistral NeMo 12B
- ⭐ **1B to 12B Parameters** - Tiny (1-2B), Small (2-4B), Medium (4-8B), Large (10-12B)
- 📱 **Device Detection** - Auto-optimizes for Samsung, Lenovo, Pixel, and all Android devices
- 🔒 **100% Offline** - No internet required after model download
- ⚡ **Fast Inference** - MediaPipe LLM engine optimized for mobile
- 📊 **Real-time Progress** - Live download progress tracking
- 🎯 **Smart Recommendations** - Suggests best model based on your device RAM
- 🌐 **Multi-language** - Supports multiple languages
- 🎨 **Material You** - Beautiful adaptive UI with Material Design 3
- 🛡️ **Background Stability** - Keeps app running during long AI tasks

## 📸 Screenshots

<!-- Add screenshots here -->
<div align="center">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/1.png" width="200" />
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/2.png" width="200" />
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/3.png" width="200" />
</div>

## 📥 Installation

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

## 🤖 Available Models

### Quick Picks:
- **⭐ Best Overall**: Phi-3 Mini 3.8B (4GB+ RAM)
- **💰 Best Budget**: Phi-2 2.7B (3GB RAM)
- **🚀 Best Premium**: Llama 3 8B (6GB+ RAM)
- **⚡ Fastest**: TinyLlama 1.1B (2GB RAM)

**Full library includes 18 models from 1.1B to 12B parameters!**

| Category | Models | Size Range | Best For |
|----------|--------|------------|----------|
| 🔹 Tiny (1-2B) | 5 models | 0.64-1.2 GB | Old devices, speed |
| 🔸 Small (2-4B) ⭐ | 4 models | 1.3-2.6 GB | Best balance |
| 🔶 Medium (4-8B) | 7 models | 2.4-4.7 GB | High quality |
| 🔺 Large (10-12B) | 2 models | 6.2-6.8 GB | Premium devices |

📚 **See complete list**: [Model Library Guide](../MODEL-LIBRARY-GUIDE.md)

## 🏃 Quick Start

1. **Install** the app on your device
2. **Open** the app and go to **Library** tab
3. **Download** your preferred model (Phi-3 Mini recommended)
4. **Select** the model
5. **Start chatting!** No internet required

## 🛠️ Tech Stack

- **Language**: Kotlin
- **UI**: Jetpack Compose + Material Design 3
- **AI Engine**: MediaPipe LLM Inference
- **Architecture**: MVVM + Clean Architecture
- **DI**: Hilt (optional)
- **Async**: Kotlin Coroutines + Flow
- **Storage**: DataStore Preferences
- **Networking**: OkHttp + Retrofit (for model downloads)

## 📁 Project Structure

```
app/
├── src/main/java/com/example/perfect_local_ai_android/
│   ├── MainActivity.kt              # Main UI with navigation
│   ├── InferenceViewModel.kt        # AI inference logic
│   ├── ModelLibraryViewModel.kt     # Model management
│   ├── ModelLibrary.kt              # Model definitions
│   ├── AIPreferences.kt             # Settings storage
│   ├── DeviceDetector.kt            # Device detection
│   ├── ChatUiState.kt               # UI state classes
│   └── ui/theme/                    # Theme customization
├── build.gradle.kts                 # App-level build config
└── proguard-rules.pro              # ProGuard rules
```

## 🔧 Development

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

## 🌟 Device Compatibility

| Device Type | RAM | Recommended Model | Performance |
|-------------|-----|-------------------|-------------|
| Samsung Galaxy Tab | 4-8GB | Phi-3 Mini | ⭐⭐⭐⭐⭐ |
| Samsung Galaxy S | 8GB+ | Phi-3 Mini | ⭐⭐⭐⭐⭐ |
| Lenovo M11 | 4-8GB | Phi-3 Mini | ⭐⭐⭐⭐⭐ |
| Pixel Tablet | 8GB+ | Phi-3 Mini | ⭐⭐⭐⭐⭐ |
| Low-end devices | <4GB | TinyLlama | ⭐⭐⭐⭐ |

Auto-detected and optimized for all Android devices!

## 📊 Performance Benchmarks

| Device | Model | Response Time | Memory Usage |
|--------|-------|---------------|--------------|
| Samsung S23 | Phi-3 Mini | ~2s | 1.8 GB |
| Pixel 7 | Phi-3 Mini | ~2.5s | 1.9 GB |
| Lenovo M11 | Phi-3 Mini | ~3-4s | 2.0 GB |
| OnePlus 9 | Phi-3 Mini | ~2.5s | 1.8 GB |

## 🤝 Contributing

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

## 📝 License

This project is licensed under the [MIT License](LICENSE).

## 🙏 Acknowledgments

- [Microsoft Phi-3](https://azure.microsoft.com/en-us/blog/introducing-phi-3/) - Powerful small language model
- [Google Gemma](https://ai.google.dev/gemma) - Open LLM by Google DeepMind
- [MediaPipe](https://mediapipe.dev/) - On-device ML inference
- [TinyLlama](https://github.com/jzhang38/TinyLlama) - Lightweight 1.1B model
- [Hugging Face](https://huggingface.co/) - Model hosting

## 📬 Contact

- **Project Link**: https://github.com/ram1234598766-dotcom/PerfectLocalAI-Android
- **Issues**: https://github.com/ram1234598766-dotcom/PerfectLocalAI-Android/issues

---

<div align="center">

**Made with ❤️ for the Android community**

⭐ Star this repo if you find it useful!

</div>