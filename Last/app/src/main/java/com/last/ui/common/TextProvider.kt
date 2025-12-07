package com.last.ui.common

import android.content.Context
import com.last.R

class TextProvider(private val context: Context) {

    fun getItemText(position: Int): String {
        return context.getString(R.string.item_text, position)
    }

    fun getClickedItemText(itemText: String): String {
        return context.getString(R.string.you_clicked, itemText)
    }
}