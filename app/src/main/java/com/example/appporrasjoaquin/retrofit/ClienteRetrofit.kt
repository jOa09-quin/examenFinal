package com.example.appporrasjoaquin.retrofit

import com.example.appporrasjoaquin.retrofit.api.UserApiService
import com.example.appporrasjoaquin.util.Constantes
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ClienteRetrofit {

    private var okHttpClient = OkHttpClient.Builder()
        .connectTimeout(1, TimeUnit.MINUTES)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    private fun buildRetrofit() = Retrofit.Builder()

        .baseUrl(Constantes.URL_BASE_API)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val retrofitService: UserApiService by lazy {
        buildRetrofit().create(UserApiService::class.java)
    }
}