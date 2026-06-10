package com.example.clubdeportivoapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MenuPrincipalActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu_principal)

        //opcional: enventos

        val btnInscripcion = findViewById<Button>(R.id.btnInscripcion)
        val btnRegistroPagos = findViewById<Button>(R.id.btnRegistroPagos)
        val btnCerrarSesion = findViewById<Button>(R.id.btnCerrarSesion)
        val btnGestionPersonas = findViewById<Button>(R.id.btnGestionPersonas)
        val btnGestionActividades = findViewById<Button>(R.id.btnGestionActividades)
        val btnListaMorosos = findViewById<Button>(R.id.btnListadoMorosos)
        val btnConfiguracionesGlobales = findViewById<Button>(R.id.btnConfiguraciones)
        val btnGestionUsuarios = findViewById<Button>(R.id.btnGestionUsuarios)

        btnInscripcion.setOnClickListener {
            val intent = Intent(this, InscripcionActivity::class.java)
            startActivity(intent)
        }

        btnRegistroPagos.setOnClickListener {
            val intent = Intent(this, RegistroPagosActivity::class.java)
            startActivity(intent)
        }

        btnGestionPersonas.setOnClickListener {
            val intent = Intent(this, GestionPersonasActivity::class.java)
            startActivity(intent)
        }

        btnGestionActividades.setOnClickListener {
            val intent= Intent(this, GestionActividadesActivity::class.java)
            startActivity(intent)
        }

        btnListaMorosos.setOnClickListener {
            val intent= Intent(this, ListadoMorososActivity::class.java)
            startActivity(intent)
        }

        btnConfiguracionesGlobales.setOnClickListener {
            val intent= Intent(this, ConfiguracionesGlobalesActivity::class.java)
            startActivity(intent)
        }

        btnGestionUsuarios.setOnClickListener {
            val intent= Intent(this, GestionUsuariosActivity::class.java)
            startActivity(intent)
        }

        btnCerrarSesion.setOnClickListener {
            DialogUtils.mostrarConfirmacion(
                activity = this,
                titulo = "Cerrar sesión",
                mensaje = "¿Está seguro de que desea cerrar la sesión?",
                onPositive = {
                    // Redirigir al Login y cerrar todas las actividades de la pila
                    val intent = Intent(this, LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }
            )
        }

    }
}