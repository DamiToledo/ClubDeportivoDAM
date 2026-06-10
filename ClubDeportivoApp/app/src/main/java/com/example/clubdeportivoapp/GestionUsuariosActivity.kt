package com.example.clubdeportivoapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

data class Usuario(
    val id: Int,
    var nombreUsuario: String,
    var contrasena: String,
    var rol: String
)

class GestionUsuariosActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var adapter: ArrayAdapter<String>
    private val usuarios = mutableListOf<Usuario>()
    private var posicionSeleccionada = -1
    private var ultimoId = 4 // porque cargaremos 3 de ejemplo

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gestion_usuario)

        listView = findViewById(R.id.listViewUsuarios)
        val txtUsuario = findViewById<EditText>(R.id.txtUsuario)
        val txtPass = findViewById<EditText>(R.id.txtPass)
        val spinnerRol = findViewById<Spinner>(R.id.spinnerRol)
        val btnAgregar = findViewById<Button>(R.id.btnAgregarUsuario)
        val btnEditar = findViewById<Button>(R.id.btnEditarUsuario)
        val btnEliminar = findViewById<Button>(R.id.btnEliminarUsuario)
        val btnCerrar = findViewById<Button>(R.id.btnCerrarUsuario)

        // Configurar Spinner de roles con texto blanco
        val roles = resources.getStringArray(R.array.roles_array)
        val adaptadorRol = ArrayAdapter(this, R.layout.spinner_item_white, roles)
        adaptadorRol.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerRol.adapter = adaptadorRol

        cargarEjemplos()
        actualizarLista()

        listView.setOnItemClickListener { _, _, position, _ ->
            posicionSeleccionada = position
        }

        // Agregar nuevo usuario
        btnAgregar.setOnClickListener {
            val nombre = txtUsuario.text.toString().trim()
            val pass = txtPass.text.toString().trim()
            val rol = spinnerRol.selectedItem.toString()

            if (nombre.isEmpty() || pass.isEmpty()) {
                DialogUtils.mostrarInfo(this, "Datos incompletos", "Usuario y contraseña son obligatorios")
                return@setOnClickListener
            }
            val nuevo = Usuario(ultimoId++, nombre, pass, rol)
            usuarios.add(nuevo)
            actualizarLista()
            txtUsuario.text.clear()
            txtPass.text.clear()
            spinnerRol.setSelection(0)
            DialogUtils.mostrarInfo(this, "Agregado", "Usuario añadido correctamente")
        }

        // Editar usuario seleccionado
        btnEditar.setOnClickListener {
            if (posicionSeleccionada == -1) {
                DialogUtils.mostrarInfo(this, "Selección", "Seleccione un usuario")
                return@setOnClickListener
            }
            val usuario = usuarios[posicionSeleccionada]
            mostrarDialogoEdicion(usuario)
        }

        // Eliminar usuario seleccionado
        btnEliminar.setOnClickListener {
            if (posicionSeleccionada == -1) {
                DialogUtils.mostrarInfo(this, "Selección", "Seleccione un usuario")
                return@setOnClickListener
            }
            val usuario = usuarios[posicionSeleccionada]
            DialogUtils.mostrarConfirmacion(
                activity = this,
                titulo = "Confirmar eliminación",
                mensaje = "¿Eliminar al usuario '${usuario.nombreUsuario}'?",
                onPositive = {
                    usuarios.removeAt(posicionSeleccionada)
                    posicionSeleccionada = -1
                    actualizarLista()
                    DialogUtils.mostrarInfo(this, "Eliminado", "Usuario eliminado")
                }
            )
        }

        btnCerrar.setOnClickListener {
            finish()
        }
    }

    private fun cargarEjemplos() {
        usuarios.addAll(listOf(
            Usuario(1, "admin", "1234", "Administrador"),
            Usuario(2, "recepcionista1", "1234", "Recepcionista"),
            Usuario(3, "jperez", "5678", "Recepcionista")
        ))
        ultimoId = 4
    }

    private fun actualizarLista() {
        val textos = usuarios.map { "${it.nombreUsuario} - ${it.rol}" }
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_activated_1, textos)
        listView.adapter = adapter
        listView.choiceMode = ListView.CHOICE_MODE_SINGLE
    }

    private fun mostrarDialogoEdicion(usuario: Usuario) {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 20, 50, 20)
        }

        val txtNombreEdit = EditText(this).apply {
            setText(usuario.nombreUsuario)
            hint = "Nombre de usuario"
        }
        val txtPassEdit = EditText(this).apply {
            setText(usuario.contrasena)
            hint = "Contraseña"
            inputType = android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
        }
        // Spinner para rol en el diálogo (usamos un Spinner con los mismos roles)
        val spinnerRolEdit = Spinner(this)
        val roles = resources.getStringArray(R.array.roles_array)
        val adaptadorRolEdit = ArrayAdapter(this, R.layout.spinner_item_white, roles)
        adaptadorRolEdit.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerRolEdit.adapter = adaptadorRolEdit
        // Seleccionar el rol actual del usuario
        val posicionRol = roles.indexOfFirst { it.equals(usuario.rol, ignoreCase = true) }
        if (posicionRol >= 0) spinnerRolEdit.setSelection(posicionRol)

        layout.addView(txtNombreEdit)
        layout.addView(txtPassEdit)
        layout.addView(spinnerRolEdit)

        val dialog = AlertDialog.Builder(this)
            .setTitle("Editar usuario")
            .setView(layout)
            .setPositiveButton("Guardar") { _, _ ->
                val nuevoNombre = txtNombreEdit.text.toString().trim()
                val nuevaPass = txtPassEdit.text.toString().trim()
                val nuevoRol = spinnerRolEdit.selectedItem.toString()
                if (nuevoNombre.isEmpty() || nuevaPass.isEmpty()) {
                    DialogUtils.mostrarInfo(this, "Error", "Usuario y contraseña no pueden estar vacíos")
                    return@setPositiveButton
                }
                usuario.nombreUsuario = nuevoNombre
                usuario.contrasena = nuevaPass
                usuario.rol = nuevoRol
                actualizarLista()
                DialogUtils.mostrarInfo(this, "Actualizado", "Usuario modificado correctamente")
            }
            .setNegativeButton("Cancelar", null)
            .create()
        //dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.show()
    }
}