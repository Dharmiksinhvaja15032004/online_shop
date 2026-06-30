package com.example.onlineshop.activity.auth

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.onlineshop.R
import com.example.onlineshop.activity.auth.login.LoginActivity
import com.example.onlineshop.activity.auth.register.RegisterActivity
import com.example.onlineshop.databinding.ActivityWelcomeBinding

class WelcomeActivity : AppCompatActivity() {
    lateinit var binding: ActivityWelcomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityWelcomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.login.setOnClickListener { setLoginOnClick() }
        binding.signup.setOnClickListener { setRegisterOnClick() }
    }

    fun setRegisterOnClick() {
        val intent = Intent(this, RegisterActivity::class.java)
        startActivity(intent)
    }

    fun setLoginOnClick() {
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
    }
}