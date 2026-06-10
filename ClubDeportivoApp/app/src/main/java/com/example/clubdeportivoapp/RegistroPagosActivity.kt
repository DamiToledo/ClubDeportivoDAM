package com.example.clubdeportivoapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class RegistroPagosActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro_pagos)

        val txtBuscar = findViewById<EditText>(R.id.txtBuscar)
        val btnBuscar = findViewById<Button>(R.id.btnBuscar)
        val cardInfoSocio = findViewById<CardView>(R.id.cardInfoSocio)
        val txtInfo = findViewById<TextView>(R.id.txtInfo)
        val txtMonto = findViewById<EditText>(R.id.txtMonto)
        val spConcepto = findViewById<Spinner>(R.id.spConcepto)
        val spFormaPago = findViewById<Spinner>(R.id.spFormaPago)
        val spActividad = findViewById<Spinner>(R.id.spActividad)
        val btnRegistrarPago = findViewById<Button>(R.id.btnRegistrarPago)
        val btnLimpiar = findViewById<Button>(R.id.btnLimpiar)
        val btnReimprimir = findViewById<Button>(R.id.btnReimprimir)
        val btnCerrar = findViewById<Button>(R.id.btnCerrar)

        // Configurar Spinners con texto blanco (usando el layout personalizado)
        val conceptos = resources.getStringArray(R.array.conceptos_array)
        val adaptadorConcepto = ArrayAdapter(this, R.layout.spinner_item_white, conceptos)
        adaptadorConcepto.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spConcepto.adapter = adaptadorConcepto

        val formasPago = resources.getStringArray(R.array.formas_pago_array)
        val adaptadorFormaPago = ArrayAdapter(this, R.layout.spinner_item_white, formasPago)
        adaptadorFormaPago.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spFormaPago.adapter = adaptadorFormaPago

        val actividades = resources.getStringArray(R.array.actividades_array)
        val adaptadorActividad = ArrayAdapter(this, R.layout.spinner_item_white, actividades)
        adaptadorActividad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spActividad.adapter = adaptadorActividad

        // Búsqueda de socio (simulada, con diálogo informativo en lugar de Toast)
        btnBuscar.setOnClickListener {
            val dniCarnet = txtBuscar.text.toString().trim()
            if (dniCarnet.isNotEmpty()) {
                txtInfo.text = "DNI: $dniCarnet\nNombre: Juan Pérez\nTipo: Socio\nEstado: Al día\nÚlt. Pago: 10/03/2026\nVencimiento: 10/04/2026\nMora: 0 meses"
                cardInfoSocio.visibility = android.view.View.VISIBLE
                DialogUtils.mostrarInfo(
                    activity = this,
                    titulo = "Búsqueda exitosa",
                    mensaje = "Socio encontrado (demo)"
                )
            } else {
                DialogUtils.mostrarInfo(
                    activity = this,
                    titulo = "Dato requerido",
                    mensaje = "Ingrese un DNI / Carnet para buscar."
                )
            }
        }

        // Confirmación de pago
        btnRegistrarPago.setOnClickListener {
            val monto = txtMonto.text.toString()
            if (monto.isEmpty()) {
                DialogUtils.mostrarInfo(
                    activity = this,
                    titulo = "Monto requerido",
                    mensaje = "Debe ingresar un monto a pagar."
                )
                return@setOnClickListener
            }
            val concepto = spConcepto.selectedItem.toString()
            val formaPago = spFormaPago.selectedItem.toString()
            val actividad = spActividad.selectedItem.toString()

            DialogUtils.mostrarConfirmacion(
                activity = this,
                titulo = "Confirmar pago",
                mensaje = "¿Registrar pago de $$monto por $concepto con $formaPago?\nActividad: $actividad",
                onPositive = {
                    DialogUtils.mostrarInfo(
                        activity = this,
                        titulo = "Pago registrado",
                        mensaje = "Pago registrado con éxito.\nComprobante generado."
                    )
                }
            )
        }

        // Limpiar formulario
        btnLimpiar.setOnClickListener {
            txtBuscar.text.clear()
            txtMonto.text.clear()
            spConcepto.setSelection(0)
            spFormaPago.setSelection(0)
            spActividad.setSelection(0)
            cardInfoSocio.visibility = android.view.View.GONE
            txtInfo.text = "DNI: - \nNombre: - \nTipo: - \nEstado: - \nÚlt. Pago: - \nVencimiento: - \nMora: -"
            DialogUtils.mostrarInfo(
                activity = this,
                titulo = "Formulario limpiado",
                mensaje = "Todos los campos se han restablecido."
            )
        }

        // Reimprimir (simulado)
        btnReimprimir.setOnClickListener {
            DialogUtils.mostrarInfo(
                activity = this,
                titulo = "Reimpresión",
                mensaje = "Reimprimiendo último comprobante (demo)."
            )
        }

        // Cerrar pantalla (sin confirmación, pero si quieres añadirla, usa mostrarConfirmacion)
        btnCerrar.setOnClickListener {
            finish()
        }
    }
}