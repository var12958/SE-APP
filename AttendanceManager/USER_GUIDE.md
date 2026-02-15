# Attendance Manager - User Guide & Feature Documentation

## 📱 App Overview

Attendance Manager is a student-focused app that helps track class attendance seamlessly. It provides real-time attendance marking, history tracking, and smart attendance analytics.

## 🎯 Core Features & How to Use

### 1️⃣ Splash Screen
**Purpose**: App initialization and first-time setup detection

**What You'll See**:
- Minimal animation (📋 icon)
- App name: "Attendance Manager"
- Tagline: "Stay organized, stay on track"

**What Happens**:
- If first-time user → Goes to Timetable Setup
- If returning user → Goes directly to Dashboard

**Duration**: ~1.2 seconds

---

### 2️⃣ Timetable Setup Screen (First-Time Only)
**Purpose**: Configure your class schedule

**Options**:

#### Option A: Upload Timetable
1. Tap **"📸 Upload Image"** button
2. Select/capture timetable photo from camera or gallery
3. App analyzes image (simulated)
4. Classes appear in Dashboard

*In Production Version*:
- OCR scans the image
- Extracts subjects, timings, instructors
- Validates and saves automatically

#### Option B: Manual Entry
1. Tap **"✏️ Add Now"** button
2. Enter subject details:
   - Subject name
   - Subject code
   - Instructor name
   - Days (Mon-Fri)
   - Period timing
3. Tap "Save Subject"
4. Repeat for all subjects

#### Skip for Now
- Tap **"Skip for now"** to use dummy data
- Can reconfigure later in Profile screen

---

### 3️⃣ Dashboard Screen
**Purpose**: Quick overview of attendance status

**Views** (Toggle between them):

#### View A: Attendance Summary (Default)
Shows:
- **Large Circular Percentage**
  - Green (≥75%): "On Track"
  - Orange (≥60%): "Needs Improvement"  
  - Red (<60%): "Critical"
  
- **Overall Stats**
  - "X out of Y classes attended"
  
- **Subject Cards** (Sorted by percentage)
  - Subject name + code
  - Instructor name
  - Percentage badge
  - "X/Y classes" attended

**Action**:
- Tap any subject card → Shows that subject's details
- Tap toggle → Switch to Today's Schedule

#### View B: Today's Schedule
Shows:
- Today's classes in order
- Time slots
- Subject name and code
- Break periods (☕ Tea Break)
- Attendance status if already marked

**Color Coding**:
- 🟢 Green → Present
- 🔴 Red → Absent
- 🟠 Orange → Period Cancelled
- ⚪ Gray → Not yet marked

**Action**:
- View only (read-only)
- Tap toggle → Switch back to Summary

---

### 4️⃣ Timetable Screen
**Purpose**: View your weekly class schedule

**Layout**:
- **Day Selector** (Mon-Fri tabs at top)
- **Class List** for selected day
- All periods in chronological order

**Information Per Period**:
- Start & end time
- Subject name & code
- Instructor name
- Break indicators

**How to Use**:
1. Tap a day tab to view that day's schedule
2. Current day tab is highlighted
3. Scroll to see all classes
4. Read-only view (no editing)

**Example**:
```
Monday
09:00 - 10:00   Data Structures (CS201)
                Dr. Sharma
10:00 - 11:00   Web Development (CS202)
                Prof. Patel
12:30 - 13:30   ☕ Tea Break
```

---

### 5️⃣ Attendance History Screen
**Purpose**: View and edit past attendance records

**Navigation**:

#### Day-wise Grouping
- Records sorted by date (newest first)
- Show: "3/5 present" in day header
- Tap day header to expand/collapse

#### Period-wise View
When day is expanded, see:
- All periods with their status
- Time slot
- Subject name
- Attendance status (✓ Present / ✗ Absent / Cancelled)

**Editing Attendance**:

1. **Tap any period** → Edit dialog opens
2. **Select new status**:
   - ✓ **Present** → Mark as attended
   - ✗ **Absent** → Mark as missed
   - 🚫 **PWC** → Period Was Cancelled
3. **Silent Save** → No confirmation needed
4. **Status updates immediately** in history

**Color Coding**:
- 🟢 Green background → Present
- 🔴 Red background → Absent
- 🟠 Orange background → PWC
- ⚪ Gray background → Not marked

---

### 6️⃣ Period Notifications (When Live)
**When Triggered**: After each period ends

**Notification Shows**:
- Subject name
- Time (start - end)
- Three action buttons

**Notification Actions**:

1. **Present (✓)**
   - Marks you as attended
   - Notification closes silently
   - No confirmation toast

2. **Absent (✗)**
   - Marks you as missed
   - Notification closes silently
   - Updates history immediately

3. **PWC (Period Cancelled)**
   - Triggers special PWC flow
   - App opens with dialog:
     
     > **"Was there a substitute period?"**
     
     - If **No** → Dialog closes, period ignored
     - If **Yes** → 
       - Select substitute subject
       - Mark if you attended
       - Saves silently

---

### 🚫 PWC (Period Was Cancelled) Flow

**Scenario**: Your 10am class was cancelled, but substitute class was held

**How to Mark**:

1. **Receive notification**: "Period Ended - CS201"
2. **Tap "PWC"** → App opens
3. **Dialog appears**: "Was there a substitute period?"
4. **Tap "Yes"** → Second dialog:
   - Dropdown to select substitute subject
   - Question: "Did you attend?"
   - Options: Yes / No / Maybe
5. **Tap response** → Saves silently

**Result**: 
- Original period marked as PWC
- Substitute marked as attended/absent/maybe
- Both reflected in history and percentages

---

### 👤 Profile & Settings Screen
**Purpose**: Configure app and view student info

**Student Information** (Read-Only):
- Name
- Roll Number
- Semester
- Email

**Attendance Settings**:
- **Target Attendance %** (Slider)
  - Range: 50% - 100%
  - Default: 75%
  - Affects warning in Dashboard
  - Helps track personal goal

**App Settings**:
- **Theme Toggle**
  - Light mode (default)
  - Dark mode
  - Toggle button updates instantly

**Danger Zone** (⚠️ Red Section):
- **Reset Timetable**
  - Deletes current timetable
  - Allows to upload new one
  - Keeps attendance history intact
  - Confirmation dialog appears

---

## 🔔 Notification Details (When Implemented)

### Notification Behavior

**Channel**: High Priority (sounds + vibration)

**Timeline**:
- Period ends → Notification appears immediately
- You have 5 minutes to respond (configurable)
- After 5 minutes → Auto-marks as "Not Marked"

**Actions**:
```
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
 📬 Period Ended - CS201
 Mark attendance for 10:00 - 11:00
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
 [✓ Present] [✗ Absent] [🚫 PWC]
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
```

---

## 📊 Understanding Your Attendance Data

### Attendance Percentage Calculation

```
Percentage = (Classes Attended / Total Classes) × 100

Example:
- Attended: 34 classes
- Total: 40 classes
- Percentage: (34/40) × 100 = 85%
```

### Color Interpretation

| Percentage | Status | Indicator | Recommendation |
|-----------|--------|-----------|-----------------|
| ≥ 75% | On Track | 🟢 Green | Maintain attendance |
| 60-74% | Needs Improvement | 🟠 Orange | Try to attend more |
| < 60% | Critical | 🔴 Red | Urgent action needed |

### Subject-wise Breakdown

Dashboard shows:
- Each subject's percentage
- Classes attended vs. total
- Instructor name
- Sorted by lowest percentage first

**Strategy**:
- Focus on low percentage subjects first
- Balance attendance across all subjects
- Communicate with instructors for absences

---

## ⚙️ Settings & Customization

### Target Attendance

**Why Important**:
- Personal goal setting
- Affects warning colors
- Helps plan absences strategically

**How to Set**:
1. Go to Profile
2. Drag "Target Attendance" slider
3. Updates immediately

**Example**:
```
Set to 80%: Notifications more aggressive
Set to 75%: Balanced approach
Set to 60%: Only critical alerts
```

### Theme Preference

**Light Mode**:
- Better in bright environments
- Soft, calm colors
- Lower battery usage

**Dark Mode**:
- Better at night
- Reduces eye strain
- Matches system theme

**How to Change**:
1. Profile screen
2. Tap "Toggle Theme"
3. App restarts with new theme

---

## 🤝 Best Practices

### Attendance Management

1. **React to Notifications Immediately**
   - Don't delay marking attendance
   - While memory is fresh
   - Accurate records

2. **Check Dashboard Weekly**
   - Monitor percentage trend
   - Adjust target if needed
   - Plan ahead for absences

3. **Update PWC Periods Carefully**
   - Remember substitute subject
   - Mark if you actually attended
   - System uses this for calculations

4. **Review History Monthly**
   - Spot attendance patterns
   - Identify problematic subjects
   - Plan for semester end

### Data Accuracy

- ✅ Mark attendance immediately after class
- ✅ Use actual subject names (not nicknames)
- ✅ Keep target attendance realistic
- ✅ Update PWC records within 24 hours
- ❌ Don't mark "Present" if you missed class
- ❌ Don't ignore low attendance warnings

---

## 🔧 Troubleshooting

### Attendance not updating?
- Force close and reopen app
- Scroll down in History to ensure record exists
- Tap record again to re-edit

### Notifications not appearing?
- Check permissions: Settings > Apps > Attendance Manager > Notifications
- Ensure "Allow notifications" is ON
- Check device notification settings

### Wrong subject in timetable?
- Go to Profile > Reset Timetable
- Re-upload or manually enter correct details
- History remains unaffected

### Percentage calculation seems wrong?
- Navigate to History
- Count "✓ Present" records
- Divide by total classes (exclude breaks)
- Should match Dashboard percentage

### Can't edit old attendance?
- All periods can be edited
- Simply tap record in History
- Tap "Present/Absent/PWC"
- Status updates immediately

---

## 📈 Advanced Tips

### Attendance Strategy

**If below target**:
1. Identify days with low attendance
2. Set phone reminders for those classes
3. Communicate with instructors
4. Plan to attend upcoming classes
5. Monitor dashboard weekly

**If at risk**:
- Red indicator (< 60%)
- Attend all remaining classes
- Use PWC correctly (don't abuse)
- Talk to academic advisor

**If exceeding target**:
- Green indicator (≥ 75%)
- Maintain consistency
- Don't overwork
- Use buffer for emergencies

### Subject Analysis

- Subject-wise card shows:
  - Which subjects need focus
  - Which instructors are frequent
  - Percentage vs. overall attendance
  
- If one subject is low:
  - Speak with that instructor
  - Check for repeated excuses
  - Prioritize that subject's classes

---

## 📱 Keyboard Shortcuts (Future)

When implemented:
- `Cmd/Ctrl + D` → Dashboard
- `Cmd/Ctrl + T` → Timetable
- `Cmd/Ctrl + H` → History
- `Cmd/Ctrl + S` → Settings
- `Cmd/Ctrl + ?` → Help

---

## 🆘 Getting Help

### In-App Issues
- Check SETUP_GUIDE.md for technical help
- Review ARCHITECTURE.md for feature details
- Check permissions in Android Settings

### Feature Requests
- Planned for Phase 2:
  - Backend sync
  - Real OCR
  - Parent notifications
  - Export reports

### Bug Reports
- Document steps to reproduce
- Include screenshot
- Note device model & Android version

---

**Attendance Manager v1.0** - Made for productivity 📚
