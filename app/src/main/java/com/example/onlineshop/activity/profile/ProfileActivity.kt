package com.example.onlineshop.activity.profile

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.onlineshop.R
import com.example.onlineshop.activity.homepage.HomePageActivity
import com.example.onlineshop.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity() {
    lateinit var binding: ActivityProfileBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.include.appbarText.setText("Manage Profile")
        binding.include.backButtton.setOnClickListener { backOnClick() }
        binding.contact.setOnClickListener { contactOnClick() }
        binding.setting.setOnClickListener { settingOnClick() }
        binding.paymentMethod.setOnClickListener { paymentMethodOnClick() }
        binding.profile.setOnClickListener { profileOnClick() }
    }

    fun backOnClick() {
        finish()
    }

    fun profileOnClick() {
        val intent = Intent(this,UserProfileActivity::class.java)
        startActivity(intent)
    }

    fun paymentMethodOnClick() {
        val intent = Intent(this,StorePaymentMethodActivity::class.java)
        startActivity(intent)
    }

    fun settingOnClick() {
        val intent = Intent(this,SettingActivity::class.java)
        startActivity(intent)
    }

    fun contactOnClick() {
        val intent = Intent(this,ContactActivity::class.java)
        startActivity(intent)
    }

}