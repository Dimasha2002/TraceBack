package com.example.madapp

import android.content.Intent
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

open class BaseActivity : AppCompatActivity() {

    protected fun setupBottomNavigation(currentActivity: String) {
        // Home button
        val homeButton = findViewById<LinearLayout>(R.id.home_nav)
        homeButton?.setOnClickListener {
            if (currentActivity != "home") {
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
            }
        }

        // Notification button
        val notificationButton = findViewById<LinearLayout>(R.id.notification_nav)
        notificationButton?.setOnClickListener {
            if (currentActivity != "notification") {
                val intent = Intent(this, NotificationActivity::class.java)
                startActivity(intent)
            }
        }

        // Profile button
        val profileButton = findViewById<LinearLayout>(R.id.profile_nav)
        profileButton?.setOnClickListener {
            if (currentActivity != "profile") {
                val intent = Intent(this, ProfileActivity::class.java)
                startActivity(intent)
            }
        }
    }
}