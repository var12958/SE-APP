package com.example.attendancemanager.viewmodel

import androidx.lifecycle.ViewModel
import com.example.attendancemanager.data.AttendanceRecord
import com.example.attendancemanager.data.AttendanceStatus
import com.example.attendancemanager.data.DummyDataProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel for History screen
 * Handles attendance history and editing
 */
class HistoryViewModel : ViewModel() {
    
    private val _attendanceRecords = MutableStateFlow<List<AttendanceRecord>>(emptyList())
    val attendanceRecords: StateFlow<List<AttendanceRecord>> = _attendanceRecords.asStateFlow()
    
    private val _expandedDate = MutableStateFlow<String?>(null)
    val expandedDate: StateFlow<String?> = _expandedDate.asStateFlow()
    
    private val _editingRecordId = MutableStateFlow<String?>(null)
    val editingRecordId: StateFlow<String?> = _editingRecordId.asStateFlow()
    
    init {
        loadHistory()
    }
    
    private fun loadHistory() {
        val records = DummyDataProvider.generateAttendanceHistory()
        _attendanceRecords.value = records
    }
    
    fun toggleDateExpansion(date: String) {
        _expandedDate.value = if (_expandedDate.value == date) null else date
    }
    
    fun startEditingRecord(recordId: String) {
        _editingRecordId.value = recordId
    }
    
    fun cancelEditing() {
        _editingRecordId.value = null
    }
    
    fun updateAttendanceStatus(recordId: String, newStatus: AttendanceStatus) {
        val records = _attendanceRecords.value.map { record ->
            if (record.id == recordId) {
                record.copy(status = newStatus)
            } else {
                record
            }
        }
        _attendanceRecords.value = records
        _editingRecordId.value = null
    }
}
