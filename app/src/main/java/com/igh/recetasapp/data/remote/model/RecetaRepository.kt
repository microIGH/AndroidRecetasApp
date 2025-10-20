package com.igh.recetasapp.data.remote.model

import com.igh.recetasapp.data.remote.RetrofitHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class RecetaRepository {
    private val recetasApi: RecetasApi = RetrofitHelper.getRetrofit()
        .create(RecetasApi::class.java)

    suspend fun getAllRecetas(): List<RecetaDto>? {
        return withContext(Dispatchers.IO) {
            val response = recetasApi.getAllRecetas()
            response.body()
        }
    }

    suspend fun getRecetaById(id: Int): RecetaDto? {
        return withContext(Dispatchers.IO) {
            val response = recetasApi.getRecetaById(id)
            response.body()
        }
    }
}