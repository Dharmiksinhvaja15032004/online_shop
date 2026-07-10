package com.example.onlineshop.activity.supabase.order

import com.example.onlineshop.activity.supabase.SupabaseClient
import com.example.onlineshop.activity.supabase.cardProduct.CardProductModel
import com.example.onlineshop.activity.viewModel.ShardView
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest

class OrderData {
    suspend fun addData(data: OrderDataModel): Boolean {
        SupabaseClient.Client.postgrest["order"].insert(data)
        return true
    }

    suspend fun fatchData(): List<OrderDataModel> {
        return SupabaseClient.Client
            .from("order")
            .select {
                filter {
                    eq("email", ShardView.email)
                }
            }
            .decodeList<OrderDataModel>()
    }
}