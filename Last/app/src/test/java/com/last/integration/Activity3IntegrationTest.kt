package com.last.integration

import android.content.Intent
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.last.ui.activity3.Activity3
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.annotation.Config

@RunWith(AndroidJUnit4::class)
@Config(sdk = [34])
class Activity3IntegrationTest {

    @Test
    fun displaysCorrectTextFromIntent() {
        // Given
        val intent = Intent(ApplicationProvider.getApplicationContext(), Activity3::class.java)
        intent.putExtra("CLICKED_ITEM", "Item 3")

        // When
        val activity = Robolectric.buildActivity(Activity3::class.java, intent)
            .setup()
            .get()

        // Then
        onView(withId(com.last.R.id.tvResult))
            .check(matches(withText("You clicked Item 3")))
    }
}