package com.samuelhallman.goldenshire

import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity


class CheckboxActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkbox)

        val textView = findViewById<TextView>(R.id.textView)
        val buttonReset = findViewById<Button>(R.id.buttonReset).setOnClickListener {
            object : CountDownTimer(10000, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    textView.text = "seconds remaining: " + millisUntilFinished / 1000
                }

                override fun onFinish()  {
                    textView.text = "Done!"
                }
            }.start()
        }
    }
}