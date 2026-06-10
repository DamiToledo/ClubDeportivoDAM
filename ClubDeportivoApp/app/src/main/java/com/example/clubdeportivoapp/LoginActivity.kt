package com.example.clubdeportivoapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.content.Intent
import androidx.appcompat.app.AlertDialog

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val txtUsuario = findViewById<EditText>(R.id.txtUsuario)
        val txtPass = findViewById<EditText>(R.id.txtPass)
        val btnIngresar = findViewById<Button>(R.id.btnIngresar)

        btnIngresar.setOnClickListener {
            val usuario = txtUsuario.text.toString().trim()
            val contrasena = txtPass.text.toString().trim()

            if (usuario == "admin" && contrasena == "admin") {
                DialogUtils.mostrarInfo(
                    activity = this,
                    titulo = "Inicio de sesión exitoso",
                    mensaje = "Bienvenido, $usuario",
                    textoBoton = "Continuar"
                ) {
                    val intent = Intent(this, MenuPrincipalActivity::class.java)
                    startActivity(intent)
                    finish()
                }
            } else {
                DialogUtils.mostrarInfo(
                    activity = this,
                    titulo = "Error de autenticación",
                    mensaje = "Usuario o contraseña incorrectos.\n\n(acordate de admin / admin)"
                )
            }
        }
    }
}