package com.last.ui.activity3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.last.LastApplication
import com.last.databinding.Activity3Binding

class Activity3 : AppCompatActivity() {

    private lateinit var binding: Activity3Binding
    private val app by lazy { application as LastApplication }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = Activity3Binding.inflate(layoutInflater)
        setContentView(binding.root)

        val clickedItem = intent.getStringExtra("CLICKED_ITEM") ?: ""
        val displayText = app.appModule.textProvider.getClickedItemText(clickedItem)
        binding.tvResult.text = displayText
    }
}