package com.igh.recetasapp.ui.adapters

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.igh.recetasapp.data.remote.model.RecetaDto
import com.igh.recetasapp.databinding.ItemRecetaBinding

class RecetaViewHolder(view: View) : RecyclerView.ViewHolder(view) {

    private val binding = ItemRecetaBinding.bind(view)

    fun bind(receta: RecetaDto, onItemSelected: (RecetaDto) -> Unit) {
        binding.tvNombre.text = receta.nombre
        binding.tvCategoria.text = receta.categoria
        binding.tvDificultad.text = receta.dificultad

        Glide.with(binding.ivReceta.context)
            .load(receta.imagen)
            .into(binding.ivReceta)

        itemView.setOnClickListener {
            onItemSelected(receta)
        }
    }

    companion object {
        fun create(view: View): RecetaViewHolder {
            return RecetaViewHolder(view)
        }
    }
}