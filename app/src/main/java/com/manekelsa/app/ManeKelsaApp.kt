package com.manekelsa.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class ManeKelsaApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialize Firebase or other libraries here if needed
    }
}
