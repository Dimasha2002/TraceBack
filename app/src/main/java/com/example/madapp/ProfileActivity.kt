package com.example.madapp

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        setupClickListeners()
        setupBackNavigation()
        setupBottomNavigation()
    }

    private fun setupClickListeners() {
        // Edit profile button
        val editButton = findViewById<TextView>(R.id.textView) // Edit text
        val editIcon = findViewById<ImageView>(R.id.imageView) // Edit icon

        val editClickListener = {
            val intent = Intent(this, EditProfileActivity::class.java)
            startActivity(intent)
        }

        editButton?.setOnClickListener { editClickListener() }
        editIcon?.setOnClickListener { editClickListener() }

        // Logout button
        val logoutButton = findViewById<TextView>(R.id.logout_button)
            ?: findViewById<LinearLayout>(R.id.logout_section)?.getChildAt(0) as? TextView

        logoutButton?.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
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

        // Profile button (already selected)
        val profileButton = findViewById<LinearLayout>(R.id.profile_nav)
        profileButton?.setOnClickListener {
            // Already on profile, do nothing or refresh
        }
    }
}