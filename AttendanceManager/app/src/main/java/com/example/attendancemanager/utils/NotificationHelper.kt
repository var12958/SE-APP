package com.example.attendancemanager.utils

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.attendancemanager.R
import com.example.attendancemanager.data.TimeSlot

/**
 * Helper for showing period-end notifications with action buttons
 */
object NotificationHelper {
    
    private const val CHANNEL_ID = "attendance_notifications"
    private const val CHANNEL_NAME = "Attendance Notifications"
    private const val NOTIFICATION_ID_BASE = 1000
    
    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel(CHANNEL_ID, CHANNEL_NAME, importance).apply {
                description = "Notifications for attendance periods"
            }
            
            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager?
            notificationManager?.createNotificationChannel(channel)
        }
    }
    
    fun showPeriodEndNotification(
        context: Context,
        timeSlot: TimeSlot,
        notificationId: Int = NOTIFICATION_ID_BASE + timeSlot.periodNumber
    ) {
        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Period Ended - ${timeSlot.subject?.name ?: "Class"}")
            .setContentText("Mark your attendance for ${timeSlot.startTime} - ${timeSlot.endTime}")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_REMINDER)
            .setAutoCancel(true)
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText("${timeSlot.subject?.code ?: ""}\n${timeSlot.startTime} - ${timeSlot.endTime}")
            )
            // Add action buttons
            .addAction(0, "Present", null)
            .addAction(0, "Absent", null)
            .addAction(0, "PWC", null)
        
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager?
        notificationManager?.notify(notificationId, builder.build())
    }
}
