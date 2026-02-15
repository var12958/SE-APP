package com.example.attendancemanager.utils

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * Utility functions for date and time operations
 */
object DateTimeUtils {
    
    private val dateFormatter = DateTimeFormatter.ISO_DATE
    private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")
    
    fun getCurrentDate(): String {
        return LocalDateTime.now().format(dateFormatter)
    }
    
    fun getCurrentTime(): String {
        return LocalDateTime.now().format(timeFormatter)
    }
    
    fun formatTime(time: String): String {
        // time format: "09:00"
        return time
    }
    
    fun isTimeBefore(time1: String, time2: String): Boolean {
        // Compare time strings in HH:mm format
        return time1 < time2
    }
}
