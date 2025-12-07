package com.last

import android.app.Application
import com.last.di.AppModule

class LastApplication : Application() {

    lateinit var appModule: AppModule

    override fun onCreate() {
        super.onCreate()
        appModule = AppModule(this)
    }
}