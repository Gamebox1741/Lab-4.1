package com.last.ui

import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.last.robots.Activity1Robot
import com.last.robots.Activity2Robot
import com.last.robots.Activity3Robot
import com.last.ui.activity1.Activity1
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainFlowTest {

    @Test
    fun completeFlowFromActivity1ToActivity3() {
        // Start Activity1
        ActivityScenario.launch(Activity1::class.java)

        // Activity1: Enter number and submit
        Activity1Robot()
            .enterNumber("3")
            .clickSubmit()

        // Wait for loading
        Thread.sleep(1500)

        // Activity2: Verify items and click second item
        Activity2Robot()
            .verifyItemCount(3)
            .verifyItemTextAtPosition(0, "Item 1")
            .verifyItemTextAtPosition(1, "Item 2")
            .verifyItemTextAtPosition(2, "Item 3")
            .clickItemAtPosition(1) // Click "Item 2"

        // Activity3: Verify displayed text
        Activity3Robot()
            .verifyDisplayedText("You clicked Item 2")
    }
}