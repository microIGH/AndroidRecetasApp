package com.igh.recetasapp.application

import android.app.Application
import com.igh.recetasapp.data.remote.model.RecetaRepository

class RecetasApp : Application() {

    companion object {
        private lateinit var instance: RecetasApp
        private lateinit var recetaRepository: RecetaRepository

        fun getRecetaRepository(): RecetaRepository {
            return recetaRepository
        }
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
        recetaRepository = RecetaRepository()
    }
}