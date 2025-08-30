# Project Structure

The project follows the standard Android project structure:

```
PenaltiKicks/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/codethislab/penaltikicks/
│   │   │   │       ├── ui/
│   │   │   │       │   └── theme/
│   │   │   │       │       ├── Color.kt
│   │   │   │       │       ├── Theme.kt
│   │   │   │       │       └── Type.kt
│   │   │   │       ├── App.kt
│   │   │   │       ├── MainActivity.kt
│   │   │   │       ├── AssetManager.kt
│   │   │   │       └── AssetLoader.kt
│   │   │   ├── res/
│   │   │   │   ├── drawable/
│   │   │   │   ├── mipmap/
│   │   │   │   ├── values/
│   │   │   │   │   ├── colors.xml
│   │   │   │   │   ├── strings.xml
│   │   │   │   │   └── themes.xml
│   │   │   │   └── assets/
│   │   │   │       └── sprites/
│   │   │   └── AndroidManifest.xml
│   │   └── build.gradle.kts
│   └── libs/
├── gradle/
│   └── wrapper/
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
└── settings.gradle.kts
```

## Key Directories and Files

### Root Directory
- `build.gradle.kts` - Project-level build configuration
- `settings.gradle.kts` - Module inclusion settings
- `gradle.properties` - Project-wide Gradle settings
- `gradlew`/`gradlew.bat` - Gradle wrapper scripts

### App Module
- `src/main/java/` - Kotlin source files
- `src/main/res/` - Resources (images, layouts, values)
- `src/main/assets/` - Asset files (sprites, sounds)
- `build.gradle.kts` - Module-level build configuration

### UI Theme
- `ui/theme/Color.kt` - Color definitions
- `ui/theme/Theme.kt` - Theme composition
- `ui/theme/Type.kt` - Typography definitions

### Core Classes
- `App.kt` - Application class
- `MainActivity.kt` - Main activity
- `AssetManager.kt` - Asset loading utilities
- `AssetLoader.kt` - Game-specific asset loading