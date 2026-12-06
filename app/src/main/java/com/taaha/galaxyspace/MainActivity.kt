package com.taaha.galaxyspace

import android.os.Bundle
import android.content.Context
import android.widget.EditText
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("galaxy_space", Context.MODE_PRIVATE)
        val savedPin = prefs.getString("pin", null)

        val input = EditText(this).apply {
            hint = "Enter PIN"
            inputType = 2
        }

        val button = Button(this).apply {
            text = if (savedPin == null) "Create Space PIN" else "Unlock Space"
        }

        button.setOnClickListener {
            val pin = input.text.toString()
            if (pin.length < 4) {
                Toast.makeText(this, "PIN must be at least 4 digits", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (savedPin == null) {
                prefs.edit().putString("pin", pin).apply()
                Toast.makeText(this, "Space created", Toast.LENGTH_SHORT).show()
            } else if (pin == savedPin) {
                Toast.makeText(this, "Space unlocked", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Wrong PIN", Toast.LENGTH_SHORT).show()
            }
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            addView(input)
            addView(button)
        }

        setContentView(layout)
    }
}
