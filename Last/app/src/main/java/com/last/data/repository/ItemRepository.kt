package com.last.data.repository

import android.os.Handler
import android.os.Looper
import androidx.test.espresso.idling.CountingIdlingResource
import com.last.data.model.ListItem
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Timer
import kotlin.coroutines.CoroutineContext

interface ItemRepository {
    fun loadItems(count: Int, callback: (List<ListItem>) -> Unit)
    fun cancelLoading()
}

class ItemRepositoryImpl(
    private val idlingResource: CountingIdlingResource? = null
) : ItemRepository, CoroutineScope {

    override val coroutineContext: CoroutineContext = Dispatchers.IO
    private var timer: Timer? = null
    private val handler = Handler(Looper.getMainLooper())

    override fun loadItems(count: Int, callback: (List<ListItem>) -> Unit) {
        idlingResource?.increment()

        // Simulate async loading with 1 second delay
        handler.postDelayed({
            val items = (1..count).map { index ->
                ListItem(index, "Item $index")
            }
            callback(items)
            idlingResource?.decrement()
        }, 1000)
    }

    override fun cancelLoading() {
        handler.removeCallbacksAndMessages(null)
        idlingResource?.decrement()
    }
}