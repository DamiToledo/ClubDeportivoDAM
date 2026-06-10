package com.example.clubdeportivoapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity

class InscripcionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inscripcion)

        val btnRegistrarSocio = findViewById<Button>(R.id.btnRegistrarSocio)
        btnRegistrarSocio.setOnClickListener {
            DialogUtils.mostrarConfirmacion(
                activity = this,
                titulo = "Confirmar Registro",
                mensaje = "¿Desea registrar al Socio y pagar la primera cuota?",
                onPositive = {
                    DialogUtils.mostrarInfo(
                        activity = this,
                        titulo = "Registro exitoso",
                        mensaje = "Socio registrado correctamente.\nCarnet generado."
                    )
                }
            )
        }

        val btnRegistrarAcceso = findViewById<Button>(R.id.btnRegistrarAcceso)
        btnRegistrarAcceso.setOnClickListener {
            DialogUtils.mostrarConfirmacion(
                activity = this,
                titulo = "Confirmar Acceso",
                mensaje = "¿Desea registrar el acceso diario y cobrar el monto?",
                onPositive = {
                    DialogUtils.mostrarInfo(
                        activity = this,
                        titulo = "Acceso registrado",
                        mensaje = "Acceso diario registrado correctamente."
                    )
                }
            )
        }

        val txtFechaNacimiento = findViewById<EditText>(R.id.txtFechaNacimiento)
        txtFechaNacimiento.setOnClickListener {
            val calendario = java.util.Calendar.getInstance()
            val year = calendario.get(java.util.Calendar.YEAR)
            val month = calendario.get(java.util.Calendar.MONTH)
            val day = calendario.get(java.util.Calendar.DAY_OF_MONTH)
            val datePicker = android.app.DatePickerDialog(this, { _, y, m, d ->
                val fecha = "$d/${m + 1}/$y"
                txtFechaNacimiento.setText(fecha)
            }, year, month, day)
            datePicker.show()
        }

        val rgTipo = findViewById<RadioGroup>(R.id.rgTipo)
        val panelSocio = findViewById<LinearLayout>(R.id.panelSocio)
        val panelNoSocio = findViewById<LinearLayout>(R.id.panelNoSocio)

        rgTipo.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.rbSocio -> {
                    panelSocio.visibility = android.view.View.VISIBLE
                    panelNoSocio.visibility = android.view.View.GONE
                }
                R.id.rbNoSocio -> {
                    panelSocio.visibility = android.view.View.GONE
                    panelNoSocio.visibility = android.view.View.VISIBLE
                }
                else -> {
                    panelSocio.visibility = android.view.View.GONE
                    panelNoSocio.visibility = android.view.View.GONE
                }
            }
        }

        val btnCancelar = findViewById<Button>(R.id.btnCancelar)
        btnCancelar.setOnClickListener {
            DialogUtils.mostrarConfirmacion(
                activity = this,
                titulo = "Cancelar inscripción",
                mensaje = "¿Está seguro de que desea cancelar?",
                onPositive = {
                    finish()
                }
            )
        }
    }
}