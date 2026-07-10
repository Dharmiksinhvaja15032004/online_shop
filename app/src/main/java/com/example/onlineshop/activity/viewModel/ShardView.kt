package com.example.onlineshop.activity.viewModel

import android.content.Context
import androidx.lifecycle.ViewModel

class ShardView: ViewModel() {
    companion object{
        var email = ""
    }
    fun addEmail(emailString : String){
        email = emailString
    }
    fun fatchEmail(emailString: String){
        email = emailString
    }
}