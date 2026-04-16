package com.example.appporrasjoaquin.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.appporrasjoaquin.databinding.FragmentSecondBinding
import com.example.appporrasjoaquin.db.PersonaRoomDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SecondFragment : Fragment() {

    private var _binding: FragmentSecondBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSecondBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Punto 6: Mostrar información consultando Room
        mostrarDatosDesdeSQLite()
    }

    private fun mostrarDatosDesdeSQLite() {
        val db = PersonaRoomDatabase.getDatabase(requireContext())

        lifecycleScope.launch {
            val usuarioLogueado = withContext(Dispatchers.IO) {
                db.personaDao().obtenerPersonaAutenticada()
            }

            usuarioLogueado?.let {
                // Seteamos los datos en los TextViews (Punto 6)
                binding.tvNombreApellido.text = it.nombreapellido
                binding.tvCelular.text = it.celular
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}