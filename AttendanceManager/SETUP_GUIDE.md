# Attendance Manager - Development Setup & Testing Guide

## 🚀 Quick Start

### Prerequisites
- **Android Studio**: 2023.1.0 or higher
- **JDK**: 11 or higher  
- **Android SDK**: API 34 (also install API 26 for min support)
- **Gradle**: 8.2.0+ (auto-downloaded)
- **Kotlin**: 1.9.22+ (via Android Studio)

### 1. Project Setup

```bash
# Option A: Using Android Studio
1. File > Open > Select "AttendanceManager" folder
2. Wait for Gradle sync
3. Select Emulator or Device
4. Click Run (Shift + F10)

# Option B: Using terminal
cd AttendanceManager
./gradlew build
./gradlew installDebug    # For connected device
./gradlew connectedAndroidTest  # Run tests
```

### 2. Emulator Setup

```bash
# Create emulator (if needed)
${ANDROID_SDK}/tools/bin/avdmanager create avd -n "Attendance_Demo" -k "system-images;android-34;google_apis;x86_64"

# Start emulator
${ANDROID_SDK}/emulator/emulator -avd Attendance_Demo

# Or use Android Studio's Device Manager (AVD Manager)
```

### 3. Device Testing

```bash
# Enable USB Debugging on your Android phone
# Settings > Developer Options > USB Debugging

# Connect device via USB
adb devices  # Should show your device

# Run app
./gradlew installDebug
```

## 🧪 Testing

### Unit Tests

```bash
# Run all unit tests
./gradlew test

# Run specific test class
./gradlew test --tests "com.example.attendancemanager.viewmodel.*"

# Run with verbose output
./gradlew test --info
```

### Instrumented Tests (UI Tests)

```bash
# Connect device/emulator first
./gradlew connectedAndroidTest

# Specific test instruments
./gradlew connectedCheck -Pandroid.testInstrumentationRunnerArguments=class=com.example.attendancemanager.ui.screens.DashboardScreenTest
```

### Manual Testing Checklist

#### Splash Screen
- [ ] Shows logo and app name with animation
- [ ] Automatically navigates after ~1.2 seconds
- [ ] Animation is smooth (no jank)

#### Dashboard Screen
- [ ] Attendance percentage displays correctly
- [ ] Circle color matches percentage (Green ≥75%, Orange ≥60%, Red <60%)
- [ ] Subject cards show all information
- [ ] Toggle button switches between Summary and Today's Schedule
- [ ] Today's schedule shows correct day's classes

#### Timetable Screen  
- [ ] Day selector tabs appear
- [ ] Current day tab is highlighted
- [ ] Switching tabs updates class list
- [ ] Break periods show "☕ Tea Break"
- [ ] Instructor names display correctly

#### History Screen
- [ ] Records grouped by date
- [ ] Dates are sorted newest first
- [ ] Day headers show attendance count (e.g., "3/5 present")
- [ ] Expand/collapse animation smooth
- [ ] Tap on period opens edit dialog
- [ ] Edit dialog has buttons for Present/Absent/PWC
- [ ] Status updates without reload

#### Profile Screen
- [ ] Student info displays correctly
- [ ] Target attendance slider works (50-100%)
- [ ] Dark mode toggle responsive
- [ ] Reset button exists in danger zone

#### Navigation
- [ ] Bottom navigation shows all 4 tabs
- [ ] Tab highlighting works
- [ ] Preserves state when switching tabs
- [ ] Back button works correctly

#### Dark Mode
- [ ] Toggle in Profile screen
- [ ] Colors adapt to dark theme
- [ ] Text remains readable
- [ ] No broken layouts

### Performance Testing

```bash
# Monitor frame rate
./gradlew connectedCheck --perf

# Check memory leaks (require LeakCanary dependency)
# Add to build.gradle:
# debugImplementation 'com.squareup.leakcanary:leakcanary-android:2.12'
```

## 🎯 Common Development Tasks

### Adding a New Screen

1. **Create ViewModel** (`viewmodel/NewScreenViewModel.kt`)
```kotlin
class NewScreenViewModel : ViewModel() {
    private val _state = MutableStateFlow(initialData)
    val state: StateFlow<...> = _state.asStateFlow()
}
```

2. **Create Screen Composable** (`ui/screens/NewScreen.kt`)
```kotlin
@Composable
fun NewScreen(
    viewModel: NewScreenViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()
    
    Column(...) {
        // UI
    }
}
```

3. **Update Navigation** (`navigation/Navigation.kt`)
```kotlin
sealed class Screen(...) {
    object NewScreen : Screen("new_screen", "Screen", Icons.Default.Something)
}
```

4. **Update MainActivity** (`MainActivity.kt`)
```kotlin
composable(Screen.NewScreen.route) {
    NewScreen()
}
```

### Adding a New Component

1. **Create Component** (`ui/components/NewComponent.kt`)
```kotlin
@Composable
fun NewComponent(
    modifier: Modifier = Modifier,
    // parameters...
) {
    Box(modifier = modifier) {
        // UI
    }
}
```

2. **Use in Screen**
```kotlin
NewComponent(
    modifier = Modifier.fillMaxWidth(),
    // props...
)
```

### Updating Colors/Theme

1. **Edit Color.kt** - Add new color
```kotlin
val NewColor = Color(0xFF123456)
```

2. **Edit Theme.kt** - Apply to colorScheme
```kotlin
colorScheme = lightColorScheme(
    newProperty = NewColor
)
```

3. **Use in Components**
```kotlin
backgroundColor = MaterialTheme.colorScheme.newProperty
```

## 🔍 Debugging

### Enable Verbose Logging

```bash
# In build.gradle.kts
android {
    ...
    buildTypes {
        debug {
            testOptions.unitTests.all {
                jvmArgs('-XX:+IgnoreUnrecognizedVMOptions', '-XX:+UseG1GC')
                testLogging {
                    events "passed", "skipped", "failed"
                    exceptionFormat "full"
                }
            }
        }
    }
}
```

### Breakpoint Debugging

```
1. Set breakpoint: Click line number (red dot appears)
2. Run in Debug: Shift + F9 (or Run > Debug)
3. App pauses at breakpoint
4. Use Debug panel to:
   - Step over (F10)
   - Step into (F11)
   - Step out (Shift + F11)
   - Continue (F9)
5. Inspect variables in Variables panel
```

### Log Debugging

```kotlin
// Add logging
Log.d("TestTag", "Message: $value")
Log.e("Error", "Exception: ${exception.message}")

// View logs
./gradlew logcat
# or use Android Studio Logcat tab
```

### Hot Reload / Compose Preview

```
1. Edit a Composable
2. Android Studio shows Compose Preview (right side)
3. Click "Refresh" or Cmd+R
4. Changes appear instantly
```

## 🐛 Troubleshooting

### Build Issues

**Error: "Gradle version compatibility"**
```bash
# Solution: Update wrapper
./gradlew wrapper --gradle-version 8.2.0
```

**Error: "Module not found"**
```bash
# Solution: Sync project
./gradlew clean build
```

**Error: "Kotlin compiler"**
```bash
# Solution: Clear cache
rm -rf ~/.gradle/caches
./gradlew build
```

### Runtime Issues

**Crash: "ClassNotFoundException"**
- Check imports in file
- Rebuild project
- Invalidate cache: File > Invalidate Caches

**Composable not updating**
- Ensure using `collectAsState()`
- Check StateFlow isn't shared across ViewModels
- Verify @Composable function is recomposing

**Performance lag**
- Profile with Profiler: Run > Profile
- Check for Compose recompositions
- Use Modifier.fillMaxWidth() instead of hardcoded sizes

### Emulator Issues

**Emulator won't start**
```bash
# Clear data and restart
./gradlew clean
${ANDROID_SDK}/emulator/emulator -avd -wipe-data -no-audio
```

**App crashes on launch**
- Check minSdk (must be 26+)
- Verify permissions in AndroidManifest.xml
- Check logcat for exact error

## 📊 Build Variants

```bash
# Debug build (dev, full logging)
./gradlew assembleDebug

# Release build (production-like)
./gradlew assembleRelease

# Build specific variant
./gradlew assembleProdDebug
```

## 📈 Code Quality

### Static Analysis

```bash
# Check with lint
./gradlew lint

# Run formatting
./gradlew spotlessApply

# Generate coverage report (if set up)
./gradlew jacocoTestReport
```

### Code Review Checklist

- [ ] Code follows Kotlin style guide
- [ ] No hardcoded strings (use res/values/strings.xml)
- [ ] All Composables are reusable
- [ ] No memory leaks
- [ ] Tests pass (unit + instrumented)
- [ ] Dark mode tested
- [ ] Different screen sizes tested
- [ ] No crashes in Logcat

## 🚀 Deployment

### Generate Release APK

```bash
# Create keystore (first time only)
keytool -genkey -v -keystore ~/release.keystore -keyalg RSA -keysize 2048 -validity 10000 -alias attendance_key

# Sign APK
./gradlew assembleRelease

# APK location: app/build/outputs/apk/release/app-release.apk
```

### Upload to Play Store

1. Create Play Store account and app
2. Complete store listing
3. Generate release APK (see above)
4. Upload APK to internal testing
5. Test thoroughly
6. Promote to beta/production

## 📚 Learning Resources

- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Material 3](https://m3.material.io)
- [Android Architecture Components](https://developer.android.com/guide/components/activities)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
- [ViewModel & StateFlow](https://developer.android.com/guide/fragments/viewmodel)

---

**Happy Coding!** 🎉
