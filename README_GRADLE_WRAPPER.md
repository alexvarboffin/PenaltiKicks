# Gradle Wrapper Setup

## Commands to Generate Gradle Wrapper

To generate the Gradle wrapper files, run the following command in the project root directory:

```bash
gradle wrapper --gradle-version 8.12.1
```

This will create:
- `gradlew` (Unix shell script)
- `gradlew.bat` (Windows batch file)
- `gradle/wrapper/gradle-wrapper.jar`
- `gradle/wrapper/gradle-wrapper.properties`

## Gradle Wrapper Properties

The `gradle/wrapper/gradle-wrapper.properties` file should contain:

```properties
distributionBase=GRADLE_USER_HOME
distributionPath=wrapper/dists
distributionUrl=https\://services.gradle.org/distributions/gradle-8.12.1-bin.zip
networkTimeout=10000
validateDistributionUrl=true
zipStoreBase=GRADLE_USER_HOME
zipStorePath=wrapper/dists
```

## Notes
- The Gradle version (8.12.1) matches our AGP version compatibility.
- These files should not be modified manually unless necessary.
- The wrapper ensures all developers use the same Gradle version.