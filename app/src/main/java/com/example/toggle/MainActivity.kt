package com.example.toggle

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.ToggleButton
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var toggleButton: ToggleButton
    lateinit var textView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        toggleButton = findViewById(R.id.toggleButton)
        textView = findViewById(R.id.textView)

        toggleButton.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                textView.visibility = View.VISIBLE
            } else {
                textView.visibility = View.GONE
            }

        }
    }
}
