package com.example.appporrasjoaquin.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.appporrasjoaquin.databinding.FragmentFirstBinding
import com.example.appporrasjoaquin.retrofit.ClienteRetrofit
import com.example.appporrasjoaquin.retrofit.response.UserResponse
import com.example.appporrasjoaquin.view.adapter.UserAdapter
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.rvUser.layoutManager = LinearLayoutManager(requireContext())
        obtenerDatosApi()
    }

    private fun obtenerDatosApi() {
        ClienteRetrofit.retrofitService.obtenerUsuarios().enqueue(object : Callback<List<UserResponse>> {
            override fun onResponse(call: Call<List<UserResponse>>, response: Response<List<UserResponse>>) {
                if (response.isSuccessful) {
                    val listaTotal = response.body() ?: emptyList()

                    val listaFiltrada = listaTotal.filter { esPrimo(it.id) }
                    binding.rvUser.adapter = UserAdapter(listaFiltrada)
                }
            }

            override fun onFailure(call: Call<List<UserResponse>>, t: Throwable) {
                Toast.makeText(requireContext(), "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun esPrimo(n: Int): Boolean {
        if (n <= 1) return false
        for (i in 2..Math.sqrt(n.toDouble()).toInt()) {
            if (n % i == 0) return false
        }
        return true
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}