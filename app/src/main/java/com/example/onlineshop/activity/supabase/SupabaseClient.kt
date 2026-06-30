package com.example.onlineshop.activity.supabase

import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.storage.Storage

object SupabaseClient {
    val Client = createSupabaseClient(
        supabaseUrl ="https://xgyxezwccjgocvpsgosa.supabase.co",
        supabaseKey ="sb_publishable_4kfSb_JdR4sbIejwQTDIKw_dyGTcUhm"
    ){
        install(Postgrest)
        install(Storage)
        install(Auth)
    }
}