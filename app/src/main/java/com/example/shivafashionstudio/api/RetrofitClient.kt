package com.example.shivafashionstudio.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    // ✅ ADD THIS LINE
//    private const val BASE_URL = "http://localhost:8080/"

    private const val BASE_URL = "http://192.168.1.13:8080/"

    val instance: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}