package com.example.appporrasjoaquin.retrofit.api

import com.example.appporrasjoaquin.retrofit.response.UserResponse
import retrofit2.Call
import retrofit2.http.GET

interface UserApiService {

    @GET("users")
    fun obtenerUsuarios(): Call<List<UserResponse>>
}