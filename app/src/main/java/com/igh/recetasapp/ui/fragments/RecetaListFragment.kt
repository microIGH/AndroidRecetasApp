package com.igh.recetasapp.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.igh.recetasapp.R
import com.igh.recetasapp.application.RecetasApp
import com.igh.recetasapp.data.remote.model.RecetaDto
import com.igh.recetasapp.databinding.FragmentRecetaListBinding
import com.igh.recetasapp.ui.adapters.RecetasAdapter
import kotlinx.coroutines.launch
import java.io.IOException

class RecetaListFragment : Fragment() {

    private var _binding: FragmentRecetaListBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRecetaListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        loadRecetas()
    }

    private fun setupRecyclerView() {
        binding.rvRecetas.layoutManager = LinearLayoutManager(requireContext())
    }

    private fun loadRecetas() {
        binding.progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val recetas = RecetasApp.getRecetaRepository().getAllRecetas()

                if (recetas != null) {
                    binding.rvRecetas.adapter = RecetasAdapter(recetas) { receta ->
                        navigateToDetail(receta)
                    }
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

    private fun navigateToDetail(receta: RecetaDto) {
        val fragment = RecetaDetailFragment.newInstance(receta.id)

        requireActivity().supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .addToBackStack(null)
            .commit()
    }

    private fun showError(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}