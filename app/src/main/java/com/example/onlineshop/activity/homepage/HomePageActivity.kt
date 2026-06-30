package com.example.onlineshop.activity.homepage

import android.content.Intent
import android.os.Bundle
import android.text.SpannableString
import android.text.style.UnderlineSpan
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.onlineshop.R
import com.example.onlineshop.activity.featucher.NotificationActivity
import com.example.onlineshop.activity.homepage.fragments.HomeFragment
import com.example.onlineshop.activity.homepage.fragments.OrderFragment
import com.example.onlineshop.activity.profile.ProfileActivity
import com.example.onlineshop.activity.profile.UserProfileActivity
import com.example.onlineshop.databinding.ActivityHomePageBinding


class HomePageActivity : AppCompatActivity() {
    lateinit var binding: ActivityHomePageBinding
    val manager = supportFragmentManager
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomePageBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        fragmentOne()
        binding.bottomNavView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.home -> {
                    setHomePage()
                }
                R.id.add -> {
                    setAddPage()
                }
                R.id.order -> {
                    setOrderPage()
                }
                else -> false
            }
        }
    }
    fun fragmentOne(){
        val transection = manager.beginTransaction()
        val fragment = HomeFragment()
        transection.replace(R.id.fragment,fragment)
        transection.commit()
    }
    fun fragmentrTwo(){
        val transection = manager.beginTransaction()
        val fragment = OrderFragment()
        transection.replace(R.id.fragment,fragment)
        transection.commit()
    }
    fun setOrderPage(): Boolean {
        fragmentrTwo()
        return true
    }

    fun setAddPage(): Boolean {
        return true
    }

    fun setHomePage(): Boolean {
        fragmentOne()
        return true
    }

}