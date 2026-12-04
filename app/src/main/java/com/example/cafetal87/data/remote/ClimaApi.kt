package com.example.cafetal87.data.remote

import retrofit2.http.GET
import retrofit2.http.Query
import com.google.gson.annotations.SerializedName

data class ClimaRespuesta(val current: ClimaActual?)
data class ClimaActual(
    @SerializedName("temperature_2m") val temperatura: Double?,
    @SerializedName("weather_code") val codigo: Int?
)

interface ClimaApi {
    @GET("v1/forecast")
    suspend fun consultar(
        @Query("latitude") latitud: Double = 4.81,
        @Query("longitude") longitud: Double = -75.69,
        @Query("current") variables: String = "temperature_2m,weather_code",
        @Query("timezone") zona: String = "America/Bogota"
    ): ClimaRespuesta
}
