package com.last.robots

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.last.R

class Activity1Robot {

    fun enterNumber(number: String): Activity1Robot {
        onView(withId(R.id.etNumber))
            .perform(typeText(number), closeSoftKeyboard())
        return this
    }

    fun clickSubmit(): Activity1Robot {
        onView(withId(R.id.btnSubmit)).perform(click())
        return this
    }
}