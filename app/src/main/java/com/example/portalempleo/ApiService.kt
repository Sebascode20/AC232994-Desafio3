package com.example.portalempleo

import retrofit2.Call
import retrofit2.http.GET

interface ApiService {
    @GET("jobs")
    fun getJobs(): Call<JobsResponse>
}