# Dependency Versions

## Resolved Versions

| Dependency | Version | Reason |
| :--- | :--- | :--- |
| **Kotlin** | 2.2.0 | Latest stable version. Good compatibility with AGP 8.12.1. |
| **Android Gradle Plugin (AGP)** | 8.12.1 | Latest stable. Compatible with Kotlin 2.2.0. |
| **Jetpack Compose BOM** | 2025.08.01 | August 2025 release, compatible with Compose 1.9.x. |
| **Media3 / ExoPlayer** | 1.6.1 | Latest stable version for audio playback. |

## Compatibility

### Kotlin & AGP
- Kotlin 2.2.0 is fully compatible with AGP 8.12.1.
- Reference: [Kotlin Compatibility Guide](https://docs.google.com/spreadsheets/d/1z54hsEGF6HhRW28K0i35FQXJYXiiLt4gD7g1d3HDQ5Y/edit#gid=0)

### Compose & Kotlin
- Compose BOM 2025.08.01 is designed for Kotlin 2.2.0.
- Reference: [Compose Compiler Compatibility Map](https://developer.android.com/jetpack/androidx/releases/compose-kotlin)

## Version Resolution Commands

To verify these versions and check for newer ones, you can run:

```bash
# Check for latest Kotlin version
curl -s "https://api.github.com/repos/JetBrains/kotlin/releases/latest" | grep '"tag_name":' | sed -E 's/.*"([^"]+)".*/\1/'

# Check for latest AGP version
curl -s "https://developer.android.com/studio/releases/gradle-plugin" | grep -oP 'com\.android\.tools\.build:gradle:\K[0-9]+\.[0-9]+\.[0-9]+'

# Check for latest Compose BOM
curl -s "https://developer.android.com/jetpack/androidx/releases/compose" | grep -oP 'Compose.*BOM.*\K[0-9]{4}\.[0-9]{2}\.[0-9]{2}'

# Check for latest Media3 version
curl -s "https://developer.android.com/media/implement/playback/media3" | grep -oP 'androidx\.media3:media3.*:[0-9]+\.[0-9]+\.[0-9]+'
```

These versions provide a modern, stable, and performant foundation for the ported Android application.