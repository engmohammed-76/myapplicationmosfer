package com.example.myapplicationmosfer

import android.os.Bundle
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListActivity : AppCompatActivity() {

    lateinit var db: DBHelper
    lateinit var adapter: AppointmentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        db = DBHelper(this)

        val recycler = findViewById<RecyclerView>(R.id.recyclerView)
        val etSearch = findViewById<EditText>(R.id.etSearch)

        recycler.layoutManager = LinearLayoutManager(this)

        val list = db.getAllData()
        adapter = AppointmentAdapter(list)
        recycler.adapter = adapter

        etSearch.setOnKeyListener { _, _, _ ->
            val filtered = db.search(etSearch.text.toString())
            adapter.updateList(filtered)
            false
        }
    }
}