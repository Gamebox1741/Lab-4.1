package com.last.ui.activity2

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.last.LastApplication
import com.last.data.model.ListItem
import com.last.databinding.Activity2Binding
import com.last.ui.activity2.adapter.ItemsAdapter
import com.last.ui.activity3.Activity3

class Activity2 : AppCompatActivity() {

    private lateinit var binding: Activity2Binding
    private lateinit var adapter: ItemsAdapter
    private val app by lazy { application as LastApplication }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = Activity2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        val count = intent.getIntExtra("ITEM_COUNT", 0)

        adapter = ItemsAdapter { item ->
            val intent = Intent(this, Activity3::class.java).apply {
                putExtra("CLICKED_ITEM", item.text)
            }
            startActivity(intent)
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        // Load items asynchronously
        app.appModule.itemRepository.loadItems(count) { items ->
            adapter.submitList(items)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        app.appModule.itemRepository.cancelLoading()
    }
}