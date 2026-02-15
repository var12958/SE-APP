package com.example.attendancemanager.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.attendancemanager.ui.components.AttendancePercentageCircle
import com.example.attendancemanager.ui.components.GlassCard
import com.example.attendancemanager.ui.components.PeriodRow
import com.example.attendancemanager.ui.components.SubjectAttendanceCard
import com.example.attendancemanager.ui.components.ToggleSwitch
import com.example.attendancemanager.viewmodel.DashboardViewModel

/**
 * Main dashboard screen showing overall attendance and today's timetable
 */
@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel = viewModel()
) {
    val summary by viewModel.attendanceSummary.collectAsState()
    val showToday by viewModel.showTodayTimetable.collectAsState()
    val todayTimetable by viewModel.todayTimetable.collectAsState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Top bar with title and toggle
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
                .padding(16.dp)
        ) {
            Text(
                text = "Dashboard",
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )
            
            // Toggle between summary and today
            ToggleSwitch(
                text = if (showToday) "Today's Schedule" else "Attendance Summary",
                isToggled = showToday,
                onToggle = { viewModel.toggleView() },
                modifier = Modifier.padding(top = 12.dp)
            )
        }
        
        // Content
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (showToday) {
                // Today's Timetable
                item {
                    Text(
                        text = "Today's Classes",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }
                
                items(todayTimetable) { slot ->
                    PeriodRow(
                        timeSlot = slot,
                        isBreak = slot.isBreak,
                        isEditable = false
                    )
                }
            } else {
                // Attendance Summary
                item {
                    GlassCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            summary?.let {
                                AttendancePercentageCircle(
                                    percentage = it.attendancePercentage
                                )
                                
                                Text(
                                    text = "${it.classesAttended} out of ${it.totalClasses} classes attended",
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(top = 16.dp)
                                )
                            }
                        }
                    }
                }
                
                item {
                    Text(
                        text = "Subject-wise Attendance",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
                
                items(summary?.subjectWiseAttendance ?: emptyList()) { subject ->
                    SubjectAttendanceCard(subjectAttendance = subject)
                }
            }
        }
    }
}

@Composable
private fun ToggleSwitch(
    text: String,
    isToggled: Boolean = false,
    onToggle: (Boolean) -> Unit = {},
    modifier: Modifier = Modifier
) {
    ToggleSwitch(
        text = text,
        isToggled = isToggled,
        onToggle = onToggle
    )
}
