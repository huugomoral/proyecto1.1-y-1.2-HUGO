package com.example.gestionfutbol

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.gestionfutbol.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val USUARIO = "hugo"
    private val CONTRASENA = "1234"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnEntrar.setOnClickListener {

            val usuario = binding.etUsuario.text.toString()
            val contrasena = binding.etContrasena.text.toString()

            if (usuario == USUARIO && contrasena == CONTRASENA) {

                val intent = Intent(this, PrincipalActivity::class.java)
                startActivity(intent)

            } else {

                Toast.makeText(this, "Usuario o contraseña incorrectos",
                    Toast.LENGTH_SHORT).show()
            }
        }
    }
}