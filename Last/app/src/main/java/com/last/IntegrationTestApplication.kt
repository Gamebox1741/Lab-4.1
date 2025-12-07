package com.last

import android.app.Application
import com.last.di.AppModule

class IntegrationTestApplication : Application() {

    lateinit var appModule: AppModule

    override fun onCreate() {
        super.onCreate()
        appModule = AppModule(this)
    }
}