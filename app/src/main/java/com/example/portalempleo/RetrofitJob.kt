package com.example.portalempleo

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitJob {
    private const val BASE_URL = "https://68163b7232debfe95dbdd500.mockapi.io/academic/v1/jobs "

    val instance: ApiService by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        retrofit.create(ApiService::class.java)
    }
}