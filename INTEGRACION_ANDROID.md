# Guia de Integracion - Android con Spring Boot Backend

Esta guia explica como modificar tu aplicacion Android para consumir el backend de Spring Boot.

## Cambios necesarios en la aplicacion Android

### 1. Crear nueva interfaz API para el backend

Crear archivo: `data/api/AdoptaPetApiService.kt`

```kotlin
package com.example.adoptapetmobile.data.api

import com.example.adoptapetmobile.data.model.Mascota
import retrofit2.Response
import retrofit2.http.*

interface AdoptaPetApiService {
    
    @GET("mascotas")
    suspend fun getMascotas(): Response<List<Mascota>>
    
    @GET("mascotas/{id}")
    suspend fun getMascota(@Path("id") id: Long): Response<Mascota>
    
    @GET("mascotas/favoritos")
    suspend fun getFavoritas(): Response<List<Mascota>>
    
    @POST("mascotas")
    suspend fun createMascota(@Body mascota: Mascota): Response<Mascota>
    
    @PUT("mascotas/{id}")
    suspend fun updateMascota(@Path("id") id: Long, @Body mascota: Mascota): Response<Mascota>
    
    @PUT("mascotas/{id}/favorito")
    suspend fun toggleFavorito(@Path("id") id: Long): Response<Mascota>
    
    @DELETE("mascotas/{id}")
    suspend fun deleteMascota(@Path("id") id: Long): Response<Void>
}
```

### 2. Actualizar RetrofitClient

Modificar `data/api/Retrofitclient.kt`:

```kotlin
package com.example.adoptapetmobile.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    
    // URL del backend (cambiar segun donde este desplegado)
    // Desarrollo local: "http://10.0.2.2:8080/api/" (emulador Android)
    // Produccion: "https://tu-app.onrender.com/api/"
    private const val BASE_URL = "http://10.0.2.2:8080/api/"
    
    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    
    val adoptaPetApi: AdoptaPetApiService by lazy {
        retrofit.create(AdoptaPetApiService::class.java)
    }
    
    // Mantener las APIs externas existentes
    private const val DOG_BASE_URL = "https://dog.ceo/api/"
    private const val CAT_BASE_URL = "https://api.thecatapi.com/"
    
    // ... resto del codigo existente
}
```

### 3. Modificar el modelo Mascota

Actualizar `data/model/Mascota.kt` para que coincida con el backend:

```kotlin
package com.example.adoptapetmobile.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "mascotas")
data class Mascota(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    
    val nombre: String,
    val especie: String,
    val raza: String = "",
    val edad: Int,
    val descripcion: String = "",
    
    @SerializedName("imagenUrl")
    val imagenUrl: String = "",
    
    @SerializedName("esFavorito")
    val esFavorito: Boolean = false,
    
    @SerializedName("createdAt")
    val createdAt: String? = null,
    
    @SerializedName("updatedAt")
    val updatedAt: String? = null
)
```

### 4. Actualizar el Repository

Modificar `data/repository/Mascotarepository.kt`:

```kotlin
package com.example.adoptapetmobile.data.repository

import com.example.adoptapetmobile.data.api.RetrofitClient
import com.example.adoptapetmobile.data.model.Mascota
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class MascotaRepository {
    
    private val api = RetrofitClient.adoptaPetApi
    
    fun getAllMascotas(): Flow<List<Mascota>> = flow {
        try {
            val response = api.getMascotas()
            if (response.isSuccessful) {
                emit(response.body() ?: emptyList())
            } else {
                emit(emptyList())
            }
        } catch (e: Exception) {
            emit(emptyList())
        }
    }
    
    fun getFavoriteMascotas(): Flow<List<Mascota>> = flow {
        try {
            val response = api.getFavoritas()
            if (response.isSuccessful) {
                emit(response.body() ?: emptyList())
            } else {
                emit(emptyList())
            }
        } catch (e: Exception) {
            emit(emptyList())
        }
    }
    
    suspend fun insertMascota(mascota: Mascota): Boolean {
        return try {
            val response = api.createMascota(mascota)
            response.isSuccessful
        } catch (e: Exception) {
            false
        }
    }
    
    suspend fun updateMascota(mascota: Mascota): Boolean {
        return try {
            val response = api.updateMascota(mascota.id, mascota)
            response.isSuccessful
        } catch (e: Exception) {
            false
        }
    }
    
    suspend fun deleteMascota(mascota: Mascota): Boolean {
        return try {
            val response = api.deleteMascota(mascota.id)
            response.isSuccessful
        } catch (e: Exception) {
            false
        }
    }
    
    suspend fun updateFavorite(id: Long, esFavorito: Boolean): Boolean {
        return try {
            val response = api.toggleFavorito(id)
            response.isSuccessful
        } catch (e: Exception) {
            false
        }
    }
}
```

### 5. Actualizar ViewModel

Modificar `viewmodel/MascotaViewModel.kt` para manejar operaciones asincronas:

```kotlin
// En las funciones de insercion/actualizacion, cambiar a:

fun insertMascota(mascota: Mascota) {
    viewModelScope.launch {
        val success = repository.insertMascota(mascota)
        if (success) {
            // Recargar lista
            loadMascotas()
        }
    }
}

private fun loadMascotas() {
    viewModelScope.launch {
        repository.getAllMascotas().collect { mascotas ->
            _allMascotas.value = mascotas
        }
    }
}
```

## URLs importantes

### Desarrollo local

Desde el emulador de Android:
```
http://10.0.2.2:8080/api/
```

Desde dispositivo fisico en la misma red:
```
http://TU_IP_LOCAL:8080/api/
```

### Produccion (Render)

```
https://tu-app.onrender.com/api/
```

## Permisos necesarios

Verificar que en `AndroidManifest.xml` esten estos permisos:

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

## Notas importantes

1. Room Database puede mantenerse como cache offline (opcional)
2. La URL base debe cambiar entre desarrollo y produccion
3. Manejar errores de red apropiadamente
4. Considerar implementar sistema de cache para mejor experiencia offline

## Probar la integracion

1. Iniciar el backend: `mvn spring-boot:run`
2. Verificar que este corriendo en http://localhost:8080
3. Ejecutar la app Android
4. Crear una mascota desde la app
5. Verificar en el backend que se guardo en la base de datos
