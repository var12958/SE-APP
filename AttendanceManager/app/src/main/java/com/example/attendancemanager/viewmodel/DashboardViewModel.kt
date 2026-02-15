package com.example.attendancemanager.viewmodel

import androidx.lifecycle.ViewModel
import com.example.attendancemanager.data.AttendanceRecord
import com.example.attendancemanager.data.AttendanceStatus
import com.example.attendancemanager.data.AttendanceSummary
import com.example.attendancemanager.data.DummyDataProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel for Dashboard screen
 * Handles attendance summary and toggle between views
 */
class DashboardViewModel : ViewModel() {
    
    private val _attendanceSummary = MutableStateFlow<AttendanceSummary?>(null)
    val attendanceSummary: StateFlow<AttendanceSummary?> = _attendanceSummary.asStateFlow()
    
    private val _showTodayTimetable = MutableStateFlow(false)
    val showTodayTimetable: StateFlow<Boolean> = _showTodayTimetable.asStateFlow()
    
    private val _todayTimetable = MutableStateFlow<List<com.example.attendancemanager.data.TimeSlot>>(emptyList())
    val todayTimetable: StateFlow<List<com.example.attendancemanager.data.TimeSlot>> = _todayTimetable.asStateFlow()
    
    init {
        loadData()
    }
    
    private fun loadData() {
        val records = DummyDataProvider.generateAttendanceHistory()
        val summary = DummyDataProvider.calculateAttendanceSummary(records)
        _attendanceSummary.value = summary
        
        val today = DummyDataProvider.getTodaysTimetable()
        _todayTimetable.value = today
    }
    
    fun toggleView() {
        _showTodayTimetable.value = !_showTodayTimetable.value
    }
    
    fun updateAttendance(recordId: String, status: AttendanceStatus) {
        // In a real app, this would update the database
        loadData() // Reload to refresh data
    }
}
