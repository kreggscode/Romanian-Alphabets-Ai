# 🇷🇴 Romanian Alphabets AI

[![Play Store](https://img.shields.io/badge/Download-Play%20Store-green.svg)](https://play.google.com/store/apps/details?id=com.kreggscode.romanianalphabets)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Android](https://img.shields.io/badge/Platform-Android-brightgreen.svg)](https://www.android.com/)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple.svg)](https://kotlinlang.org/)

> **Master the Romanian language with AI-powered learning!** A premium Android application featuring interactive alphabet learning, AI chat assistant, ML-powered scanner, and rich cultural content.

## ✨ Features

### 📚 Interactive Alphabet Learning
- **31 Romanian Letters** with detailed pronunciation guides
- **Audio Hints** for each letter (e.g., "like 'a' in father")
- **Real Examples** with English translations
- **Beautiful Cards** with glassmorphic design
- **Tap to Learn** - Interactive letter details

### 💬 AI Chat Assistant
- **Pollinations AI Integration** (temperature=1.0 for balanced responses)
- **Romanian Language Expert** - Ask anything about Romanian
- **Culture & History** - Learn about traditions, cuisine, famous Romanians
- **Conversation History** - Last 5 messages remembered
- **Offline Fallback** - Helpful messages when offline

### 📸 AI-Powered Scanner
- **Google ML Kit** for instant object detection
- **Romanian Translation** - Scan objects and get Romanian words
- **Real-time Processing** - Fast, on-device detection
- **No Storage** - Images processed locally, not saved

### 🏛️ Romanian Culture
- **History** - 2,000+ years from Dacia to EU membership
- **Cuisine** - Sarmale, Mămăligă, Mici, and more
- **Traditions** - Mărțișor, Easter, Christmas carols
- **Famous Romanians** - Brâncuși, Comăneci, Enescu
- **Language Insights** - Romance language with 77% Latin vocabulary

### 🎨 Premium UI/UX
- **Glassmorphic Design** - Frosted glass effects with blur
- **Floating Navigation Bar** - Truly floating with transparency
- **Edge-to-Edge** - Immersive full-screen experience
- **Animated Gradients** - Spring physics button animations
- **Smooth Transitions** - 400ms slide+fade page animations
- **Dark/Light Mode** - Automatic theme support

## 🚀 Technology Stack

### Core Technologies
- **Kotlin** - Modern Android development
- **Jetpack Compose** - Declarative UI framework
- **Material Design 3** - Latest design system
- **MVVM + Clean Architecture** - Scalable architecture

### AI & ML
- **Pollinations AI** - Text generation (no API key required!)
- **Google ML Kit** - On-device object detection
- **Ktor** - HTTP client for API calls

### Dependencies
- **Hilt/Dagger** - Dependency injection
- **KSP** - Kotlin Symbol Processing (not KAPT!)
- **Navigation Compose** - Type-safe navigation
- **Coroutines & Flow** - Async operations
- **DataStore** - Local data persistence
- **CameraX** - Modern camera API

## 📱 Screenshots

### Home Screen
- Quick actions for learning, scanning, and chatting
- Stats cards showing progress
- Category cards for exploring Romanian culture

### Alphabets Screen
- 3-column grid of all 31 letters
- Tap any letter for detailed pronunciation
- Beautiful gradient backgrounds

### Scanner Screen
- Camera preview with ML Kit integration
- Real-time object detection
- Instant Romanian translations

### Chat Screen
- Clean message bubbles (user vs AI)
- Floating input box with glassmorphic effect
- No navigation bar for better keyboard handling

### Culture Screen
- 5 sections: History, Cuisine, Traditions, Famous Romanians, Language
- Premium cards with gradient icons
- Rich, informative content

## 🎯 Key Highlights

### Romanian Alphabet (31 Letters)
```
A Ă Â B C D E F G H I Î J K L M N O P Q R S Ș T Ț U V W X Y Z
```

**Special Characters:**
- **Ă ă** - like 'u' in "but"
- **Â â / Î î** - like 'u' in "but" (same sound, different usage)
- **Ș ș** - like 'sh' in "ship"
- **Ț ț** - like 'ts' in "cats"

### AI Integration Details
```kotlin
// Pollinations AI Configuration
model: "openai"
temperature: 1.0  // CRITICAL - balanced creativity
max_tokens: 500
system_prompt: "Romanian language and culture expert"
```

### Architecture Pattern
```
presentation/
├── ui/
│   ├── screens/     # 5 main screens
│   ├── components/  # Reusable UI components
│   └── theme/       # Colors, typography
├── viewmodel/       # ViewModels
data/
├── model/           # Data classes
├── remote/          # API services
└── repository/      # Data repositories
di/                  # Dependency injection
```

## 🛠️ Setup & Installation

### Prerequisites
- Android Studio Hedgehog or later
- JDK 17
- Android SDK 34
- Gradle 8.2+

### Clone & Build
```bash
# Clone the repository
git clone https://github.com/kreggscode/Romanian-Alphabets-Ai.git
cd Romanian-Alphabets-Ai

# Open in Android Studio
# File > Open > Select project folder

# Build and run
# Click Run button or Shift+F10
```

### Configuration
No API keys required! The app uses:
- **Pollinations AI** - Free, no authentication needed
- **Google ML Kit** - On-device processing

## 📦 Build Configuration

### Root build.gradle.kts
```kotlin
plugins {
    id("com.android.application") version "8.2.0" apply false
    id("org.jetbrains.kotlin.android") version "1.9.20" apply false
    id("com.google.devtools.ksp") version "1.9.20-1.0.14" apply false
    id("com.google.dagger.hilt.android") version "2.48" apply false
}
```

### App build.gradle.kts
```kotlin
android {
    namespace = "com.kreggscode.romanianalphabets"
    compileSdk = 34
    
    defaultConfig {
        applicationId = "com.kreggscode.romanianalphabets"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
}
```

## 🎨 Design System

### Color Palette
```kotlin
// Romanian Flag Colors
RomanianBlue = #002B7F
RomanianYellow = #FCD116
RomanianRed = #CE1126

// Premium Gradients
Indigo = #6366F1
Purple = #8B5CF6
Pink = #EC4899
Teal = #14B8A6
```

### UI Components
- **GlassmorphicCard** - Frosted glass with blur
- **PremiumCard** - Gradient borders with elevation
- **AnimatedGradientButton** - Spring-animated buttons
- **PulsingIcon** - Breathing animations
- **FloatingNavigationBar** - Transparent glass effect
- **StatCard** - Metric display with icons

## 🌐 Links

- **Play Store:** [Download App](https://play.google.com/store/apps/details?id=com.kreggscode.romanianalphabets)
- **Website:** [Landing Page](https://kreggscode.github.io/Romanian-Alphabets-Ai/)
- **Privacy Policy:** [View Policy](https://kreggscode.github.io/Romanian-Alphabets-Ai/privacy.html)
- **Terms & Conditions:** [View Terms](https://kreggscode.github.io/Romanian-Alphabets-Ai/terms.html)

## 📧 Contact

**Developer:** KreggsCode  
**Email:** kreg9da@gmail.com  
**GitHub:** [@kreggscode](https://github.com/kreggscode)

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- **Pollinations AI** - Free AI text generation
- **Google ML Kit** - On-device machine learning
- **Romanian Language Community** - Cultural content inspiration
- **Material Design** - UI/UX guidelines

## 🚧 Roadmap

- [ ] Text-to-Speech for letter pronunciation
- [ ] Quiz mode for alphabet practice
- [ ] Vocabulary flashcards
- [ ] Progress tracking with achievements
- [ ] Offline AI responses (cached)
- [ ] More cultural content (music, art, literature)
- [ ] Romanian keyboard practice
- [ ] Handwriting recognition for letters

## 💡 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## ⭐ Show Your Support

If you find this project helpful, please give it a ⭐ on GitHub!

---

**Made with ❤️ by KreggsCode**

*Learn Romanian, Embrace Culture, Connect with AI* 🇷🇴
