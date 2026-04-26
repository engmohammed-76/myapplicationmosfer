package com.example.myapplicationmosfer

import android.content.*
import android.database.sqlite.*

class DBHelper(context: Context) :
    SQLiteOpenHelper(context, "HospitalDB", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE appointment(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, doctor TEXT, date TEXT, time TEXT)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {}

    fun insertData(name: String, doctor: String, date: String, time: String): Boolean {
        val db = writableDatabase
        val values = ContentValues()
        values.put("name", name)
        values.put("doctor", doctor)
        values.put("date", date)
        values.put("time", time)
        return db.insert("appointment", null, values) > 0
    }

    fun getAllData(): ArrayList<Appointment> {
        val list = ArrayList<Appointment>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM appointment", null)

        while (cursor.moveToNext()) {
            list.add(
                Appointment(
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4)
                )
            )
        }
        return list
    }

    fun search(name: String): ArrayList<Appointment> {
        val list = ArrayList<Appointment>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM appointment WHERE name LIKE '%$name%'", null)

        while (cursor.moveToNext()) {
            list.add(
                Appointment(
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4)
                )
            )
        }
        return list
    }
}