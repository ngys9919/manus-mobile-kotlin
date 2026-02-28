package com.cattodo

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Hide the action bar for a cleaner welcome screen look
        supportActionBar?.hide()

        val goButton: MaterialButton = findViewById(R.id.go_button)
        goButton.setOnClickListener {
            // Navigate to the HomeActivity
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            // Optional: finish() the MainActivity so the user can't go back to it
            // finish()
        }
    }
}
