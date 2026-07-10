package com.example.onlineshop.activity.supabase.data

import com.example.onlineshop.activity.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import java.util.stream.LongStream.range

class SupabaseData {
    suspend fun addData(data: SupabaseDataModel): Boolean {
        SupabaseClient.Client.postgrest["Product"].insert(data)
        return true
    }

    suspend fun fatchData(offset: Long, limit: Long): List<SupabaseDataModel> {
        return SupabaseClient.Client.postgrest["Product"].select {
            range(offset, offset + limit - 1)
        }.decodeList<SupabaseDataModel>()
    }
}