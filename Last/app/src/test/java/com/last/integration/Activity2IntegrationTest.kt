package com.last.integration

import android.content.Intent
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.matcher.IntentMatchers.*
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.last.ui.activity2.Activity2
import org.junit.After
import org.hamcrest.CoreMatchers.allOf
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.annotation.Config
import org.robolectric.annotation.LooperMode

@RunWith(AndroidJUnit4::class)
@Config(sdk = [34])
@LooperMode(LooperMode.Mode.PAUSED)
class Activity2IntegrationTest {

    @Before
    fun setup() {
        Intents.init()
    }

    @After
    fun tearDown() {
        Intents.release()
    }

    @Test
    fun itemClick_passesItemTextToActivity3() {
        // Given
        val intent = Intent(ApplicationProvider.getApplicationContext(), Activity2::class.java)
        intent.putExtra("ITEM_COUNT", 3)
        val activity = Robolectric.buildActivity(Activity2::class.java, intent)
            .setup()
            .get()

        // Wait for items to load
        Thread.sleep(1500)

        // When
        onView(withText("Item 2")).perform(click())

        // Then
        Intents.intended(
            allOf(
                hasComponent(com.last.ui.activity3.Activity3::class.java.name),
                hasExtra("CLICKED_ITEM", "Item 2")
            )
        )
    }
}