package com.example.marsphotos.network
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaType

import retrofit2.Retrofit
import retrofit2.http.GET

//constante para la URL base del servicio web.
private const val BASE_URL =
    "https://android-kotlin-fun-mars-server.appspot.com"

//Agrega un compilador de Retrofit justo debajo de esa constante para compilar y crear un objeto Retrofit.
private val retrofit = Retrofit.Builder()
    .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
    .baseUrl(BASE_URL)
    .build()


interface MarsApiService {
    @GET("photos")
    suspend fun getPhotos(): List<MarsPhoto>
}

object MarsApi {
    val retrofitService : MarsApiService by lazy {
        retrofit.create(MarsApiService::class.java)
    }
}

