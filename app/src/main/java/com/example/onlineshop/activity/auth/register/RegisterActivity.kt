package com.example.onlineshop.activity.auth.register

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.onlineshop.R
import com.example.onlineshop.activity.homepage.HomePageActivity
import com.example.onlineshop.activity.supabase.SupabaseClient
import com.example.onlineshop.activity.supabase.userData.UserData
import com.example.onlineshop.activity.supabase.userData.UserDataModel
import com.example.onlineshop.activity.viewModel.ShardView
import com.example.onlineshop.databinding.ActivityRegisterBinding
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import kotlinx.coroutines.launch
import kotlin.jvm.java

class RegisterActivity : AppCompatActivity() {
    lateinit var binding: ActivityRegisterBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.register.setOnClickListener {
            binding.progressBar.visibility = View.VISIBLE
            setRegisterOnClick()
            binding.progressBar.visibility = View.GONE
        }
        binding.backButtton.setOnClickListener { backOnClick() }
    }

    fun backOnClick() {
        finish()
    }

    fun setRegisterOnClick() {
        if (binding.nameText.text.toString().isEmpty() || binding.phoneText.text.toString()
                .isEmpty() || binding.emailText.text.toString()
                .isEmpty() || binding.passwordText.text.toString().isEmpty()
        ) {
            if (binding.nameText.text.toString().isEmpty()) {
                Toast.makeText(this, "Enter Name", Toast.LENGTH_SHORT).show()
            } else if (binding.phoneText.text.toString().isEmpty()) {
                Toast.makeText(this, "Enter Phone Number", Toast.LENGTH_SHORT).show()
            } else if (binding.emailText.text.toString().isEmpty()) {
                Toast.makeText(this, "Enter Email", Toast.LENGTH_SHORT).show()
            } else if (binding.passwordText.text.toString().isEmpty()) {
                Toast.makeText(this, "Enter Password", Toast.LENGTH_SHORT).show()
            }
        } else {
            val emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$".toRegex()
            if (!binding.emailText.text.toString().matches(emailRegex)) {
                Toast.makeText(this, "Enter Valid Email", Toast.LENGTH_SHORT).show()

            } else if (binding.phoneText.text.toString().length != 10) {
                Toast.makeText(this, "Enter Valid Phone Number", Toast.LENGTH_SHORT).show()
            } else {
                lifecycleScope.launch {
                    try {
                        val response = login()

                        val userData = UserDataModel(
                            name = binding.nameText.text.toString(),
                            email = binding.emailText.text.toString(),
                            phoneNumber = binding.phoneText.text.toString(),
                            address = binding.addressText.text.toString()
                        )

                        UserData().addData(userData)
                        ShardView().addEmail(binding.emailText.text.toString())
                        val sharedPref = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)
                        val editor = sharedPref.edit()
                        editor.putBoolean("isLogin", true)
                        editor.putString("email", binding.emailText.text.toString())
                        editor.apply()
                        if (response != false) {
                            val intent = Intent(this@RegisterActivity, HomePageActivity::class.java)
                            startActivity(intent)
                            finishAffinity()
                        }
                    } catch (e: Exception) {
                        Toast.makeText(this@RegisterActivity, "Error ${e.message}", Toast.LENGTH_SHORT).show()
                        Log.d("Error", "${e.message}")
                    }
                }
            }
        }
    }
    suspend fun login() : Boolean{
        SupabaseClient.Client.auth.signUpWith(Email) {
            email = binding.emailText.text.toString()
            password = binding.passwordText.text.toString()
        }
        return true
    }
}