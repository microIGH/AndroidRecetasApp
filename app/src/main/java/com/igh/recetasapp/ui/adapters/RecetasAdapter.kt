package com.igh.recetasapp.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.igh.recetasapp.R
import com.igh.recetasapp.data.remote.model.RecetaDto

class RecetasAdapter(
    private val recetas: List<RecetaDto>,
    private val onItemSelected: (RecetaDto) -> Unit
) : RecyclerView.Adapter<RecetaViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecetaViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        return RecetaViewHolder.create(
            layoutInflater.inflate(R.layout.item_receta, parent, false)
        )
    }

    override fun getItemCount(): Int = recetas.size

    override fun onBindViewHolder(holder: RecetaViewHolder, position: Int) {
        val receta = recetas[position]
        holder.bind(receta, onItemSelected)
    }
}