package com.example.test_kotlin

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log
import android.widget.Toast

class ProfileService : Service() {

    // Called when startService() is invoked
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {

        // Retrieve data sent from Activity
        val name = intent?.getStringExtra("name")
        val email = intent?.getStringExtra("email")

        // Simulate background saving process
        Log.d("PROFILE", "Saving $name - $email in the backgorund")


        // Inform the user that background work happened
        Toast.makeText(
            this,
            "Profile saved in the backgound",
            Toast.LENGTH_SHORT
        ).show()

        // Service will not restart if system kills it
        return START_NOT_STICKY
    }

    // Service will not restart if system kills it
    override fun onBind(intent: Intent): IBinder? = null
}