package com.example.onlineshop.activity.auth.login

import android.R.attr.password
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.onlineshop.R
import com.example.onlineshop.activity.homepage.HomePageActivity
import com.example.onlineshop.activity.supabase.SupabaseClient
import com.example.onlineshop.databinding.ActivityLoginBinding
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {
    lateinit var binding: ActivityLoginBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.login.setOnClickListener { setLoginOnClick() }
        binding.backButtton.setOnClickListener { backOnClick() }

    }

    fun backOnClick() {
        finish()
    }

    fun setLoginOnClick() {
        if (binding.emailText.text.toString().isEmpty() || binding.passwordText.text.toString()
                .isEmpty()
        ) {
            if (binding.emailText.text.toString().isEmpty()) {
                Toast.makeText(this, "Enter Email", Toast.LENGTH_SHORT).show()
            } else if (binding.passwordText.text.toString().isEmpty()) {
                Toast.makeText(this, "Enter Password", Toast.LENGTH_SHORT).show()
            }
        } else {
            val emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$".toRegex()
            if (binding.emailText.text.toString().matches(emailRegex)){
                lifecycleScope.launch {
                    try {
                        val supabase = SupabaseClient.Client
                        val response =  supabase.auth.signInWith(Email) {
                            email = binding.emailText.text.toString()
                            password = binding.passwordText.text.toString()
                        }
                        if (response != null){
                            val intent = Intent(this@LoginActivity, HomePageActivity::class.java)
                            startActivity(intent)
                        }else{
                            Toast.makeText(this@LoginActivity, "Error", Toast.LENGTH_SHORT).show()
                        }

                    }catch (e:Exception){
                        Toast.makeText(this@LoginActivity, "Error${e.message}", Toast.LENGTH_SHORT).show()
                    }
                }
            }else{
                Toast.makeText(this, "Enter Valid Email", Toast.LENGTH_SHORT).show()
            }

        }
    }
}