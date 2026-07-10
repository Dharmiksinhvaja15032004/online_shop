package com.example.onlineshop.activity.supabase.userData

import com.example.onlineshop.activity.supabase.SupabaseClient
import com.example.onlineshop.activity.supabase.data.SupabaseDataModel
import com.example.onlineshop.activity.viewModel.ShardView
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest

class UserData {
    suspend fun addData(data: UserDataModel): Boolean{
        SupabaseClient.Client.postgrest["User"].insert(data)
        return true
    }
    suspend fun fatchData(): UserDataModel {
        return SupabaseClient.Client
            .from("User")
            .select {
                filter {
                    eq("email", ShardView.email)
                }
            }
            .decodeSingle<UserDataModel>()
    }
    suspend fun updateData(data: UserDataModel): Boolean {
        return try {
            SupabaseClient.Client
                .from("User")
                .update(data) {
                    filter {
                        eq("email", ShardView.email)
                    }
                }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}