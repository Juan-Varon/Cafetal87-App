package com.example.cafetal87.data

import com.example.cafetal87.data.remote.ClimaApi
import com.example.cafetal87.data.remote.ClimaActual
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit

class ClimaRepository {
    private val api = Retrofit.Builder()
        .baseUrl("https://api.open-meteo.com/")
        .client(OkHttpClient.Builder().callTimeout(20, TimeUnit.SECONDS).build())
        .addConverterFactory(GsonConverterFactory.create())
        .build().create(ClimaApi::class.java)

    suspend fun consultar(): ClimaActual? = api.consultar().current
}
