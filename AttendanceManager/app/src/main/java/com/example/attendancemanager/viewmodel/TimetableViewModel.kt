package com.example.attendancemanager.viewmodel

import androidx.lifecycle.ViewModel
import com.example.attendancemanager.data.DummyDataProvider
import com.example.attendancemanager.data.Timetable
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel for Timetable screen
 */
class TimetableViewModel : ViewModel() {
    
    private val _timetable = MutableStateFlow<Timetable?>(null)
    val timetable: StateFlow<Timetable?> = _timetable.asStateFlow()
    
    private val _selectedDay = MutableStateFlow("Monday")
    val selectedDay: StateFlow<String> = _selectedDay.asStateFlow()
    
    init {
        loadTimetable()
    }
    
    private fun loadTimetable() {
        _timetable.value = DummyDataProvider.generateTimetable()
    }
    
    fun selectDay(day: String) {
        _selectedDay.value = day
    }
}
