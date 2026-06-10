package com.example.clubdeportivoapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

// Clase específica para morosos (sin conflicto con Persona)
data class Moroso(
    val id: Int,
    val dni: String,
    val nombreCompleto: String,
    val fechaVencimiento: String,
    val deuda: Double,
    val mesesMora: Int
)

class ListadoMorososActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var adapter: ArrayAdapter<String>
    private val morosos = mutableListOf<Moroso>()
    private var posicionSeleccionada = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_listado_morosos)

        listView = findViewById(R.id.listViewMorosos)
        val btnImprimir = findViewById<Button>(R.id.btnImprimirListado)
        val btnVerEstado = findViewById<Button>(R.id.btnVerEstado)
        val btnCerrar = findViewById<Button>(R.id.btnCerrarMorosos)

        cargarMorososEjemplo()
        actualizarLista()

        listView.setOnItemClickListener { _, _, position, _ ->
            posicionSeleccionada = position
        }

        btnImprimir.setOnClickListener {
            DialogUtils.mostrarInfo(
                activity = this,
                titulo = "Imprimir listado",
                mensaje = "Funcionalidad de impresión (PDF) simulada.\nSe generarían todos los morosos actuales."
            )
        }

        btnVerEstado.setOnClickListener {
            if (posicionSeleccionada == -1) {
                DialogUtils.mostrarInfo(
                    activity = this,
                    titulo = "Selección requerida",
                    mensaje = "Seleccione un moroso de la lista para ver su estado de cuenta."
                )
                return@setOnClickListener
            }
            val m = morosos[posicionSeleccionada]
            val mensaje = """
                Moroso: ${m.nombreCompleto}
                DNI: ${m.dni}
                Vencimiento: ${m.fechaVencimiento}
                Deuda: $${m.deuda}
                Meses de mora: ${m.mesesMora}
            """.trimIndent()
            DialogUtils.mostrarInfo(
                activity = this,
                titulo = "Estado de cuenta",
                mensaje = mensaje
            )
        }

        btnCerrar.setOnClickListener {
            finish()
        }
    }

    private fun cargarMorososEjemplo() {
        morosos.addAll(listOf(
            Moroso(1, "11111111", "Ana Giménez", "10/10/2025", 10000.0, 2),
            Moroso(2, "44444445", "Inés Balboa", "09/11/2025", 5000.0, 1),
            Moroso(3, "55555556", "Julián Castro", "09/11/2025", 5000.0, 1)
        ))
    }

    private fun actualizarLista() {
        val textos = morosos.map { "${it.nombreCompleto} - DNI: ${it.dni} - Deuda: $${it.deuda} (${it.mesesMora} meses mora)" }
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_activated_1, textos)
        listView.adapter = adapter
        listView.choiceMode = ListView.CHOICE_MODE_SINGLE
    }
}