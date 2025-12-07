package com.last.robots

import androidx.recyclerview.widget.RecyclerView
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers.*
import com.last.R
import org.hamcrest.Matchers


class Activity2Robot {

    fun verifyItemCount(expectedCount: Int): Activity2Robot {
        onView(withId(R.id.recyclerView))
            .check(matches(Matchers.allOf(
                hasMinimumChildCount(expectedCount),
                hasChildCount(expectedCount)
            )))
        return this
    }

    fun clickItemAtPosition(position: Int): Activity2Robot {
        onView(withId(R.id.recyclerView))
            .perform(RecyclerViewActions.actionOnItemAtPosition<RecyclerView.ViewHolder>(
                position, click()
            ))
        return this
    }

    fun verifyItemTextAtPosition(position: Int, expectedText: String): Activity2Robot {
        onView(withId(R.id.recyclerView))
            .perform(RecyclerViewActions.scrollToPosition<RecyclerView.ViewHolder>(position))
        onView(withText(expectedText)).check(matches(isDisplayed()))
        return this
    }
}