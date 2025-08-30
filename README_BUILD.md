# Build Instructions

## Prerequisites
- Android Studio Ladybug or newer
- Kotlin 2.2.0
- Android Gradle Plugin 8.12.1
- Java 17 JDK

## Setting Up the Project

1. Clone or download the project files
2. Open Android Studio
3. Select "Open an existing Android Studio project"
4. Navigate to the project root directory and select it

## Generating Gradle Wrapper (If Missing)

If the gradle wrapper files are missing, generate them by running in the project root:

```bash
gradle wrapper --gradle-version 8.12.1
```

This will create:
- `gradlew` (Unix shell script)
- `gradlew.bat` (Windows batch file)
- `gradle/wrapper/gradle-wrapper.jar`
- `gradle/wrapper/gradle-wrapper.properties`

## Building the Project

### Debug Build
```bash
./gradlew assembleDebug
```

### Release Build
```bash
./gradlew assembleRelease
```

## Running the Project

### From Command Line
```bash
./gradlew installDebug
```

### From Android Studio
1. Select "Run" from the menu
2. Choose "Run 'app'"

## Troubleshooting

### Gradle Sync Issues
1. Try "File" → "Sync Project with Gradle Files"
2. If that fails, try "File" → "Invalidate Caches and Restart"

### Missing Assets
1. Ensure all sprite files are in `app/src/main/assets/sprites/`
2. Verify the AssetManager can load them

### Compilation Errors
1. Check that all dependencies are correctly specified in `build.gradle.kts`
2. Ensure Kotlin and AGP versions are compatible

## Project Dependencies

The project uses:
- Kotlin 2.2.0
- Android Gradle Plugin 8.12.1
- Jetpack Compose BOM 2025.08.01
- Media3/ExoPlayer 1.6.1

These versions are verified to be compatible with each other.