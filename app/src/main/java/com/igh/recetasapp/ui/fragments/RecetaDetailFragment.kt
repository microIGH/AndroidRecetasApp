package com.igh.recetasapp.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.igh.recetasapp.R
import com.igh.recetasapp.application.RecetasApp
import com.igh.recetasapp.data.remote.model.RecetaDto
import com.igh.recetasapp.databinding.FragmentRecetaDetailBinding
import kotlinx.coroutines.launch
import java.io.IOException

class RecetaDetailFragment : Fragment() {

    private var _binding: FragmentRecetaDetailBinding? = null
    private val binding get() = _binding!!

    private var recetaId: Int = 0

    companion object {
        private const val ARG_RECETA_ID = "receta_id"

        fun newInstance(recetaId: Int): RecetaDetailFragment {
            val fragment = RecetaDetailFragment()
            val args = Bundle()
            args.putInt(ARG_RECETA_ID, recetaId)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            recetaId = it.getInt(ARG_RECETA_ID)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRecetaDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        loadRecetaDetail()
    }

    private fun loadRecetaDetail() {
        binding.progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                // Llama al método getRecetaById directamente
                val receta = RecetasApp.getRecetaRepository().getRecetaById(recetaId)

                if (receta != null) {
                    updateUI(receta)
                } else {
                    showError(getString(R.string.error_datos_nulos))
                }
            } catch (e: IOException) {
                showError(getString(R.string.error_conexion))
            } catch (e: Exception) {
                showError(getString(R.string.error_general))
            } finally {
                binding.progressBar.visibility = View.INVISIBLE
            }
        }
    }

    private fun updateUI(receta: RecetaDto) {
        binding.tvNombre.text = receta.nombre
        binding.tvCategoria.text = receta.categoria
        binding.tvDificultad.text = receta.dificultad
        binding.tvTiempoPreparacion.text = receta.tiempo_preparacion
        binding.tvPorciones.text = receta.porciones.toString()
        binding.tvCalorias.text = receta.calorias.toString()
        binding.tvDescripcion.text = receta.descripcion

        val ingredientesText = receta.ingredientes.joinToString("\n• ", "• ")
        binding.tvIngredientes.text = ingredientesText

        val instruccionesText = receta.instrucciones.mapIndexed { index, paso ->
            "${index + 1}. $paso"
        }.joinToString("\n\n")
        binding.tvInstrucciones.text = instruccionesText

        Glide.with(binding.ivRecetaDetail.context)
            .load(receta.imagen)
            .into(binding.ivRecetaDetail)
    }

    private fun showError(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}