package com.example.clubdeportivoapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

data class Configuracion(
    val id: Int,
    var clave: String,
    var valor: String,
    var descripcion: String
)

class ConfiguracionesGlobalesActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var adapter: ArrayAdapter<String>
    private val configs = mutableListOf<Configuracion>()
    private var posicionSeleccionada = -1
    private var ultimoId = 4

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_configuraciones_globales)

        listView = findViewById(R.id.listViewConfiguraciones)
        val txtClave = findViewById<EditText>(R.id.txtClave)
        val txtValor = findViewById<EditText>(R.id.txtValor)
        val txtDescripcion = findViewById<EditText>(R.id.txtDescripcionConfig)
        val btnAgregar = findViewById<Button>(R.id.btnAgregarConfig)
        val btnEditar = findViewById<Button>(R.id.btnEditarConfig)
        val btnEliminar = findViewById<Button>(R.id.btnEliminarConfig)
        val btnCerrar = findViewById<Button>(R.id.btnCerrarConfig)

        cargarEjemplos()
        actualizarLista()

        listView.setOnItemClickListener { _, _, position, _ ->
            posicionSeleccionada = position
        }

        btnAgregar.setOnClickListener {
            val clave = txtClave.text.toString().trim()
            val valor = txtValor.text.toString().trim()
            val desc = txtDescripcion.text.toString().trim()
            if (clave.isEmpty() || valor.isEmpty()) {
                DialogUtils.mostrarInfo(this, "Datos incompletos", "Clave y Valor son obligatorios")
                return@setOnClickListener
            }
            val nueva = Configuracion(ultimoId++, clave, valor, desc)
            configs.add(nueva)
            actualizarLista()
            txtClave.text.clear()
            txtValor.text.clear()
            txtDescripcion.text.clear()
            DialogUtils.mostrarInfo(this, "Agregado", "Configuración añadida correctamente")
        }

        btnEditar.setOnClickListener {
            if (posicionSeleccionada == -1) {
                DialogUtils.mostrarInfo(this, "Selección", "Seleccione una configuración")
                return@setOnClickListener
            }
            val config = configs[posicionSeleccionada]
            mostrarDialogoEdicion(config)
        }

        btnEliminar.setOnClickListener {
            if (posicionSeleccionada == -1) {
                DialogUtils.mostrarInfo(this, "Selección", "Seleccione una configuración")
                return@setOnClickListener
            }
            val config = configs[posicionSeleccionada]
            DialogUtils.mostrarConfirmacion(
                activity = this,
                titulo = "Confirmar eliminación",
                mensaje = "¿Eliminar la configuración '${config.clave}'?",
                onPositive = {
                    configs.removeAt(posicionSeleccionada)
                    posicionSeleccionada = -1
                    actualizarLista()
                    DialogUtils.mostrarInfo(this, "Eliminado", "Configuración eliminada")
                }
            )
        }

        btnCerrar.setOnClickListener {
            finish()
        }
    }

    private fun cargarEjemplos() {
        configs.addAll(listOf(
            Configuracion(1, "monto_cuota_mensual", "5000", "Monto de la cuota mensual para socios"),
            Configuracion(2, "monto_acceso_diario", "2500", "Monto del acceso diario para no socios"),
            Configuracion(3, "dias_vencimiento", "30", "Días para vencimiento de cuota")
        ))
        ultimoId = 4
    }

    private fun actualizarLista() {
        val textos = configs.map { "${it.clave} = ${it.valor} (${it.descripcion})" }
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_activated_1, textos)
        listView.adapter = adapter
        listView.choiceMode = ListView.CHOICE_MODE_SINGLE
    }

    private fun mostrarDialogoEdicion(config: Configuracion) {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 20, 50, 20)
        }

        // Todas las variables con prefijo txt (coherente con el resto)
        val txtClaveEdit = EditText(this).apply {
            setText(config.clave)
            hint = "Clave"
        }
        val txtValorEdit = EditText(this).apply {
            setText(config.valor)
            hint = "Valor"
        }
        val txtDescEdit = EditText(this).apply {
            setText(config.descripcion)
            hint = "Descripción"
        }

        layout.addView(txtClaveEdit)
        layout.addView(txtValorEdit)
        layout.addView(txtDescEdit)

        val dialog = AlertDialog.Builder(this)
            .setTitle("Editar configuración")
            .setView(layout)
            .setPositiveButton("Guardar") { _, _ ->
                val nuevaClave = txtClaveEdit.text.toString().trim()
                val nuevoValor = txtValorEdit.text.toString().trim()
                val nuevaDesc = txtDescEdit.text.toString().trim()
                if (nuevaClave.isEmpty() || nuevoValor.isEmpty()) {
                    DialogUtils.mostrarInfo(this, "Error", "Clave y Valor no pueden estar vacíos")
                    return@setPositiveButton
                }
                config.clave = nuevaClave
                config.valor = nuevoValor
                config.descripcion = nuevaDesc
                actualizarLista()
                DialogUtils.mostrarInfo(this, "Actualizado", "Configuración modificada")
            }
            .setNegativeButton("Cancelar", null)
            .create()
        //dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.show()
    }
}