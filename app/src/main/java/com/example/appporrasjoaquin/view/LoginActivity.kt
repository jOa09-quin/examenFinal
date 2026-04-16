package com.example.appporrasjoaquin.view

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.appporrasjoaquin.databinding.ActivityLoginBinding
import com.example.appporrasjoaquin.db.PersonaRoomDatabase
import com.example.appporrasjoaquin.db.entity.PersonaEntity
import com.example.appporrasjoaquin.util.AppMensaje
import com.example.appporrasjoaquin.util.TipoMensaje
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    // Punto 3: Lista de 3 objetos paciente (codpaciente, password, nombreapellido)
    private val listaPacientes = listOf(
        Triple("P001", "123456", "Joaquin Porras"),
        Triple("P002", "admin123", "Maria Lopez"),
        Triple("P003", "root", "Juan Perez")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val cod = binding.etCodPaciente.text.toString()
            val pass = binding.etPassword.text.toString()

            // Buscar si los datos ingresados existen en la lista (Punto 3)
            val pacienteValido = listaPacientes.find { it.first == cod && it.second == pass }

            if (pacienteValido != null) {
                // Punto 3: Si existe, se almacena en Room
                val personaRoom = PersonaEntity(
                    codpaciente = pacienteValido.first,
                    password = pacienteValido.second,
                    nombreapellido = pacienteValido.third,
                    celular = "987654321"
                )
                guardarYContinuar(personaRoom)
            } else {
                // Punto 3: Caso contrario indica que son incorrectos
                AppMensaje.mensajeSnackBar(binding.root, "codpaciente o password son incorrectos", TipoMensaje.ERROR)
            }
        }
    }

    private fun guardarYContinuar(persona: PersonaEntity) {
        lifecycleScope.launch {
            withContext(Dispatchers.IO) {
                val db = PersonaRoomDatabase.getDatabase(applicationContext)
                db.personaDao().guardarPersona(persona)
            }
            // Navegar al Main que contiene los fragments (Punto 4)
            startActivity(Intent(this@LoginActivity, MainActivity::class.java))
            finish()
        }
    }
}