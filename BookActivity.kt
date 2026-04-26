package com.example.myapplicationmosfer

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R

class BookActivity : AppCompatActivity() {

    lateinit var db: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book)

        db = DBHelper(this)

        val etName = findViewById<EditText>(R.id.etName)
        val etDate = findViewById<EditText>(R.id.etDate)
        val etTime = findViewById<EditText>(R.id.etTime)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val spDoctor = findViewById<Spinner>(R.id.spDoctor)

        val doctors = arrayOf("Dr. Ahmed", "Dr. Sara", "Dr. Ali")
        spDoctor.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, doctors)

        btnSave.setOnClickListener {
            val result = db.insertData(
                etName.text.toString(),
                spDoctor.selectedItem.toString(),
                etDate.text.toString(),
                etTime.text.toString()
            )

            if (result) {
                Toast.makeText(this, "Appointment Saved", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show()
            }
        }
    }
}