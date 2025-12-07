package com.last.ui.activity1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.last.databinding.Activity1Binding
import com.last.ui.activity2.Activity2

class Activity1 : AppCompatActivity() {

    private lateinit var binding: Activity1Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = Activity1Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {
            val count = binding.etNumber.text.toString().toIntOrNull() ?: 0
            if (count > 0) {
                val intent = Intent(this, Activity2::class.java).apply {
                    putExtra("ITEM_COUNT", count)
                }
                startActivity(intent)
            }
        }
    }
}