package com.igh.recetasapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.igh.recetasapp.databinding.ActivityMainBinding
import com.igh.recetasapp.ui.fragments.RecetaListFragment

class MainActivity : AppCompatActivity() {

    // Declaración de binding sin lateinit
    private var _binding: ActivityMainBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicialización del binding
        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, RecetaListFragment())
                .commit()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}