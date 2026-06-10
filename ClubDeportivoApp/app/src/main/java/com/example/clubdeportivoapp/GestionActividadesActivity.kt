package com.example.clubdeportivoapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

// Modelo de datos (igual que Persona en la otra pantalla)
data class Actividad(
    val id: Int,
    var nombre: String,
    var descripcion: String,
    var costo: Double
)

class GestionActividadesActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var adapter: ArrayAdapter<String>
    private val actividades = mutableListOf<Actividad>()
    private var posicionSeleccionada = -1
    private var ultimoId = 4  // porque cargaremos 3 de ejemplo iniciales

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gestion_actividades)

        listView = findViewById(R.id.listViewActividades)
        val etNombre = findViewById<EditText>(R.id.etNombreNuevo)
        val etDescripcion = findViewById<EditText>(R.id.etDescripcionNuevo)
        val etCosto = findViewById<EditText>(R.id.etCostoNuevo)
        val btnAgregar = findViewById<Button>(R.id.btnAgregarActividad)
        val btnEditar = findViewById<Button>(R.id.btnEditarActividad)
        val btnEliminar = findViewById<Button>(R.id.btnEliminarActividad)
        val btnCerrar = findViewById<Button>(R.id.btnCerrarGestionActividades)

        cargarEjemplos()
        actualizarLista()

        listView.setOnItemClickListener { _, _, position, _ ->
            posicionSeleccionada = position
        }

        // Agregar nueva actividad
        btnAgregar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val descripcion = etDescripcion.text.toString().trim()
            val costoText = etCosto.text.toString().trim()

            if (nombre.isEmpty() || descripcion.isEmpty() || costoText.isEmpty()) {
                DialogUtils.mostrarInfo(this, "Datos incompletos", "Complete todos los campos")
                return@setOnClickListener
            }
            val costo = costoText.toDoubleOrNull()
            if (costo == null) {
                DialogUtils.mostrarInfo(this, "Costo inválido", "Ingrese un número válido")
                return@setOnClickListener
            }
            val nueva = Actividad(ultimoId++, nombre, descripcion, costo)
            actividades.add(nueva)
            actualizarLista()
            // limpiar campos
            etNombre.text.clear()
            etDescripcion.text.clear()
            etCosto.text.clear()
            DialogUtils.mostrarInfo(this, "Agregado", "Actividad añadida correctamente")
        }

        // Editar actividad seleccionada
        btnEditar.setOnClickListener {
            if (posicionSeleccionada == -1) {
                DialogUtils.mostrarInfo(this, "Selección", "Seleccione una actividad")
                return@setOnClickListener
            }
            val actividad = actividades[posicionSeleccionada]
            mostrarDialogoEdicion(actividad)
        }

        // Eliminar actividad seleccionada
        btnEliminar.setOnClickListener {
            if (posicionSeleccionada == -1) {
                DialogUtils.mostrarInfo(this, "Selección", "Seleccione una actividad")
                return@setOnClickListener
            }
            val actividad = actividades[posicionSeleccionada]
            DialogUtils.mostrarConfirmacion(
                activity = this,
                titulo = "Confirmar eliminación",
                mensaje = "¿Eliminar la actividad \"${actividad.nombre}\"?",
                onPositive = {
                    actividades.removeAt(posicionSeleccionada)
                    posicionSeleccionada = -1
                    actualizarLista()
                    DialogUtils.mostrarInfo(this, "Eliminado", "Actividad eliminada")
                }
            )
        }

        btnCerrar.setOnClickListener {
            finish()
        }
    }

    private fun cargarEjemplos() {
        actividades.addAll(listOf(
            Actividad(1, "Natación", "Clase de natación", 5000.0),
            Actividad(2, "Fútbol", "Partidos y entrenamiento", 4000.0),
            Actividad(3, "Yoga", "Clase de yoga", 3500.0)
        ))
        ultimoId = 4
    }

    private fun actualizarLista() {
        val textos = actividades.map { "${it.nombre} - ${it.descripcion} ($${it.costo})" }
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_activated_1, textos)
        listView.adapter = adapter
        listView.choiceMode = ListView.CHOICE_MODE_SINGLE
    }

    private fun mostrarDialogoEdicion(actividad: Actividad) {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 20, 50, 20)
        }

        val etNombre = EditText(this).apply {
            setText(actividad.nombre)
            hint = "Nombre"
        }
        val etDescripcion = EditText(this).apply {
            setText(actividad.descripcion)
            hint = "Descripción"
        }
        val etCosto = EditText(this).apply {
            setText(actividad.costo.toString())
            hint = "Costo"
            inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
        }

        layout.addView(etNombre)
        layout.addView(etDescripcion)
        layout.addView(etCosto)

        val dialog = AlertDialog.Builder(this)
            .setTitle("Editar actividad")
            .setView(layout)
            .setPositiveButton("Guardar") { _, _ ->
                val nuevoNombre = etNombre.text.toString().trim()
                val nuevaDescripcion = etDescripcion.text.toString().trim()
                val nuevoCosto = etCosto.text.toString().toDoubleOrNull()
                if (nuevoNombre.isEmpty() || nuevaDescripcion.isEmpty() || nuevoCosto == null) {
                    DialogUtils.mostrarInfo(this, "Error", "Datos inválidos")
                    return@setPositiveButton
                }
                actividad.nombre = nuevoNombre
                actividad.descripcion = nuevaDescripcion
                actividad.costo = nuevoCosto
                actualizarLista()
                DialogUtils.mostrarInfo(this, "Actualizado", "Actividad modificada")
            }
            .setNegativeButton("Cancelar", null)
            .create()
        //dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.show()
    }
}