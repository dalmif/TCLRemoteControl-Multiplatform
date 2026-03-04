# TCL Remote

A Kotlin Multiplatform (KMP) app for controlling TCL TVs. Runs on **Android** and **macOS** (desktop).
<img width="412" height="749" alt="Screenshot 2026-03-05 at 00 50 55" src="https://github.com/user-attachments/assets/566b594c-7585-4e8b-9062-6f06467c19bd" />


## Requirements

- JDK 17 or later (JetBrains Runtime recommended for desktop)
- Android Studio or IntelliJ IDEA with Kotlin Multiplatform plugin
- For Android: Android SDK
- For macOS: macOS 10.15 or later

## Project Structure

```
composeApp/
├── src/
│   ├── commonMain/     # Shared code (UI, logic, data)
│   ├── androidMain/    # Android entry point and platform code
│   └── desktopMain/    # macOS/Desktop entry point and platform code
```

## Running on Android

1. Open the project in Android Studio
2. Select the `composeApp` run configuration
3. Choose an emulator or connected device
4. Click Run

Or from the terminal:

```bash
./gradlew :composeApp:installDebug
```

## Running on Mac (Desktop)

1. Open the project in IntelliJ IDEA or Android Studio
2. Select the **composeApp [desktop]** run configuration
3. Click Run

Or from the terminal:

```bash
./gradlew :composeApp:desktopRun
```

### Building a standalone .app (no Gradle needed to run)

You need a **full JDK 17+** that includes `jpackage` (Android Studio’s bundled JBR does not). Install one if needed, then point the build at it.

**1. Install a JDK with jpackage (pick one):**

- **Homebrew:**  
  `brew install openjdk@17`  
  Path is usually: `/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home`

- **Oracle / Adoptium:**  
  Download JDK 17+ from [adoptium.net](https://adoptium.net/) or Oracle and use its `Contents/Home` path.

**2. Use it when building (in the same terminal):**

```bash
# If you use Homebrew OpenJDK 17:
export PACKAGE_JDK=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home

# Or set JAVA_HOME to that path instead
export JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home
```

**3. Build the .app (run from project root on macOS):**

**Option A – .app bundle only (no installer):**
```bash
./gradlew :composeApp:createDistributable
```
The app is at: **`composeApp/build/compose/binaries/main/app/TCL Remote.app`**  
Double‑click it to run (no `desktopRun` needed).

**If the .app closes immediately:** run it from Terminal to see the error, or check the crash log:
- Terminal:  
  `"$(pwd)/composeApp/build/compose/binaries/main/app/TCL Remote.app/Contents/MacOS/TCL Remote"`
- Crash log (if the app wrote one):  
  `~/Library/Logs/TCL Remote/crash.log`

**Option B – .dmg installer:**
```bash
./gradlew :composeApp:packageDmg
```
The `.dmg` is in `composeApp/build/compose/binaries/main/dmg/`. Open it and drag “TCL Remote” to Applications.

## Features

- Connect to TCL TV via IP address
- Volume Up / Down / Mute controls
- Auto-reconnect on connection loss
- Remembers last connected IP
