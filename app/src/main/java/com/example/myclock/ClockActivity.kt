package com.example.myclock

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class ClockActivity : AppCompatActivity() {

    private lateinit var textClock: TextView
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clock)

        textClock = findViewById(R.id.textClock)

        val runnable = object : Runnable {
            override fun run() {
                val time = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
                textClock.text = time
                handler.postDelayed(this, 1000)
            }
        }

        handler.post(runnable)
    }
}