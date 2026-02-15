# Attendance Manager - Architecture Document

## 🏗️ Architecture Overview

This project follows **Clean Architecture** principles combined with **MVVM (Model-View-ViewModel)** pattern, optimized for Jetpack Compose.

```
┌─────────────────────────────────────────────────────────────┐
│                     UI Layer (Compose)                      │
│  Screens, Components, Theme, Navigation                     │
├─────────────────────────────────────────────────────────────┤
│                   ViewModel Layer (State)                   │
│  AppViewModel, DashboardViewModel, etc.                     │
├─────────────────────────────────────────────────────────────┤
│                    Data Layer (Logic)                       │
│  Models, DummyDataProvider, Utils                           │
└─────────────────────────────────────────────────────────────┘
```

## 📦 Layer Breakdown

### 1. Data Layer (`data/`)
**Responsibility**: Data models and business logic

#### Files:
- **Models.kt**
  - `Subject` - Represents a course
  - `TimeSlot` - Represents a class period
  - `AttendanceRecord` - Marks attendance for a period
  - `AttendanceStatus` - Enum for PRESENT/ABSENT/PWC/NOT_MARKED
  - `Timetable` - Complete weekly schedule
  - `StudentProfile` - Student info
  - `AttendanceSummary` - Dashboard stats
  - `SubjectAttendance` - Per-subject breakdown

- **DummyDataProvider.kt**
  - Generates realistic mock data
  - Creates 30-day attendance history
  - Generates weekly timetable
  - Calculates attendance percentages
  - **No dependencies on UI or ViewModels**

### 2. ViewModel Layer (`viewmodel/`)
**Responsibility**: State management and business logic orchestration

#### Architecture Pattern:
```
User Action → ViewModel → State Update → UI Recomposition
```

#### Files:

**AppViewModel.kt**
- Manages global app state (Splash → Setup → MainApp)
- Handles first-time user detection
- Manages system notifications

State:
- `_appState: StateFlow<AppState>` - Current app screen
- `_isFirstTimeUser: StateFlow<Boolean>` - User status
- `_showNotification: StateFlow<PeriodNotification?>` - Active notification

**DashboardViewModel.kt**
- Loads attendance summary
- Manages view toggle (Summary ↔ Today)
- Updates attendance records silently

State:
- `_attendanceSummary: StateFlow<AttendanceSummary?>`
- `_showTodayTimetable: StateFlow<Boolean>`
- `_todayTimetable: StateFlow<List<TimeSlot>>`

**TimetableViewModel.kt**
- Manages timetable display
- Handles day selection

State:
- `_timetable: StateFlow<Timetable?>`
- `_selectedDay: StateFlow<String>`

**HistoryViewModel.kt**
- Loads attendance history
- Manages expanded days
- Handles inline editing of records
- Silent saves (no confirmation)

State:
- `_attendanceRecords: StateFlow<List<AttendanceRecord>>`
- `_expandedDate: StateFlow<String?>`
- `_editingRecordId: StateFlow<String?>`

**ProfileViewModel.kt**
- Manages student profile
- Target attendance settings
- Theme preference
- Timetable reset logic

### 3. UI Layer (`ui/`)

#### Theme System (`ui/theme/`)

**Color.kt** - Complete color palette
- Light theme colors
- Dark theme colors
- Semantic colors (Error, Success, Warning)
- Glass effect transparency layers

**Type.kt** - Typography system
- Display styles (Large, Medium, Small)
- Headline styles
- Body text
- Labels

**Theme.kt** - Material 3 Integration
- `LightColorScheme` - Light mode colors
- `DarkColorScheme` - Dark mode colors
- `AttendanceManagerTheme` - Main theme composable
- Automatic dark mode detection

#### Components (`ui/components/`)

**Reusable UI Blocks**

1. **GlassCard, SimpleCard** (`Cards.kt`)
   - `GlassCard()` - Semi-transparent cards with premium feel
   - `SimpleCard()` - Standard card with customizable color

2. **AttendancePercentageCircle, PercentageBadge** (`CirclePercentage.kt`)
   - Large circular percentage display
   - Small badge percentage
   - Color coding by percentage

3. **SubjectAttendanceCard** (`SubjectCard.kt`)
   - Subject name, code, instructor
   - Attendance percentage
   - Classes attended count

4. **PeriodRow** (`PeriodRow.kt`)
   - Time slot display
   - Subject details
   - Attendance status indicator
   - Editable/clickable

5. **TimetableCell** (`TimetableCell.kt`)
   - Grid cell for timetable view
   - Shows subject code and time
   - Styling for breaks

6. **CenterDialog, DialogButton** (`Dialog.kt`)
   - Center-aligned modal dialogs
   - Action buttons with styling
   - Used for PWC flow and attendance editing

7. **ToggleSwitch** (`ToggleSwitch.kt`)
   - Custom switch component
   - Dashboard view toggle
   - Settings toggles

#### Screens (`ui/screens/`)

Each screen follows this pattern:

```kotlin
@Composable
fun ScreenName(
    viewModel: ScreenViewModel = viewModel()
) {
    val state by viewModel.stateFlow.collectAsState()
    
    // UI tree
    Column(...) {
        // Jetpack Compose UI
    }
}
```

**Always**:
- Collect state as Composable
- Wrap viewModel state in remember/collectAsState
- Only respond to user input (no side effects)
- Pass callbacks to ViewModel for actions

## 🔄 Data Flow

### Example: Edit Attendance in History

```
User taps period
    ↓
HistoryScreen calls viewModel.startEditingRecord(recordId)
    ↓
ViewModel updates _editingRecordId state
    ↓
Composable recomposes, shows EditAttendanceDialog
    ↓
User selects new status (Present/Absent/PWC)
    ↓
Dialog calls viewModel.updateAttendanceStatus(recordId, status)
    ↓
ViewModel updates _attendanceRecords StateFlow
    ↓
Composable automatically recomposes with new state
    ↓
Dialog dismisses silently (no toast/snackbar)
```

### Example: Attendance Calculation

```
1. User launches app
2. DashboardViewModel.init() calls loadData()
3. loadData() calls:
   - DummyDataProvider.generateAttendanceHistory()
   - DummyDataProvider.calculateAttendanceSummary(records)
4. Returns AttendanceSummary with:
   - Overall percentage
   - Subject-wise breakdown
5. DashboardScreen collects summary state
6. Displays AttendancePercentageCircle + SubjectAttendanceCards
```

## 🧵 State Management Strategy

### Collection with Flow

```kotlin
private val _state = MutableStateFlow(initialValue)
val state: StateFlow<...> = _state.asStateFlow()

// In Composable
val stateValue by viewModel.state.collectAsState()
```

### Silent Updates

Actions that modify state **silently** (no UI feedback):
- ✅ Attendance status changes
- ✅ View toggles
- ✅ Theme changes
- ✅ Target attendance updates

Actions that need feedback:
- ❌ Form validation errors (implement in Phase 2)
- ❌ Network failures (implement in Phase 2)

## 🎨 Design System Implementation

### Color Usage

**Light Mode**:
```kotlin
background: CreamLight (#FAF8F3)
onBackground: DeepOlive (#2E3E37)
surface: #FEECF7
primary: MutedGreen (#6B9E80)
primaryContainer: SageGreen (#D4E5D8)
```

**Dark Mode**:
```kotlin
background: DarkBackground (#1A1F1D)
onBackground: CreamLight (#FAF8F3)
surface: DarkSurface (#242B27)
primary: SageGreen (#D4E5D8)
primaryContainer: MutedGreen (#6B9E80)
```

### Typography

All text uses Material 3 typography system:
- **Headings**: SemiBold weight
- **Body**: Regular weight
- **Labels**: Medium weight
- **Numbers**: Medium weight (for percentages)

### Spacing

Consistent 8dp grid:
- Component padding: 12-24dp
- Section spacing: 16dp
- Microspacing: 4-8dp

## 🔌 Integration Points

### For Backend Implementation

1. **Replace DummyDataProvider**
   ```kotlin
   // Current: Local mock data
   // Future: API calls
   suspend fun getAttendanceRecords(): List<AttendanceRecord>
   ```

2. **Add Network Layer**
   ```kotlin
   interface AttendanceService {
       suspend fun updateAttendance(recordId, status): Result
   }
   ```

3. **Implement Database**
   ```kotlin
   @Database(entities = [AttendanceRecord::class])
   abstract class AppDatabase : RoomDatabase()
   ```

4. **Update ViewModels**
   ```kotlin
   // Constructor injection
   constructor(
       private val repository: AttendanceRepository
   )
   ```

## 🧪 Testing Strategy

### Unit Tests

```kotlin
// Test ViewModels
@Test
fun testAttendanceCalculation() {
    // Arrange
    val records = DummyDataProvider.generateAttendanceHistory()
    
    // Act
    val summary = DummyDataProvider.calculateAttendanceSummary(records)
    
    // Assert
    assertTrue(summary.attendancePercentage >= 0f)
    assertTrue(summary.attendancePercentage <= 100f)
}
```

### Compose UI Tests

```kotlin
@get:Rule
val composeTestRule = createComposeRule()

@Test
fun dashboardDisplaysAttendancePercentage() {
    composeTestRule.setContent {
        AttendanceManagerTheme {
            DashboardScreen()
        }
    }
    
    composeTestRule
        .onNodeWithText("On Track")
        .assertIsDisplayed()
}
```

## 📋 Best Practices Applied

1. **Single Responsibility**: Each ViewModel handles one feature
2. **Unidirectional Data Flow**: State flows down, events flow up
3. **Immutability**: Use data classes with `copy()`
4. **No Null Pointers**: Use Optional/sealed classes
5. **Resource Efficiency**: LazyColumn for lists
6. **Accessibility**: Proper content descriptions
7. **Testability**: Pure functions in data layer

## 🚀 Performance Considerations

- **Reusable Composables**: Prevent unnecessary recompositions
- **LazyColumn**: Only compose visible items
- **StateFlow**: Automatic backpressure handling
- **Immutable Data**: Enable smart recomposition
- **No Layouts in Loops**: Use `Column/Row` efficiently

## 🔐 Security Considerations

Current scope (dummy data):
- No sensitive data storage
- No network requests
- No authentication

Future implementation:
- Encrypt attendance data
- Use HTTPS for API calls
- Implement user authentication
- Validate input data

---

This architecture is scalable and production-ready. It's designed to grow with the app from frontend-only to full-stack application.
