package com.example.nsplanner

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class StationsloopApplication : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}