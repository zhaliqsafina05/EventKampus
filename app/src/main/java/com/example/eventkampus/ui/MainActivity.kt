package com.example.eventkampus.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.example.eventkampus.R
import com.example.eventkampus.data.EventRepository

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView = findViewById<ListView>(R.id.listView)

        val events = EventRepository.getEvents()

        val namaEvents = events.map { event -> event.namaEvent }

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, namaEvents)

        listView.adapter = adapter
    }
}