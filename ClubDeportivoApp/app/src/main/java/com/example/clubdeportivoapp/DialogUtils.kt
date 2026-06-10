package com.example.clubdeportivoapp

import android.app.AlertDialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.view.LayoutInflater
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

object DialogUtils {

    fun mostrarInfo(
        activity: AppCompatActivity,
        titulo: String,
        mensaje: String,
        textoBoton: String = "OK",
        onOk: (() -> Unit)? = null
    ) {
        val dialogView = LayoutInflater.from(activity).inflate(R.layout.dialog_info, null)
        val tvTitulo = dialogView.findViewById<TextView>(R.id.titulo)
        val tvMensaje = dialogView.findViewById<TextView>(R.id.mensaje)
        val btnOk = dialogView.findViewById<Button>(R.id.btnOk)

        tvTitulo.text = titulo
        tvMensaje.text = mensaje
        btnOk.text = textoBoton

        val dialog = AlertDialog.Builder(activity)
            .setView(dialogView)
            .create()
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        btnOk.setOnClickListener {
            onOk?.invoke()
            dialog.dismiss()
        }

        dialog.show()
    }

    fun mostrarConfirmacion(
        activity: AppCompatActivity,
        titulo: String,
        mensaje: String,
        textoPositivo: String = "Sí",
        textoNegativo: String = "No",
        onPositive: () -> Unit,
        onNegative: (() -> Unit)? = null
    ) {
        val dialogView = LayoutInflater.from(activity).inflate(R.layout.dialog_confirmacion, null)
        val tvTitulo = dialogView.findViewById<TextView>(R.id.titulo)
        val tvMensaje = dialogView.findViewById<TextView>(R.id.mensaje)
        val btnPositivo = dialogView.findViewById<Button>(R.id.btnPositivo)
        val btnNegativo = dialogView.findViewById<Button>(R.id.btnNegativo)

        tvTitulo.text = titulo
        tvMensaje.text = mensaje
        btnPositivo.text = textoPositivo
        btnNegativo.text = textoNegativo

        val dialog = AlertDialog.Builder(activity)
            .setView(dialogView)
            .create()
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        btnPositivo.setOnClickListener {
            onPositive()
            dialog.dismiss()
        }

        btnNegativo.setOnClickListener {
            onNegative?.invoke()
            dialog.dismiss()
        }

        dialog.show()
    }





}