package com.example.outpost.app

import android.app.Application
import android.util.Log

class OutPost : Application() {
    override fun onCreate() {
        super.onCreate()
        Log.e("OutPost", "App Started")
    }
}