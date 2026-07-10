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
import com.example.onlineshop.databinding.ActivityContactBinding
import kotlinx.coroutines.launch

class ContactActivity : AppCompatActivity() {
    lateinit var binding: ActivityContactBinding

    lateinit var userData : UserDataModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityContactBinding.inflate(layoutInflater)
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
        binding.include.appbarText.setText("Contect")
        binding.include.backButtton.setOnClickListener { backOnClick() }
        binding.submit.setOnClickListener {
            binding.progressBar.visibility = View.VISIBLE
            submitOnClick()
            binding.progressBar.visibility = View.GONE
        }
    }

    fun submitOnClick() {
        if (binding.emailText.text.toString().isEmpty() || binding.NumberText.text.toString().isEmpty()){
            if (binding.emailText.text.toString().isEmpty()){
                binding.emailText.setError("Enter Email")
            }else if (binding.NumberText.text.toString().isEmpty()){
                binding.NumberText.setError("Enter Number")
            }
        }else{
            val userData = UserDataModel(
                email = binding.emailText.text.toString(),
                phoneNumber = binding.NumberText.text.toString()
            )
            lifecycleScope.launch {
                UserData().updateData(userData)
            }
        }
    }

    fun setData() {
        if (!userData.name.isEmpty()){
            binding.emailText.setText(userData.email)
            binding.NumberText.setText(userData.phoneNumber)
        }
    }

    private suspend fun fatchData() {
        userData = UserData().fatchData()
    }

    fun backOnClick() {
        finish()
    }
}