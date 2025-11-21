package com.example.madapp

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class ViewItemActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_item)

        setupBackNavigation()
        setupBottomNavigation()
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