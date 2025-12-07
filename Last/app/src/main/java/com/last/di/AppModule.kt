package com.last.di

import android.content.Context
import androidx.test.espresso.idling.CountingIdlingResource
import com.last.data.repository.ItemRepository
import com.last.data.repository.ItemRepositoryImpl
import com.last.ui.common.TextProvider

class AppModule(
    context: Context,
    idlingResource: CountingIdlingResource? = null
) {
    val textProvider = TextProvider(context)
    val itemRepository = ItemRepositoryImpl(idlingResource)
}