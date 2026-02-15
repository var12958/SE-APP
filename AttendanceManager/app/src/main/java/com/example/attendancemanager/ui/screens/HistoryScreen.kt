package com.example.attendancemanager.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.attendancemanager.data.AttendanceStatus
import com.example.attendancemanager.ui.components.CenterDialog
import com.example.attendancemanager.ui.components.DialogButton
import com.example.attendancemanager.ui.components.GlassCard
import com.example.attendancemanager.ui.components.PeriodRow
import com.example.attendancemanager.viewmodel.HistoryViewModel

/**
 * History screen showing day-wise attendance records
 * Each day can be expanded to show period-wise details
 */
@Composable
fun HistoryScreen(
    viewModel: HistoryViewModel = viewModel()
) {
    val records by viewModel.attendanceRecords.collectAsState()
    val expandedDate by viewModel.expandedDate.collectAsState()
    val editingRecordId by viewModel.editingRecordId.collectAsState()
    
    // Group records by date
    val recordsByDate = records.groupBy { it.date }.toSortedMap(reverseOrder())
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
                .padding(16.dp)
        ) {
            Text(
                text = "Attendance History",
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "View and edit your attendance records",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
        
        // History list
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            recordsByDate.forEach { (date, dayRecords) ->
                val isExpanded = expandedDate == date
                
                item {
                    DayHeaderCard(
                        date = date,
                        dayRecords = dayRecords,
                        isExpanded = isExpanded,
                        onToggleExpand = { viewModel.toggleDateExpansion(date) }
                    )
                }
                
                if (isExpanded) {
                    items(dayRecords.sortedBy { it.periodNumber }) { record ->
                        if (editingRecordId == record.id) {
                            // Edit dialog
                            EditAttendanceDialog(
                                record = record,
                                onStatusSelected = { status ->
                                    viewModel.updateAttendanceStatus(record.id, status)
                                },
                                onDismiss = { viewModel.cancelEditing() }
                            )
                        } else {
                            PeriodRow(
                                timeSlot = record.timeSlot,
                                attendanceStatus = record.status,
                                isBreak = record.timeSlot.isBreak,
                                onEditClick = { viewModel.startEditingRecord(record.id) },
                                modifier = Modifier.padding(start = 12.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DayHeaderCard(
    date: String,
    dayRecords: List<com.example.attendancemanager.data.AttendanceRecord>,
    isExpanded: Boolean,
    onToggleExpand: () -> Unit
) {
    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable { onToggleExpand() }
            .padding(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = formatDateToDay(date),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = formatDateDisplay(date),
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val summary = dayRecords.groupingBy { it.status }.eachCount()
                val present = summary[AttendanceStatus.PRESENT] ?: 0
                val total = dayRecords.count { !it.timeSlot.isBreak }
                
                Text(
                    text = "$present/$total present",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                Icon(
                    imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = "Expand",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    }
}

@Composable
private fun EditAttendanceDialog(
    record: com.example.attendancemanager.data.AttendanceRecord,
    onStatusSelected: (AttendanceStatus) -> Unit,
    onDismiss: () -> Unit
) {
    CenterDialog(
        title = "Edit Attendance",
        message = "${record.timeSlot.subject?.name ?: "Period"}\n${record.timeSlot.startTime}",
        onDismiss = onDismiss,
        buttons = {
            DialogButton(
                text = "Present",
                isPrimary = record.status == AttendanceStatus.PRESENT,
                onClick = {
                    onStatusSelected(AttendanceStatus.PRESENT)
                    onDismiss()
                }
            )
            DialogButton(
                text = "Absent",
                isPrimary = record.status == AttendanceStatus.ABSENT,
                onClick = {
                    onStatusSelected(AttendanceStatus.ABSENT)
                    onDismiss()
                }
            )
            DialogButton(
                text = "PWC",
                isPrimary = record.status == AttendanceStatus.PWC,
                onClick = {
                    onStatusSelected(AttendanceStatus.PWC)
                    onDismiss()
                }
            )
        }
    )
}

private fun formatDateToDay(dateStr: String): String {
    // dateStr format: "2024-02-15"
    val parts = dateStr.split("-")
    if (parts.size == 3) {
        val day = parts[2].toIntOrNull() ?: return dateStr
        val month = parts[1].toIntOrNull() ?: return dateStr
        val monthName = arrayOf("", "Jan", "Feb", "Mar", "Apr", "May", "Jun", 
                               "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")
        return if (month in 1..12) "$day ${monthName[month]}" else dateStr
    }
    return dateStr
}

private fun formatDateDisplay(dateStr: String): String {
    // dateStr format: "2024-02-15"
    val parts = dateStr.split("-")
    if (parts.size == 3) {
        val year = parts[0]
        val month = parts[1].toIntOrNull() ?: return dateStr
        val day = parts[2].toIntOrNull() ?: return dateStr
        val dayOfWeek = getDayOfWeek(year.toInt(), month, day)
        return "$dayOfWeek"
    }
    return dateStr
}

private fun getDayOfWeek(year: Int, month: Int, day: Int): String {
    val days = arrayOf("Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday")
    val t = intArrayOf(0, 3, 2, 5, 0, 3, 5, 1, 4, 6, 2, 4)
    var y = year
    if (month < 3) y--
    val dayOfWeek = (y + y / 4 - y / 100 + y / 400 + t[month - 1] + day) % 7
    return days[dayOfWeek]
}
