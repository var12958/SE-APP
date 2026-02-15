package com.example.attendancemanager.data

import java.io.Serializable

// Subject model
data class Subject(
    val id: String,
    val name: String,
    val code: String,
    val instructor: String
) : Serializable

// Time slot for timetable
data class TimeSlot(
    val id: String,
    val periodNumber: Int,
    val startTime: String,  // "09:00"
    val endTime: String,    // "10:00"
    val day: String,        // "Monday"
    val subject: Subject?,
    val isBreak: Boolean = false
) : Serializable

// Attendance record
enum class AttendanceStatus {
    PRESENT, ABSENT, PWC, NOT_MARKED
}

data class AttendanceRecord(
    val id: String,
    val subjectId: String,
    val date: String,       // "2024-02-15"
    val periodNumber: Int,
    val timeSlot: TimeSlot,
    val status: AttendanceStatus = AttendanceStatus.NOT_MARKED
) : Serializable

// Timetable (complete week schedule)
data class Timetable(
    val id: String,
    val semesterName: String,
    val timeSlots: List<TimeSlot>,
    val createdDate: String
) : Serializable

// Student profile
data class StudentProfile(
    val id: String,
    val name: String,
    val rollNumber: String,
    val semester: String,
    val email: String,
    val targetAttendance: Int = 75  // percentage
) : Serializable

// Dashboard summary
data class AttendanceSummary(
    val totalClasses: Int,
    val classesAttended: Int,
    val attendancePercentage: Float,
    val subjectWiseAttendance: List<SubjectAttendance>
)

data class SubjectAttendance(
    val subject: Subject,
    val totalClasses: Int,
    val attended: Int,
    val percentage: Float
)
