package com.samuelhallman.goldenshire

import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity


class CheckboxActivity : AppCompatActivity() {
    private lateinit var textView: TextView
    private lateinit var button: Button
    private var countDownTimer: CountDownTimer? = null
    private var timeLeftInMillis: Long = 10000
    private var isTimerRunning = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkbox)

        textView = findViewById<TextView>(R.id.textView)
        button = findViewById<Button>(R.id.buttonReset)

        updateCountDownText()
        button.text = "Start"

        button.setOnClickListener {
            if (isTimerRunning) {
                stopTimer()
            } else {
                startTimer()
            }
        }
    }

    private fun startTimer() {
        countDownTimer = object : CountDownTimer(timeLeftInMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeLeftInMillis = millisUntilFinished
                updateCountDownText()
            }
            override fun onFinish() {
                isTimerRunning = false
                timeLeftInMillis = 10000
                updateCountDownText()
                button.text = "Start"
                textView.text = "Done!"
            }
        }.start()

        isTimerRunning = true
        button.text = "Stop"
    }

    private fun stopTimer() {
        countDownTimer?.cancel()
        isTimerRunning = false
        button.text = "Start"
    }

    private fun updateCountDownText() {
        val seconds = (timeLeftInMillis / 1000).toInt()
        textView.text = "seconds remaining: $seconds"
    }

    override fun onDestroy() {
        super.onDestroy()
        countDownTimer?.cancel()
    }
}