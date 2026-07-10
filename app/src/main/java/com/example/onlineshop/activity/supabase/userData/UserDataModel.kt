package com.example.onlineshop.activity.supabase.userData


import kotlinx.serialization.Serializable
@Serializable
data class UserDataModel(
    val name : String = "",
    val email : String,
    val profileImage : String? = "",
    val address : String = "",
    val phoneNumber : String = "",
    val card : String? = "",
    val upi : String? = ""
)
