package com.example.madapp

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class OnboardingScreen1Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding_screen1)

        val btnNext = findViewById<TextView>(R.id.btn_next1)
        btnNext.setOnClickListener {
            val intent = Intent(this, OnboardingScreen2Activity::class.java)
            startActivity(intent)
            finish()
        }
    }
}