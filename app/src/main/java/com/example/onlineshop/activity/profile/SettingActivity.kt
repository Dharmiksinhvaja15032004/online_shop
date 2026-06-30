package com.example.onlineshop.activity.profile

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.onlineshop.R
import com.example.onlineshop.activity.featucher.NotificationActivity
import com.example.onlineshop.databinding.ActivitySettingBinding

class SettingActivity : AppCompatActivity() {
    lateinit var binding: ActivitySettingBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySettingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.include.appbarText.setText("Setting")
        binding.notification.setOnClickListener { setNotificationOnClick() }
        binding.addaddress.setOnClickListener { setAddAddressOnClick() }
        binding.language.setOnClickListener { setLanguageOnClick() }
        binding.about.setOnClickListener { setAboutOnClick() }
        binding.include.backButtton.setOnClickListener { backOnClick()  }
    }

    fun backOnClick() {
        finish()
    }

    fun setAboutOnClick() {

    }

    fun setLanguageOnClick() {

    }

    fun setAddAddressOnClick() {
        val intent = Intent(this, AddAddressActivity::class.java)
        startActivity(intent)
    }

    fun setNotificationOnClick() {
        val intent = Intent(this, NotificationActivity::class.java)
        startActivity(intent)
    }
}