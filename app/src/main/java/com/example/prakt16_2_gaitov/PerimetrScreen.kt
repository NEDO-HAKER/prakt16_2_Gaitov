package com.example.prakt16_2_gaitov

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class PerimetrScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perimetr_screen)

        val resultView = findViewById<TextView>(R.id.p)
        val figureView = findViewById<TextView>(R.id.figure)

        val resultValue = intent.getStringExtra("p")
        val figureName = intent.getStringExtra("figure")

        resultView.text = resultValue
        figureView.text = figureName
    }
}