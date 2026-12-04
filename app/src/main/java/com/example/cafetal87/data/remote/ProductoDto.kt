package com.example.cafetal87.data.remote

import com.example.cafetal87.data.local.Producto

data class ProductoDto(
    val id: String,
    val nombre: String,
    val descripcion: String,
    val precio: Int,
    val categoria: String,
    val emoji: String,
    val disponible: Boolean
) {
    fun aEntidad(): Producto {
        return Producto(
            id = id.toInt(),
            nombre = nombre,
            descripcion = descripcion,
            precio = precio,
            categoria = categoria,
            emoji = emoji,
            disponible = disponible
        )
    }
}

data class ProductoRequest(
    val nombre: String,
    val descripcion: String,
    val precio: Int,
    val categoria: String,
    val emoji: String,
    val disponible: Boolean
)

fun Producto.aRequest(): ProductoRequest {
    return ProductoRequest(
        nombre = nombre,
        descripcion = descripcion,
        precio = precio,
        categoria = categoria,
        emoji = emoji,
        disponible = disponible
    )
}
