package com.example.cafetal87.ui.components

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.cafetal87.data.local.Producto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun FotoProducto(producto: Producto, tamano: Dp = 56.dp) {
    val ruta = producto.fotoPath
    val imagen = produceState<ImageBitmap?>(null, ruta) {
        value = null
        if (ruta != null) value = withContext(Dispatchers.IO) {
            try {
                val limites = BitmapFactory.Options().apply { inJustDecodeBounds = true }
                BitmapFactory.decodeFile(ruta, limites)
                var escala = 1
                while (maxOf(limites.outWidth, limites.outHeight) / escala > 512) escala *= 2
                BitmapFactory.decodeFile(ruta, BitmapFactory.Options().apply {
                    inSampleSize = escala
                })?.asImageBitmap()
            } catch (e: Exception) { null }
        }
    }.value
    if (imagen == null) EmojiCirculo(producto.emoji, tamano)
    else Image(imagen, contentDescription = "Foto de ${producto.nombre}",
        modifier = Modifier.size(tamano).clip(CircleShape), contentScale = ContentScale.Crop)
}
