package com.example.nsplanner.di.builders

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.os.Build
import android.provider.Settings
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.core.app.NotificationCompat
import com.example.nsplanner.MainActivity
import com.example.nsplanner.R

object NotificationBuilder {

    fun sendNotification(context: Context, title: String, text: String): Boolean {
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        val notificationIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }

        val pendingIntent: PendingIntent?

        try{
            pendingIntent = PendingIntent.getActivity(context, 0, notificationIntent, PendingIntent.FLAG_IMMUTABLE)
        }catch (ex: Exception){
            Log.d(this.javaClass.name, "Using this builder requires users to use API level 23.\n${ex.stackTrace}")
            return false
        }

        val icon: Bitmap?

        try {
            icon = BitmapFactory.decodeResource(context.resources, R.drawable.ic_baseline_route_24)
        }catch (ex: Exception){
            Log.d(this.javaClass.name, "Could not find any icons with these resources.\n${ex.stackTrace}")
            return false
        }


        val notification = NotificationCompat.Builder(context, "default")
            .setContentTitle(title)
            .setContentText(text)
            .setSmallIcon(R.drawable.ic_baseline_route_24)
            .setLargeIcon(icon)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setLights(Color.WHITE, 2000, 3000)
            .setSound(Settings.System.DEFAULT_NOTIFICATION_URI)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .build()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "default",
                "Default",
                NotificationManager.IMPORTANCE_HIGH
            )
            notificationManager.createNotificationChannel(channel)
        }

        notificationManager.notify(0, notification)
        return true
    }


}