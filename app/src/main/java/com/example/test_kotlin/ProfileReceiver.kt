package com.example.test_kotlin

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class ProfileReceiver : BroadcastReceiver() {

    // Triggered automatically when the broadcast is received
    override fun onReceive(context: Context, intent: Intent) {

        // Show confirmation that broadcast worked
        Toast.makeText(context, "Broadcast: Profile Saved!", Toast.LENGTH_SHORT).show()
    }
}