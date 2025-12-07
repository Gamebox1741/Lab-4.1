package com.last

import androidx.test.espresso.idling.CountingIdlingResource
import com.last.data.repository.ItemRepositoryImpl
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
@ExperimentalCoroutinesApi
class ItemRepositoryTest {

    private lateinit var repository: ItemRepositoryImpl

    @Before
    fun setup() {
        repository = ItemRepositoryImpl()
    }

    @Test
    fun loadItems_generatesCorrectNumberOfItems() {
        // Given
        val count = 5
        val latch = CountDownLatch(1)
        var loadedItems: List<com.last.data.model.ListItem>? = null

        // When
        repository.loadItems(count) { items ->
            loadedItems = items
            latch.countDown()
        }

        // Then
        latch.await(2, TimeUnit.SECONDS)
        assertEquals(count, loadedItems?.size)
        assertEquals("Item 1", loadedItems?.get(0)?.text)
        assertEquals("Item 5", loadedItems?.get(4)?.text)
    }

    @Test
    fun cancelLoading_stopsLoading() {
        // Given
        val count = 5
        var callbackCalled = false

        // When
        repository.loadItems(count) {
            callbackCalled = true
        }
        repository.cancelLoading()

        // Then
        Thread.sleep(1500) // Wait more than the delay
        assertTrue(!callbackCalled)
    }
}