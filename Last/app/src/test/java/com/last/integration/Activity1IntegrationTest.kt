package com.last.integration

import android.content.Intent
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.matcher.IntentMatchers.*
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.last.ui.activity1.Activity1
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.annotation.Config
import org.robolectric.annotation.LooperMode
import org.hamcrest.CoreMatchers.allOf

@RunWith(AndroidJUnit4::class)
@Config(sdk = [34])
@LooperMode(LooperMode.Mode.PAUSED)
class Activity1IntegrationTest {

    @Before
    fun setup() {
        Intents.init()
    }

    @After
    fun tearDown() {
        Intents.release()
    }

    @Test
    fun buttonClick_passesNumberToActivity2() {
        // Given
        val activity = Robolectric.buildActivity(Activity1::class.java).setup().get()
        val number = "5"

        // When
        onView(withId(com.last.R.id.etNumber))
            .perform(typeText(number), closeSoftKeyboard())
        onView(withId(com.last.R.id.btnSubmit)).perform(click())

        // Then
        Intents.intended(
            allOf(
                hasComponent(com.last.ui.activity2.Activity2::class.java.name),
                hasExtra("ITEM_COUNT", 5)
            )
        )
    }
}