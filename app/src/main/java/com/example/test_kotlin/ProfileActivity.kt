package com.example.test_kotlin

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class ProfileActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Connect this Activity to the XML UI layout
        setContentView(R.layout.activity_main)

        // Get references to UI elements
        val name = findViewById<EditText>(R.id.name_field)
        val email = findViewById<EditText>(R.id.email_field)
        val saveBtn = findViewById<Button>(R.id.save_button)

        // When user clicks the Save button
        saveBtn.setOnClickListener {

            // Create an Intent to start the background Service
            val intent = Intent(this, ProfileService::class.java)

            // Attach user input data so the Service can access it
            intent.putExtra("name", name.text.toString())
            intent.putExtra("email", email.text.toString())

            // Start the Service (background task)
            startService(intent)

            // Send a broadcast event that profile was saved
            // Any BroadcastReceiver listening will react
            sendBroadcast(Intent("Profile Save!"));
        }
    }
}

