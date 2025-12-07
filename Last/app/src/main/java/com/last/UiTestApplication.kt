package com.last

import android.app.Application
import androidx.test.espresso.idling.CountingIdlingResource
import com.last.di.AppModule

class UiTestApplication : Application() {

    lateinit var appModule: AppModule
    val idlingResource = CountingIdlingResource("UiTestIdlingResource")

    override fun onCreate() {
        super.onCreate()
        appModule = AppModule(this, idlingResource)
    }
}