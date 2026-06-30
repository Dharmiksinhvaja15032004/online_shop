package com.example.onlineshop.activity.profile

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.onlineshop.R
import com.example.onlineshop.databinding.ActivityStorePaymentMethodBinding

class StorePaymentMethodActivity : AppCompatActivity() {
    lateinit var binding: ActivityStorePaymentMethodBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityStorePaymentMethodBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.include.backButtton.setOnClickListener { backOnClick() }
        binding.include.appbarText.setText("Store Payment Method")
    }

    fun backOnClick() {
        finish()
    }
}