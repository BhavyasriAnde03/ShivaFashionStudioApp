package com.example.shivafashionstudio

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.content.Intent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)


        // Delay for 5 seconds (5000 milliseconds)
        Handler(Looper.getMainLooper()).postDelayed({

            val intent = Intent(this@SplashActivity, Home::class.java)
            startActivity(intent)
            finish() // Close SplashActivity

        }, 2000)
    }
}