package com.last.robots

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import com.last.R

class Activity3Robot {

    fun verifyDisplayedText(expectedText: String): Activity3Robot {
        onView(withId(R.id.tvResult))
            .check(matches(withText(expectedText)))
        return this
    }
}