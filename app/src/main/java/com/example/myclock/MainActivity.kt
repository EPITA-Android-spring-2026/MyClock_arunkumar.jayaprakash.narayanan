package com.example.myclock

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnClock = findViewById<Button>(R.id.btnClock)
        val btnAlarm = findViewById<Button>(R.id.btnAlarm)

        btnClock.setOnClickListener {
            startActivity(Intent(this, ClockActivity::class.java))
        }

        btnAlarm.setOnClickListener {
            startActivity(Intent(this, AlarmActivity::class.java))
        }
    }
}