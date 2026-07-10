package com.example.onlineshop.activity.profile

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.onlineshop.R
import com.example.onlineshop.activity.supabase.userData.UserData
import com.example.onlineshop.activity.supabase.userData.UserDataModel
import com.example.onlineshop.activity.viewModel.ShardView
import com.example.onlineshop.databinding.ActivityStorePaymentMethodBinding
import kotlinx.coroutines.launch

class StorePaymentMethodActivity : AppCompatActivity() {
    lateinit var binding: ActivityStorePaymentMethodBinding

    lateinit var userData : UserDataModel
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
        lifecycleScope.launch {
            fatchData()
            setData()
        }

        binding.include.backButtton.setOnClickListener { backOnClick() }
        binding.include.appbarText.setText("Store Payment Method")
        binding.submit.setOnClickListener {
            binding.progressBar.visibility = View.VISIBLE
            submitOnClick()
            binding.progressBar.visibility = View.GONE
        }
    }

    fun submitOnClick() {
        if (binding.cardnumberText.text.toString().isEmpty() || binding.upiidText.text.toString().isEmpty()){
            if (binding.cardnumberText.text.toString().isEmpty()){
                binding.cardnumberText.setError("Enter Card Number")
            }else if (binding.upiidText.text.toString().isEmpty()){
                binding.upiidText.setError("Enter UPI ID")
            }
        }else {
            val userData = UserDataModel(
                email = ShardView.email,
                card = binding.cardnumberText.text.toString(),
                upi = binding.upiidText.text.toString()
            )
            lifecycleScope.launch {
                UserData().updateData(userData)
            }
        }
    }

    fun backOnClick() {
        finish()
    }
    fun setData() {
        if (!userData.name.isEmpty()){
            binding.upiidText.setText(userData.upi)
            binding.cardnumberText.setText(userData.card)
        }
    }

    private suspend fun fatchData() {
        userData = UserData().fatchData()
    }
}