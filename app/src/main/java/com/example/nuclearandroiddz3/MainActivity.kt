package com.example.nuclearandroiddz3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.graphics.Color
import android.os.Build
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout
import kotlin.random.Random
import androidx.core.graphics.toColorInt
import androidx.core.widget.doAfterTextChanged


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) {
            setShowWhenLocked(true)
            setTurnScreenOn(true)
        }

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val constraintLayoutBackground: ConstraintLayout = findViewById(R.id.main)
        val colorTextArea: EditText = findViewById(R.id.color_hex_text_area)
        val buttonGenerateColor: Button = findViewById(R.id.generate_color)
        val buttonOpenActivityB: Button = findViewById(R.id.open_activityB)


        colorTextArea.doAfterTextChanged { text ->
            val inputHexString = text?.toString() ?: ""

            try {
                if (inputHexString.matches(Regex("^#[0-9A-Fa-f]{6,8}$"))) {
                    val color = inputHexString.toColorInt()
                    constraintLayoutBackground.setBackgroundColor(color)
                } else if (inputHexString.isNotEmpty()) {
                    showToastMessage("Invalid HEX format or value!")
                }
            } catch (e: Exception) {
                showToastMessage("Error: $e")
            }
        }

        buttonGenerateColor.setOnClickListener {
            val randomizedColor = getColorHex(getRandomColor())
            colorTextArea.setText(randomizedColor)
            findViewById<ConstraintLayout>(R.id.main).setBackgroundColor(randomizedColor.toColorInt())
        }

        buttonOpenActivityB.setOnClickListener {
            val currentText = colorTextArea.text.toString()

            val intent = Intent(this, ActivityB::class.java).apply {
                putExtra("COLOR_HEX_TEXT", currentText)
            }
            startActivity(intent)
        }
    }

    private fun getRandomColor(): Int {
        return Color.rgb(
            Random.nextInt(256),
            Random.nextInt(256),
            Random.nextInt(256)
        )
    }

    private fun getColorHex(color: Int): String {
        val red = Color.red(color)
        val green = Color.green(color)
        val blue = Color.blue(color)

        return String.format("#%02X%02X%02X", red, green, blue)
    }

    fun showToastMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
