package com.example.lab_checkin_checkout

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private var studentCount = 0
    private lateinit var countText: TextView
    private lateinit var checkInBtn: Button
    private lateinit var checkOutBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        countText = findViewById(R.id.countText)
        checkInBtn = findViewById(R.id.checkInBtn)
        checkOutBtn = findViewById(R.id.checkOutBtn)

        updateCount()

        checkInBtn.setOnClickListener {
            studentCount++
            updateCount()
            Toast.makeText(this, "Checked In", Toast.LENGTH_SHORT).show()
        }

        checkOutBtn.setOnClickListener {
            if (studentCount > 0) {
                studentCount--
                updateCount()
                Toast.makeText(this, "Checked Out", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "No students inside!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun updateCount() {
        countText.text = "Students Inside: $studentCount"
    }
}
