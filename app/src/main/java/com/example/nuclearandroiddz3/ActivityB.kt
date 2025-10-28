package com.example.nuclearandroiddz3

import android.content.Intent
import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.toColorInt
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class ActivityB : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )
        enableEdgeToEdge()
        setContentView(R.layout.activity_b)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val constraintLayoutBackground: ConstraintLayout = findViewById(R.id.main)
        val inheritedColorString: String? = intent.getStringExtra("COLOR_HEX_TEXT")
        println(inheritedColorString)

        if (!inheritedColorString.isNullOrEmpty()) {
            try {
                val color = inheritedColorString.toColorInt()
                constraintLayoutBackground.setBackgroundColor(color)
            } catch (e: IllegalArgumentException) {
                println(e)
            }
        }

        val buttonOpenActivityC: Button = findViewById(R.id.open_activityС)

        buttonOpenActivityC.setOnClickListener {
            val intent = Intent(this, ActivityC::class.java)
            startActivity(intent)
        }
    }
}
