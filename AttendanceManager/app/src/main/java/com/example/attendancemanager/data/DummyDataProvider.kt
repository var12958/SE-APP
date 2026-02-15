package com.example.attendancemanager.data

import java.time.LocalDate
import java.time.format.DateTimeFormatter

/**
 * Mock data provider for the app
 * Simulates data that would come from a backend
 */
object DummyDataProvider {

    // Sample subjects
    private val subjects = listOf(
        Subject("sub_001", "Data Structures", "CS201", "Dr. Sharma"),
        Subject("sub_002", "Web Development", "CS202", "Prof. Patel"),
        Subject("sub_003", "Database Systems", "CS203", "Dr. Desai"),
        Subject("sub_004", "Discrete Mathematics", "CS204", "Prof. Gupta"),
        Subject("sub_005", "Operating Systems", "CS205", "Dr. Singh")
    )

    // Generate timetable with fixed time slots
    fun generateTimetable(): Timetable {
        val days = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday")
        val timeSlots = mutableListOf<TimeSlot>()
        
        var slotId = 1
        for (dayIndex in days.indices) {
            val day = days[dayIndex]
            
            // Morning classes: 9:00 - 12:30 (4 periods)
            for (period in 1..4) {
                val startHour = 8 + period
                val endHour = startHour + 1
                timeSlots.add(
                    TimeSlot(
                        id = "slot_$slotId",
                        periodNumber = period,
                        startTime = String.format("%02d:00", startHour),
                        endTime = String.format("%02d:00", endHour),
                        day = day,
                        subject = subjects[((dayIndex * 4) + period - 1) % subjects.size]
                    )
                )
                slotId++
            }
            
            // 12:30 - 1:30 Lunch break
            timeSlots.add(
                TimeSlot(
                    id = "slot_${slotId}_break",
                    periodNumber = 5,
                    startTime = "12:30",
                    endTime = "13:30",
                    day = day,
                    subject = null,
                    isBreak = true
                )
            )
            slotId++
            
            // Afternoon classes: 1:30 - 4:00 (3 periods)
            for (period in 6..8) {
                val index = period - 6
                val startHour = 13 + index + 1
                val endHour = startHour + 1
                timeSlots.add(
                    TimeSlot(
                        id = "slot_$slotId",
                        periodNumber = period,
                        startTime = String.format("%02d:00", startHour),
                        endTime = String.format("%02d:00", endHour),
                        day = day,
                        subject = subjects[((dayIndex * 3) + index) % subjects.size]
                    )
                )
                slotId++
            }
        }
        
        return Timetable(
            id = "tt_001",
            semesterName = "Semester 4",
            timeSlots = timeSlots,
            createdDate = LocalDate.now().format(DateTimeFormatter.ISO_DATE)
        )
    }

    // Generate attendance records for past dates
    fun generateAttendanceHistory(): List<AttendanceRecord> {
        val records = mutableListOf<AttendanceRecord>()
        val timetable = generateTimetable()
        val formatter = DateTimeFormatter.ISO_DATE
        var recordId = 1
        
        // Generate records for last 30 days
        val today = LocalDate.now()
        for (daysBack in 30 downTo 0) {
            val date = today.minusDays(daysBack.toLong())
            val dayOfWeek = date.format(DateTimeFormatter.ofPattern("EEEE"))
            
            // Find slots for this day
            val daySlots = timetable.timeSlots.filter { it.day == dayOfWeek && !it.isBreak }
            
            for (slot in daySlots) {
                val status = when {
                    daysBack == 0 -> AttendanceStatus.NOT_MARKED  // Today - not yet marked
                    Math.random() > 0.15 -> AttendanceStatus.PRESENT  // 85% present
                    Math.random() > 0.05 -> AttendanceStatus.ABSENT   // 10% absent
                    else -> AttendanceStatus.PWC  // 5% cancelled
                }
                
                records.add(
                    AttendanceRecord(
                        id = "record_${recordId++}",
                        subjectId = slot.subject?.id ?: "",
                        date = date.format(formatter),
                        periodNumber = slot.periodNumber,
                        timeSlot = slot,
                        status = status
                    )
                )
            }
        }
        
        return records
    }

    // Get current student profile
    fun getStudentProfile(): StudentProfile {
        return StudentProfile(
            id = "std_001",
            name = "Alex Johnson",
            rollNumber = "22BCS001",
            semester = "Semester 4",
            email = "alex.johnson@university.edu",
            targetAttendance = 75
        )
    }

    // Calculate attendance summary
    fun calculateAttendanceSummary(attendanceRecords: List<AttendanceRecord>): AttendanceSummary {
        val timetable = generateTimetable()
        
        val markedRecords = attendanceRecords.filter { it.status != AttendanceStatus.NOT_MARKED }
        val presentCount = markedRecords.count { it.status == AttendanceStatus.PRESENT }
        
        val bySubject = markedRecords.groupBy { it.subjectId }
        val subjectWiseAttendance = bySubject.map { (subjectId, records) ->
            val subject = timetable.timeSlots.find { it.subject?.id == subjectId }?.subject
                ?: Subject(subjectId, "Unknown", "", "")
            val attended = records.count { it.status == AttendanceStatus.PRESENT }
            val total = records.size
            SubjectAttendance(
                subject = subject,
                totalClasses = total,
                attended = attended,
                percentage = if (total > 0) (attended.toFloat() / total * 100) else 0f
            )
        }
        
        val overallPercentage = if (markedRecords.isNotEmpty()) {
            (presentCount.toFloat() / markedRecords.size * 100)
        } else {
            0f
        }
        
        return AttendanceSummary(
            totalClasses = markedRecords.size,
            classesAttended = presentCount,
            attendancePercentage = overallPercentage,
            subjectWiseAttendance = subjectWiseAttendance.sortedByDescending { it.percentage }
        )
    }

    // Get today's timetable
    fun getTodaysTimetable(): List<TimeSlot> {
        val timetable = generateTimetable()
        val today = LocalDate.now()
        val dayOfWeek = today.format(DateTimeFormatter.ofPattern("EEEE"))
        
        return timetable.timeSlots
            .filter { it.day == dayOfWeek }
            .sortedBy { it.periodNumber }
    }
}
