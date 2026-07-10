package com.example.onlineshop.activity.supabase.order

import kotlinx.serialization.Serializable
@Serializable
data class OrderDataModel(
    val id: Int? = null,
    val email: String,
    val quantity: String,
    val size: String,
    val name: String,
    val price: String,
    val status: String,
    val image: String
):java.io.Serializable
