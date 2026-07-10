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
import com.example.onlineshop.databinding.ActivityUserProfileBinding
import kotlinx.coroutines.launch

class UserProfileActivity : AppCompatActivity() {
    lateinit var binding: ActivityUserProfileBinding
    lateinit var userData : UserDataModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityUserProfileBinding.inflate(layoutInflater)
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
        binding.include.appbarText.setText("Profile")
        binding.include.backButtton.setOnClickListener { backOnClick() }

        binding.submit.setOnClickListener {
            lifecycleScope.launch {
                binding.progressBar.visibility = View.VISIBLE
                submitOnClick()
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    suspend fun submitOnClick() {
        val result = changeProfile()
        if (result == true){
            finish()
        }
    }
    suspend fun changeProfile(): Boolean{
        val userData = UserDataModel(
            name = binding.nameText1.text.toString(),
            email = binding.emailText2.text.toString(),
            phoneNumber = binding.phonenumberText4.text.toString(),
            address = binding.addressText3.text.toString()
        )
        UserData().updateData(userData)
        return true
    }
    fun backOnClick() {
        finish()
    }
    fun setData() {
        if (!userData.name.isEmpty()){
            binding.nameText1.setText(userData.name)
            binding.emailText2.setText(userData.email)
            binding.addressText3.setText(userData.address)
            binding.phonenumberText4.setText(userData.phoneNumber)
        }
    }
    private suspend fun fatchData() {
        userData = UserData().fatchData()
    }
}