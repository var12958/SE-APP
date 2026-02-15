package com.example.attendancemanager.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.attendancemanager.data.AttendanceStatus
import com.example.attendancemanager.data.TimeSlot

/**
 * Displays a single period/class in the timetable or history
 */
@Composable
fun PeriodRow(
    timeSlot: TimeSlot,
    attendanceStatus: AttendanceStatus = AttendanceStatus.NOT_MARKED,
    modifier: Modifier = Modifier,
    isBreak: Boolean = false,
    onEditClick: () -> Unit = {},
    isEditable: Boolean = true,
) {
    val backgroundColor = when {
        isBreak -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
        attendanceStatus == AttendanceStatus.PRESENT -> Color(0xFF52B788).copy(alpha = 0.15f)
        attendanceStatus == AttendanceStatus.ABSENT -> Color(0xFFD62828).copy(alpha = 0.15f)
        attendanceStatus == AttendanceStatus.PWC -> Color(0xFFF4A261).copy(alpha = 0.15f)
        else -> MaterialTheme.colorScheme.surface
    }
    
    val statusColor = when (attendanceStatus) {
        AttendanceStatus.PRESENT -> Color(0xFF52B788)
        AttendanceStatus.ABSENT -> Color(0xFFD62828)
        AttendanceStatus.PWC -> Color(0xFFF4A261)
        else -> MaterialTheme.colorScheme.outline
    }
    
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(enabled = isEditable && !isBreak) { onEditClick() }
            .padding(horizontal = 12.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = timeSlot.startTime + " - " + timeSlot.endTime,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )
            
            if (!isBreak) {
                Text(
                    text = timeSlot.subject?.name ?: "Break",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Text(
                    text = timeSlot.subject?.code ?: "",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                Text(
                    text = "☕ Tea Break",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        
        if (!isBreak && attendanceStatus != AttendanceStatus.NOT_MARKED) {
            Text(
                text = when (attendanceStatus) {
                    AttendanceStatus.PRESENT -> "✓ Present"
                    AttendanceStatus.ABSENT -> "✗ Absent"
                    AttendanceStatus.PWC -> "Cancelled"
                    else -> ""
                },
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = statusColor
            )
        }
    }
}
