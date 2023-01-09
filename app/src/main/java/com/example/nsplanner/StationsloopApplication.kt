package com.example.nsplanner

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class StationsloopApplication : Application() {
    @Override
    override fun onCreate() {
        super.onCreate()
    }
}