package com.example.onlineshop.activity.splash

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.example.onlineshop.R
import com.example.onlineshop.activity.MainActivity
import com.example.onlineshop.activity.auth.WelcomeActivity
import com.example.onlineshop.activity.homepage.HomePageActivity
import com.example.onlineshop.activity.viewModel.ShardView

class SplashScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash_screen)
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        val sharedPref = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)
        val isLogin = sharedPref.getBoolean("isLogin", false)
        val email = sharedPref.getString("email", "")
        ShardView().fatchEmail(email.toString())
        if (isLogin) {
            Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, HomePageActivity::class.java)
            startActivity(intent)
            finish()
        }, 2000)
        } else {
            Handler(Looper.getMainLooper()).postDelayed({
                val intent = Intent(this, WelcomeActivity::class.java)
                startActivity(intent)
                finish()
            }, 2000)
        }
    }
}