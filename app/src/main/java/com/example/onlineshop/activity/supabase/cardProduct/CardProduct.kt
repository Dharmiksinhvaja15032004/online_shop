package com.example.onlineshop.activity.supabase.cardProduct

import com.example.onlineshop.activity.supabase.SupabaseClient
import com.example.onlineshop.activity.supabase.userData.UserDataModel
import com.example.onlineshop.activity.viewModel.ShardView
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest

class CardProduct {
    suspend fun addData(data: CardProductModel): Boolean {
        SupabaseClient.Client.postgrest["card"].insert(data)
        return true
    }

    suspend fun fatchData(): List<CardProductModel> {
        return SupabaseClient.Client
            .from("card")
            .select {
                filter {
                    eq("emailid", ShardView.email)
                }
            }
            .decodeList<CardProductModel>()
    }

    suspend fun deletData(id: String) {
        SupabaseClient.Client.postgrest["card"].delete {
            filter {
                eq("id", id)
            }
        }
    }

    suspend fun updateData(data: CardProductModel,id: String): Boolean {
        SupabaseClient.Client.postgrest["card"].update(data) {
            filter {
                eq("id", id)
            }
        }
        return true
    }
}