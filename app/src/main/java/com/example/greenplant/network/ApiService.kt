package com.example.greenplant.network

import com.example.greenplant.model.AuthResponse
import com.example.greenplant.model.LoginRequest
import com.example.greenplant.model.Plant
import com.example.greenplant.model.RegisterRequest

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {

    @POST("api/auth/register")
    fun register(
        @Body request: RegisterRequest
    ): Call<AuthResponse>

    @POST("api/auth/login")
    fun login(
        @Body request: LoginRequest
    ): Call<AuthResponse>

    @GET("api/auth/test")
    fun testApi(): Call<String>

    @GET("api/trees")
    fun getTrees(
        @Query("userId") userId: Long
    ): Call<List<Plant>>
}