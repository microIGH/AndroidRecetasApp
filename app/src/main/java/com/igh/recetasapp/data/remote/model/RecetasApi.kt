package com.igh.recetasapp.data.remote.model

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface RecetasApi {
    @GET("recetas")
    suspend fun getAllRecetas(): Response<List<RecetaDto>>

    @GET("recetas/{id}")
    suspend fun getRecetaById(@Path("id") id: Int): Response<RecetaDto>
}