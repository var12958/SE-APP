package com.example.attendancemanager.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.attendancemanager.data.AttendanceRecord
import com.example.attendancemanager.data.AttendanceStatus
import com.example.attendancemanager.data.AttendanceSummary
import com.example.attendancemanager.data.DummyDataProvider
import com.example.attendancemanager.data.StudentProfile
import com.example.attendancemanager.data.TimeSlot
import com.example.attendancemanager.data.Timetable
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// Sealed class for app states
sealed class AppState {
    object Loading : AppState()
    object Splash : AppState()
    object TimetableSetup : AppState()
    object MainApp : AppState()
}

/**
 * Main app view model managing overall app state
 */
class AppViewModel : ViewModel() {
    
    private val _appState = MutableStateFlow<AppState>(AppState.Splash)
    val appState: StateFlow<AppState> = _appState.asStateFlow()
    
    private val _isFirstTimeUser = MutableStateFlow(true)
    val isFirstTimeUser: StateFlow<Boolean> = _isFirstTimeUser.asStateFlow()
    
    private val _showNotification = MutableStateFlow<PeriodNotification?>(null)
    val showNotification: StateFlow<PeriodNotification?> = _showNotification.asStateFlow()
    
    init {
        initializeApp()
    }
    
    private fun initializeApp() {
        viewModelScope.launch {
            // Simulate splash screen delay
            delay(1200)
            
            // Check if first time user (simulated with timestamp)
            val isFirstTime = checkFirstTimeUser()
            
            if (isFirstTime) {
                _appState.value = AppState.TimetableSetup
            } else {
                _appState.value = AppState.MainApp
            }
        }
    }
    
    private fun checkFirstTimeUser(): Boolean {
        // Simulate checking SharedPreferences
        // For now, always return false to show main app
        return false
    }
    
    fun completeTimetableSetup() {
        _isFirstTimeUser.value = false
        _appState.value = AppState.MainApp
    }
    
    fun showPeriodNotification(notification: PeriodNotification) {
        _showNotification.value = notification
    }
    
    fun dismissNotification() {
        _showNotification.value = null
    }
}

data class PeriodNotification(
    val subjectName: String,
    val time: String,
    val periodNumber: Int
)
