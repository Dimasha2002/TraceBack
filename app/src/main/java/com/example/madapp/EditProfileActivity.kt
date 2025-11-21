package com.example.madapp

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class EditProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        setupClickListeners()
        setupBackNavigation()
        setupBottomNavigation()
    }

    private fun setupClickListeners() {
        val btnUpdate = findViewById<TextView>(R.id.btn_update)
        btnUpdate?.setOnClickListener {
            // Navigate back to profile after update
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun setupBackNavigation() {
        val backArrow = findViewById<ImageView>(R.id.back_arrow)
        backArrow?.setOnClickListener {
            onBackPressed()
        }
    }

    private fun setupBottomNavigation() {
        // Home button
        val homeButton = findViewById<LinearLayout>(R.id.home_nav)
        homeButton?.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }

        // Notification button
        val notificationButton = findViewById<LinearLayout>(R.id.notification_nav)
        notificationButton?.setOnClickListener {
            val intent = Intent(this, NotificationActivity::class.java)
            startActivity(intent)
        }

        // Profile button
        val profileButton = findViewById<LinearLayout>(R.id.profile_nav)
        profileButton?.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }
}