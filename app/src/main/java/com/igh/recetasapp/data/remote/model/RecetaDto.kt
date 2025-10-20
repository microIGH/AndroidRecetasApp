package com.igh.recetasapp.data.remote.model

data class RecetaDto(
    val id: Int,
    val nombre: String,
    val imagen: String,
    val categoria: String,
    val tiempo_preparacion: String,
    val dificultad: String,
    val porciones: Int,
    val descripcion: String,
    val ingredientes: List<String>,
    val instrucciones: List<String>,
    val calorias: Int
)