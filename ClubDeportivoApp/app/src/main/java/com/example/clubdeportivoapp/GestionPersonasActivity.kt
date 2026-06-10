package com.example.clubdeportivoapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

data class Persona(
    val id: Int,
    var dni: String,
    var nombre: String,
    var apellido: String,
    var telefono: String,
    var email: String,
    var tipo: String,
    var estado: String
)

class GestionPersonasActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var adapter: ArrayAdapter<String>
    private val personas = mutableListOf<Persona>()
    private var posicionSeleccionada = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gestion_personas)

        listView = findViewById(R.id.listViewPersonas)
        val txtBuscar = findViewById<EditText>(R.id.txtBuscarPersona)
        val btnBuscar = findViewById<Button>(R.id.btnBuscarPersona)
        val btnEditar = findViewById<Button>(R.id.btnEditarPersona)
        val btnDarBaja = findViewById<Button>(R.id.btnDarBaja)
        val btnImprimir = findViewById<Button>(R.id.btnImprimirListado)
        val btnCerrar = findViewById<Button>(R.id.btnCerrarGestionPersonas)

        cargarEjemplos()
        actualizarLista(personas)

        // Seleccionar persona al tocar una fila
        listView.setOnItemClickListener { _, _, position, _ ->
            posicionSeleccionada = position
        }

        // Búsqueda con diálogo informativo si no hay resultados
        btnBuscar.setOnClickListener {
            val texto = txtBuscar.text.toString().trim()
            if (texto.isEmpty()) {
                actualizarLista(personas)
            } else {
                val filtrados = personas.filter {
                    it.dni.contains(texto, true) ||
                            it.nombre.contains(texto, true) ||
                            it.apellido.contains(texto, true)
                }
                if (filtrados.isEmpty()) {
                    DialogUtils.mostrarInfo(
                        activity = this,
                        titulo = "Búsqueda sin resultados",
                        mensaje = "No hay personas que coincidan con \"$texto\"."
                    )
                    actualizarLista(personas) // muestra la lista completa
                } else {
                    actualizarLista(filtrados)
                }
            }
        }

        // Editar persona seleccionada
        btnEditar.setOnClickListener {
            if (posicionSeleccionada == -1) {
                DialogUtils.mostrarInfo(this, "Selección", "Seleccione una persona")
                return@setOnClickListener
            }
            val persona = personas[posicionSeleccionada]
            mostrarDialogoEdicionCompleto(persona)
        }

        // Dar de baja (eliminar)
        btnDarBaja.setOnClickListener {
            if (posicionSeleccionada == -1) {
                DialogUtils.mostrarInfo(this, "Selección", "Seleccione una persona")
                return@setOnClickListener
            }
            DialogUtils.mostrarConfirmacion(
                activity = this,
                titulo = "Confirmar baja",
                mensaje = "¿Dar de baja a ${personas[posicionSeleccionada].nombre} ${personas[posicionSeleccionada].apellido}?",
                onPositive = {
                    personas.removeAt(posicionSeleccionada)
                    posicionSeleccionada = -1
                    actualizarLista(personas)
                    DialogUtils.mostrarInfo(this, "Baja", "Persona eliminada")
                }
            )
        }

        btnImprimir.setOnClickListener {
            DialogUtils.mostrarInfo(this, "Imprimir", "Listado generado (demo)")
        }

        btnCerrar.setOnClickListener {
            finish()
        }
    }

    private fun cargarEjemplos() {
        personas.addAll(listOf(
            Persona(1, "40123456", "Juan", "Pérez", "3512345678", "juan@mail.com", "Socio", "Al día"),
            Persona(2, "40234567", "Ana", "Giménez", "3513456789", "ana@mail.com", "Socio", "Moroso"),
            Persona(3, "40345678", "Laura", "Díaz", "3514567890", "laura@mail.com", "No Socio", "Acceso diario")
        ))
    }

    private fun actualizarLista(lista: List<Persona>) {
        val textos = lista.map { "${it.dni} - ${it.nombre} ${it.apellido} (${it.tipo})" }
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_activated_1, textos)
        listView.adapter = adapter
        listView.choiceMode = ListView.CHOICE_MODE_SINGLE
    }

    private fun mostrarDialogoEdicionCompleto(persona: Persona) {
        // Crear un layout dinámico con varios EditText
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 20, 50, 20)
        }

        val etNombre = EditText(this).apply {
            setText(persona.nombre)
            hint = "Nombre"
        }
        val etApellido = EditText(this).apply {
            setText(persona.apellido)
            hint = "Apellido"
        }
        val etTelefono = EditText(this).apply {
            setText(persona.telefono)
            hint = "Teléfono"
        }
        val etEmail = EditText(this).apply {
            setText(persona.email)
            hint = "Email"
        }

        layout.addView(etNombre)
        layout.addView(etApellido)
        layout.addView(etTelefono)
        layout.addView(etEmail)

        val dialog = AlertDialog.Builder(this)
            .setTitle("Editar ${persona.nombre} ${persona.apellido}")
            .setView(layout)
            .setPositiveButton("Guardar") { _, _ ->
                persona.nombre = etNombre.text.toString()
                persona.apellido = etApellido.text.toString()
                persona.telefono = etTelefono.text.toString()
                persona.email = etEmail.text.toString()
                actualizarLista(personas)
                DialogUtils.mostrarInfo(this, "Actualizado", "Datos modificados correctamente")
            }
            .setNegativeButton("Cancelar", null)
            .create()
        //dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.show()
    }
}