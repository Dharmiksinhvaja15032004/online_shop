package com.example.onlineshop.activity.supabase.cardProduct

import kotlinx.serialization.Serializable
@Serializable
data class CardProductModel(
    var id : Int? = null,
    val emailid : String,
    val productid : Int,
    var quantity : String,
    val size : String,
    val name : String,
    val price : String,
    val image : String
):java.io.Serializable
