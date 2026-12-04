package com.example.cafetal87.data.remote

import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ProductosApi {

    @GET("productos")
    suspend fun obtenerProductos(): List<ProductoDto>

    @POST("productos")
    suspend fun crearProducto(
        @Body producto: ProductoRequest
    ): ProductoDto

    @PUT("productos/{id}")
    suspend fun actualizarProducto(
        @Path("id") id: String,
        @Body producto: ProductoRequest
    ): ProductoDto

    @DELETE("productos/{id}")
    suspend fun eliminarProducto(
        @Path("id") id: String
    ): ProductoDto
}
