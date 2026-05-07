package com.smart.emergency.app.data

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat

object NotificationHelper {

    private const val CHANNEL_ID = "emergency_channel"
    private const val CHANNEL_NAME = "Emergency Alerts"
    private var notificationId = 0

    fun createNotificationChannel(context: Context) {
        val channel = NotificationChannel(
            CHANNEL_ID,
            CHANNEL_NAME,
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Emergency response notifications"
            enableVibration(true)
        }
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE)
                as NotificationManager
        manager.createNotificationChannel(channel)
    }

    fun sendEmergencyNotification(
        context: Context,
        title: String,
        severity: String,
        location: String
    ) {
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE)
                as NotificationManager

        val emoji = when (severity) {
            "Critical" -> "🔴"
            "Moderate" -> "🟡"
            else -> "🟢"
        }

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_alert)
            .setContentTitle("$emoji $severity Emergency Reported")
            .setContentText("$title — $location")
            .setPriority(
                when (severity) {
                    "Critical" -> NotificationCompat.PRIORITY_MAX
                    "Moderate" -> NotificationCompat.PRIORITY_HIGH
                    else -> NotificationCompat.PRIORITY_DEFAULT
                }
            )
            .setAutoCancel(true)
            .build()

        manager.notify(notificationId++, notification)
    }
}