# Cafetal87 ☕
Aplicación Android académica para gestionar el catálogo y los pedidos de una cafetería. Desarrollada en Kotlin con Jetpack Compose y Material 3.

## Funcionalidades
- Cliente: menú, búsqueda, favoritos individuales, carrito, personalización de bebidas e historial de pedidos.
- Empleado: CRUD de productos, disponibilidad, fotografías y gestión de estados de pedidos.
- Room: usuarios, productos, favoritos, pedidos y detalles; migración de versión 1 a 2 para fotografías.
- Agita y descubre: recomendación de un producto disponible mediante acelerómetro.

## Arquitectura
MVVM: Compose → ViewModel (StateFlow) → Repository → Room/SQLite y Retrofit (OkHttp/Gson). Navigation Compose separa las pantallas por rol.

## APIs
- MockAPI: `https://6b1205b0346a7b14ea749d2d.mockapi.io/api/v1/productos`. GET lista, POST crea, PUT /{id} actualiza, DELETE /{id} elimina. Room conserva una copia local del catálogo.
- Open-Meteo: `https://api.open-meteo.com/v1/forecast?latitude=4.81&longitude=-75.69&current=temperature_2m,weather_code&timezone=America%2FBogota`. Consulta del clima de Pereira para recomendar bebidas; estados de carga, ausencia de datos, error y reintento.

## Usuarios de demostración
| Rol | Correo | Contraseña |
|---|---|---|
| Cliente | cliente@cafetal87.com | cliente123 |
| Empleado | empleado@cafetal87.com | empleado123 |

## Instalación
Abrir el proyecto en Android Studio, sincronizar Gradle y ejecutar en Android API 24 o superior. Para generar el APK en Windows: `./gradlew.bat assembleDebug`. El APK queda en `app/build/outputs/apk/debug/app-debug.apk`. Requiere Internet para las APIs.

## Pruebas
1. Empleado: actualizar catálogo; crear un producto de prueba, editarlo y eliminarlo. Verificar cada cambio en MockAPI.
2. Cliente: consultar clima, actualizar y probar reintento sin conexión y con conexión recuperada.
3. Empleado: tomar foto de un producto, confirmar, consultar desde el menú del cliente y reiniciar la app. La ruta se conserva en Room y el JPG en almacenamiento interno mediante FileProvider y TakePicture. Se usa la cámara del sistema, sin solicitar acceso directo al hardware.
4. Cliente: abrir Inicio y agitar el teléfono para recomendar un producto. SensorManager verifica disponibilidad y registra/libera el listener según el ciclo de vida. Umbral aproximado 2g, histéresis 1.3g e intervalo mínimo 1.5 s.
5. En emulador, con ADB disponible: `adb emu sensor set acceleration 0:0:9.81`, luego `adb emu sensor set acceleration 30:0:0`, y volver al reposo. Esperar dos segundos entre sacudidas.
6. Registrar otro cliente, verificar aislamiento de favoritos y pedidos, cambio de sesión, validaciones, envíos duplicados y persistencia sin red.

## Estado y limitaciones
CRUD, consulta meteorológica, captura y persistencia de fotos y recomendación por acelerómetro fueron comprobados por el desarrollador en el emulador. La batería integral de robustez y las pruebas en teléfono físico están pendientes. Las fotos, usuarios y pedidos son locales al dispositivo; MockAPI es un backend de demostración sin autenticación de producción. No es una aplicación lista para producción.

Proyecto académico — Universidad Tecnológica de Pereira.
