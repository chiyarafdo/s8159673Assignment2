# s8159673Assignment2

This Android application features login, dashboard and details screens. It follows a clean architecture pattern with a remote API.

## Prerequisites
* Android Studio
* JDK 17
* Android SDK 36

## Key Dependencies
* **Retrofit & OkHttp:** Handles networking and API requests.
* **Hilt:** Manages dependency injection.
* **Jetpack Lifecycle:** Includes ViewModel and LiveData for state management.
* **Data Binding:** Simplifies UI updates and interaction.
* **Material Design:** Provides modern UI components.

## Build Instructions
1. Open the project in Android Studio.
2. Allow Gradle to sync dependencies.
3. Select **Build > Make Project** or run `./gradlew assembleDebug` in the terminal.

## Run Instructions
1. Connect an Android device or start an emulator.
2. Select the **app** module in the run configurations.
3. Click **Run** or run `./gradlew installDebug` to install and launch the application.

## Running Tests
### Unit Tests
Execute local unit tests with the following command:
```bash
./gradlew test
```

### Instrumented Tests
Execute instrumented tests on a device or emulator with:
```bash
./gradlew connectedAndroidTest
```
