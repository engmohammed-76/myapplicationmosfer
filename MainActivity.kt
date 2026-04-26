package com.example.myapplicationmosfer

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnBook = findViewById<Button>(R.id.btnBook)
        val btnView = findViewById<Button>(R.id.btnView)

        btnBook.setOnClickListener {
            startActivity(Intent(this, BookActivity::class.java))
        }

        btnView.setOnClickListener {
            startActivity(Intent(this, ListActivity::class.java))
        }
    }
}