package com.example.attendancemanager.viewmodel

import androidx.lifecycle.ViewModel
import com.example.attendancemanager.data.DummyDataProvider
import com.example.attendancemanager.data.StudentProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel for Profile/Settings screen
 */
class ProfileViewModel : ViewModel() {
    
    private val _profile = MutableStateFlow<StudentProfile?>(null)
    val profile: StateFlow<StudentProfile?> = _profile.asStateFlow()
    
    private val _targetAttendance = MutableStateFlow(75)
    val targetAttendance: StateFlow<Int> = _targetAttendance.asStateFlow()
    
    private val _darkModeEnabled = MutableStateFlow(false)
    val darkModeEnabled: StateFlow<Boolean> = _darkModeEnabled.asStateFlow()
    
    init {
        loadProfile()
    }
    
    private fun loadProfile() {
        val studentProfile = DummyDataProvider.getStudentProfile()
        _profile.value = studentProfile
        _targetAttendance.value = studentProfile.targetAttendance
    }
    
    fun updateTargetAttendance(target: Int) {
        _targetAttendance.value = target
    }
    
    fun toggleDarkMode() {
        _darkModeEnabled.value = !_darkModeEnabled.value
    }
    
    fun resetTimetable() {
        // In a real app, this would delete the current timetable
        // and allow user to upload a new one
    }
}
