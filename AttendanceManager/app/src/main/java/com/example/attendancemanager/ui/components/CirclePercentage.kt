package com.example.attendancemanager.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Circular attendance percentage display
 * Shows large percentage in center with status text below
 */
@Composable
fun AttendancePercentageCircle(
    percentage: Float,
    modifier: Modifier = Modifier,
    size: Int = 140,
    showStatus: Boolean = true
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(size.dp)
                .clip(CircleShape)
                .background(
                    color = when {
                        percentage >= 75 -> Color(0xFF52B788).copy(alpha = 0.15f)
                        percentage >= 60 -> Color(0xFFF4A261).copy(alpha = 0.15f)
                        else -> Color(0xFFD62828).copy(alpha = 0.15f)
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "%.1f".format(percentage),
                    fontSize = 48.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = when {
                        percentage >= 75 -> Color(0xFF52B788)
                        percentage >= 60 -> Color(0xFFF4A261)
                        else -> Color(0xFFD62828)
                    }
                )
                Text(
                    text = "%",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }
        
        if (showStatus) {
            Text(
                text = when {
                    percentage >= 75 -> "On Track"
                    percentage >= 60 -> "Needs Improvement"
                    else -> "Critical"
                },
                modifier = Modifier.padding(top = 12.dp),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

/**
 * Small percentage badge for subject cards
 */
@Composable
fun PercentageBadge(
    percentage: Float,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(CircleShape)
            .background(
                color = when {
                    percentage >= 75 -> Color(0xFF52B788)
                    percentage >= 60 -> Color(0xFFF4A261)
                    else -> Color(0xFFD62828)
                }
            )
            .padding(6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "%.0f%%".format(percentage),
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = Color.White
        )
    }
}
