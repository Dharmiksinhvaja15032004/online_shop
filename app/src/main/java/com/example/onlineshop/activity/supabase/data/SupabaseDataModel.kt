package com.example.onlineshop.activity.supabase.data

data class SupabaseDataModel(
    var id: String,
    val name : String,
    val price : String,
    val description : String,
    val image : String,
    val size : List<SizeItem>
)
data class SizeItem(
    val m : Boolean,
    val l : Boolean,
    val xl : Boolean,
    val xxl : Boolean
)
