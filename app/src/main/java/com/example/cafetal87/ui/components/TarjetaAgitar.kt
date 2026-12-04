package com.example.cafetal87.ui.components

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.SystemClock
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.cafetal87.data.local.Producto
import kotlin.math.sqrt

@Composable
fun TarjetaAgitar(productos: List<Producto>, onIrAlMenu: () -> Unit) {
    val context = LocalContext.current
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    val manager = remember(context) {
        context.getSystemService(Context.SENSOR_SERVICE) as? SensorManager
    }
    val sensor = remember(manager) { manager?.getDefaultSensor(Sensor.TYPE_ACCELEROMETER) }
    val disponibles = productos.filter { it.disponible }
    val listaActual by rememberUpdatedState(disponibles)
    var sugeridoId by remember { mutableStateOf<Int?>(null) }
    var activo by remember { mutableStateOf(false) }
    val sugerido = disponibles.firstOrNull { it.id == sugeridoId }

    DisposableEffect(manager, sensor, lifecycle) {
        var registrado = false
        var ultimo = -3000L
        var armado = true
        val listener = object : SensorEventListener {
            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
            override fun onSensorChanged(event: SensorEvent) {
                val x = event.values[0]
                val y = event.values[1]
                val z = event.values[2]
                val g = sqrt(x*x + y*y + z*z) / SensorManager.GRAVITY_EARTH
                if (g < 1.3f) armado = true
                val ahora = SystemClock.elapsedRealtime()
                if (g >= 2.0f && armado && ahora - ultimo >= 1500L) {
                    armado = false
                    ultimo = ahora
                    val opciones = listaActual.filter { it.id != sugeridoId }
                    sugeridoId = (opciones.ifEmpty { listaActual }).randomOrNull()?.id
                }
            }
        }
        fun iniciar() {
            if (!registrado && manager != null && sensor != null) {
                registrado = manager.registerListener(listener, sensor, SensorManager.SENSOR_DELAY_UI)
                activo = registrado
            }
        }
        fun detener() {
            manager?.unregisterListener(listener)
            registrado = false
            activo = false
        }
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> iniciar()
                Lifecycle.Event.ON_PAUSE, Lifecycle.Event.ON_STOP -> detener()
                else -> Unit
            }
        }
        lifecycle.addObserver(observer)
        if (lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) iniciar()
        onDispose {
            lifecycle.removeObserver(observer)
            detener()
        }
    }
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Agita y descubre", style = MaterialTheme.typography.titleLarge)
            Text(when {
                sensor == null -> "Este dispositivo no dispone de acelerómetro."
                !activo -> "Sensor inactivo o no disponible."
                disponibles.isEmpty() -> "No hay productos disponibles para recomendar."
                else -> "Agita el teléfono para descubrir un producto del menú."
            })
            sugerido?.let { producto ->
                Text("${producto.emoji} ${producto.nombre}", style = MaterialTheme.typography.titleMedium)
                Text(producto.precio.comoPrecio())
            }
            TextButton(onClick = onIrAlMenu) { Text("Ver menú") }
        }
    }
}
