package com.example.nuclearandroiddz3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.graphics.Color
import android.widget.Button
import android.widget.EditText
import androidx.constraintlayout.widget.ConstraintLayout

import kotlin.random.Random
import androidx.core.graphics.toColorInt
import androidx.core.widget.doAfterTextChanged


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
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
            try {
                text?.toString()?.takeIf {
                    it.matches(Regex("^#?[0-9A-Fa-f]{6,8}$"))
                }?.let { colorString ->
                    val color = colorString.toColorInt()
                    constraintLayoutBackground.setBackgroundColor(color)
                }
            } catch (e: IllegalArgumentException) {
                println(e)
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
}
