package com.example.madapp

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.ScrollView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        setupClickListeners()
        setupBottomNavigation()
    }

    private fun setupClickListeners() {
        // Plus icon click - navigate to post item
        val plusIcon = findViewById<LinearLayout>(R.id.plus_section)
        plusIcon?.setOnClickListener {
            val intent = Intent(this, PostItemActivity::class.java)
            startActivity(intent)
        }

        // Black wallet item click - navigate to view item
        // Since the layout doesn't have specific IDs for items,
        // we'll add a general approach to handle item clicks
        val scrollView = findViewById<ScrollView>(R.id.items_scroll_view)
        val itemsContainer = scrollView?.getChildAt(0) as? LinearLayout

        // Add click listeners to all item containers
        itemsContainer?.let { container ->
            for (i in 0 until container.childCount) {
                val itemView = container.getChildAt(i)
                if (itemView is LinearLayout) {
                    itemView.setOnClickListener {
                        val intent = Intent(this, ViewItemActivity::class.java)
                        startActivity(intent)
                    }
                }
            }
        }
    }

    private fun setupBottomNavigation() {
        // Home button (already selected)
        val homeButton = findViewById<LinearLayout>(R.id.home_nav)
        homeButton?.setOnClickListener {
            // Already on home, do nothing or refresh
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