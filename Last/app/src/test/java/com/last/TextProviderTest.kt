package com.last

import androidx.test.core.app.ApplicationProvider
import com.last.ui.common.TextProvider
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class TextProviderTest {

    private lateinit var textProvider: TextProvider

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        textProvider = TextProvider(context)
    }

    @Test
    fun getItemText_returnsCorrectFormat() {
        // When
        val result = textProvider.getItemText(1)

        // Then
        assertEquals("Item 1", result)
    }

    @Test
    fun getClickedItemText_returnsCorrectFormat() {
        // When
        val result = textProvider.getClickedItemText("Item 5")

        // Then
        assertEquals("You clicked Item 5", result)
    }
}