package com.example.onlineshop.activity.profile

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.onlineshop.R
import com.example.onlineshop.activity.auth.WelcomeActivity
import com.example.onlineshop.activity.homepage.HomePageActivity
import com.example.onlineshop.activity.supabase.userData.UserData
import com.example.onlineshop.activity.supabase.userData.UserDataModel
import com.example.onlineshop.databinding.ActivityProfileBinding
import kotlinx.coroutines.launch

class ProfileActivity : AppCompatActivity() {
    lateinit var binding: ActivityProfileBinding
    lateinit var userData : UserDataModel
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
        lifecycleScope.launch {
            fatchData()
            setData()
        }
        binding.include.appbarText.setText("Manage Profile")
        binding.include.backButtton.setOnClickListener { backOnClick() }
        binding.contact.setOnClickListener { contactOnClick() }
        binding.setting.setOnClickListener { settingOnClick() }
        binding.paymentMethod.setOnClickListener { paymentMethodOnClick() }
        binding.profile.setOnClickListener { profileOnClick() }
        binding.logout.setOnClickListener {
            binding.progressBar.visibility = View.VISIBLE
            logoutOnClick()
            binding.progressBar.visibility = View.GONE
        }
    }

    fun logoutOnClick() {
        val sharedPref = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)
        val editor = sharedPref.edit()
        editor.putBoolean("isLogin", false)
        editor.apply()
        val intent = Intent(this, WelcomeActivity::class.java)
        startActivity(intent)
    }
    fun setData() {
        if (!userData.name.isEmpty()){
            binding.textNameProfile.setText(userData.name)
            binding.textEmailProfile.setText(userData.email)
        }
    }

    private suspend fun fatchData() {
        userData = UserData().fatchData()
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