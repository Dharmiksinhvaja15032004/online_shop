package com.example.onlineshop.activity.supabase.data

import kotlinx.serialization.Serializable
@Serializable
data class SupabaseDataModel(
    var id: Int? = null,
    val name : String,
    val price : String,
    val description : String,
    val image : List<String>,
    var s : String = "",
    var m : String = "",
    var l : String = "",
    var xl : String = "",

    )