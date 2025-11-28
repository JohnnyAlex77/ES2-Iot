package com.example.es2_aplicaciones_moviles_iot

import android.content.res.Configuration
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.es2_aplicaciones_moviles_iot.databinding.ActivityMainBinding
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    // Declaración de variables usando View Binding
    private lateinit var binding: ActivityMainBinding
    private val listaUsuarios = mutableListOf<Usuario>() // Lista para almacenar usuarios

    // Referencias a los layouts de error
    private lateinit var tilUsuario: TextInputLayout
    private lateinit var tilClave: TextInputLayout
    private lateinit var tilReingresoClave: TextInputLayout
    private lateinit var tilCorreo: TextInputLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicializar View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configurar layout según orientación
        configurarLayoutPorOrientacion()

        // Inicializar referencias a los TextInputLayout
        inicializarVistas()

        // Configurar los listeners de los campos
        configurarListeners()

        // Configurar el botón registrar
        configurarBotonRegistrar()
    }

    // Método para configurar el layout según la orientación
    private fun configurarLayoutPorOrientacion() {
        val orientation = resources.configuration.orientation

        if (orientation == Configuration.ORIENTATION_LANDSCAPE) {
            // Configuración para horizontal
            configurarLayoutHorizontal()
        } else {
            // Configuración para vertical (por defecto)
            configurarLayoutVertical()
        }
    }

    // Configurar layout para orientación vertical
    private fun configurarLayoutVertical() {
        // En vertical, todo permanece como está en el XML
        // El botón ya está centrado en el XML, no necesitamos cambios
    }

    // Configurar layout para orientación horizontal
    private fun configurarLayoutHorizontal() {
        val containerClaves = binding.containerClaves

        // Cambiar a orientación horizontal para las claves
        containerClaves?.orientation = LinearLayout.HORIZONTAL

        // Configurar layout params para dividir el espacio
        val layoutParams = LinearLayout.LayoutParams(
            0,
            LinearLayout.LayoutParams.WRAP_CONTENT,
            1f
        )
        layoutParams.setMargins(0, 0, 8, 0)
        binding.tilClave.layoutParams = layoutParams

        val layoutParams2 = LinearLayout.LayoutParams(
            0,
            LinearLayout.LayoutParams.WRAP_CONTENT,
            1f
        )
        layoutParams2.setMargins(8, 0, 0, 0)
        binding.tilReingresoClave.layoutParams = layoutParams2

        // Botón alineado a la derecha en horizontal
        val buttonParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        buttonParams.gravity = android.view.Gravity.END
        binding.btnRegistrar.layoutParams = buttonParams
    }

    // Inicializar referencias a las vistas
    private fun inicializarVistas() {
        tilUsuario = binding.tilUsuario
        tilClave = binding.tilClave
        tilReingresoClave = binding.tilReingresoClave
        tilCorreo = binding.tilCorreo
    }

    // Configurar listeners para validación en tiempo real
    private fun configurarListeners() {
        // Listener para campo Usuario
        binding.etUsuario.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                validarUsuario()
                actualizarEstadoBoton()
            }
        }

        // Listener para campo Clave
        binding.etClave.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                validarClave()
                validarReingresoClave()
                actualizarEstadoBoton()
            }
        }

        // Listener para campo Reingreso Clave
        binding.etReingresoClave.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                validarReingresoClave()
                actualizarEstadoBoton()
            }
        }

        // Listener para campo Correo
        binding.etCorreo.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                validarCorreo()
                actualizarEstadoBoton()
            }
        }

        // Listeners para validación mientras se escribe
        binding.etUsuario.addTextChangedListener(createTextWatcher { validarUsuario() })
        binding.etClave.addTextChangedListener(createTextWatcher {
            validarClave()
            validarReingresoClave()
        })
        binding.etReingresoClave.addTextChangedListener(createTextWatcher { validarReingresoClave() })
        binding.etCorreo.addTextChangedListener(createTextWatcher { validarCorreo() })
    }

    // Crear TextWatcher simplificado
    private fun createTextWatcher(afterTextChanged: () -> Unit) =
        object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: android.text.Editable?) {
                afterTextChanged()
                actualizarEstadoBoton()
            }
        }

    // Configurar el botón registrar
    private fun configurarBotonRegistrar() {
        binding.btnRegistrar.setOnClickListener {
            if (validarFormularioCompleto()) {
                registrarUsuario()
            }
        }
    }

    // Validar campo Usuario
    private fun validarUsuario(): Boolean {
        val usuario = binding.etUsuario.text.toString().trim()
        var esValido = true

        // Limpiar espacios
        val usuarioSinEspacios = Validaciones.eliminarEspacios(usuario)
        if (usuario != usuarioSinEspacios) {
            binding.etUsuario.setText(usuarioSinEspacios)
        }

        // Validaciones
        if (!Validaciones.validarCampoObligatorio(usuarioSinEspacios)) {
            tilUsuario.error = getString(R.string.error_campo_obligatorio)
            esValido = false
        } else if (!Validaciones.validarLongitudUsuario(usuarioSinEspacios)) {
            tilUsuario.error = getString(R.string.error_longitud_usuario)
            esValido = false
        } else {
            tilUsuario.error = null
        }

        return esValido
    }

    // Validar campo Clave
    private fun validarClave(): Boolean {
        val clave = binding.etClave.text.toString()
        var esValido = true

        // Limpiar espacios
        val claveSinEspacios = Validaciones.eliminarEspacios(clave)
        if (clave != claveSinEspacios) {
            binding.etClave.setText(claveSinEspacios)
        }

        // Validaciones
        if (!Validaciones.validarCampoObligatorio(claveSinEspacios)) {
            tilClave.error = getString(R.string.error_campo_obligatorio)
            esValido = false
        } else if (!Validaciones.validarFormatoClave(claveSinEspacios)) {
            tilClave.error = getString(R.string.error_formato_clave)
            esValido = false
        } else {
            tilClave.error = null
        }

        return esValido
    }

    // Validar campo Reingreso Clave
    private fun validarReingresoClave(): Boolean {
        val clave = binding.etClave.text.toString()
        val reingresoClave = binding.etReingresoClave.text.toString()
        var esValido = true

        // Limpiar espacios
        val reingresoClaveSinEspacios = Validaciones.eliminarEspacios(reingresoClave)
        if (reingresoClave != reingresoClaveSinEspacios) {
            binding.etReingresoClave.setText(reingresoClaveSinEspacios)
        }

        // Validaciones
        if (!Validaciones.validarCampoObligatorio(reingresoClaveSinEspacios)) {
            tilReingresoClave.error = getString(R.string.error_campo_obligatorio)
            esValido = false
        } else if (!Validaciones.validarClavesCoinciden(clave, reingresoClaveSinEspacios)) {
            tilReingresoClave.error = getString(R.string.error_claves_no_coinciden)
            esValido = false
        } else {
            tilReingresoClave.error = null
        }

        return esValido
    }

    // Validar campo Correo
    private fun validarCorreo(): Boolean {
        val correo = binding.etCorreo.text.toString().trim()
        var esValido = true

        // Limpiar espacios
        val correoSinEspacios = Validaciones.eliminarEspacios(correo)
        if (correo != correoSinEspacios) {
            binding.etCorreo.setText(correoSinEspacios)
        }

        // Validaciones
        if (!Validaciones.validarCampoObligatorio(correoSinEspacios)) {
            tilCorreo.error = getString(R.string.error_campo_obligatorio)
            esValido = false
        } else if (!Validaciones.validarFormatoEmail(correoSinEspacios)) {
            tilCorreo.error = getString(R.string.error_formato_email)
            esValido = false
        } else {
            tilCorreo.error = null
        }

        return esValido
    }

    // Validar formulario completo
    private fun validarFormularioCompleto(): Boolean {
        return validarUsuario() &&
                validarClave() &&
                validarReingresoClave() &&
                validarCorreo()
    }

    // Actualizar estado del botón
    private fun actualizarEstadoBoton() {
        binding.btnRegistrar.isEnabled = validarFormularioCompleto()
    }

    // Registrar usuario
    private fun registrarUsuario() {
        val usuario = Validaciones.eliminarEspacios(binding.etUsuario.text.toString())
        val clave = Validaciones.eliminarEspacios(binding.etClave.text.toString())
        val correo = Validaciones.eliminarEspacios(binding.etCorreo.text.toString())

        // Crear y agregar usuario
        val nuevoUsuario = Usuario(usuario, clave, correo)
        listaUsuarios.add(nuevoUsuario)

        // Mostrar Toast
        val mensaje = "Usuario $usuario registrado" // Mensaje directo sin usar strings.xml
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()

        // Logs
        Log.d("REGISTRO_USUARIO", "Nuevo usuario: $nuevoUsuario")
        Log.d("REGISTRO_USUARIO", "Total usuarios: ${listaUsuarios.size}")

        // Mostrar todos los usuarios
        listaUsuarios.forEachIndexed { index, user ->
            Log.d("LISTA_USUARIOS", "Usuario ${index + 1}: $user")
        }

        // Limpiar campos
        limpiarCampos()
    }

    // Limpiar campos después del registro
    private fun limpiarCampos() {
        binding.etUsuario.text?.clear()
        binding.etClave.text?.clear()
        binding.etReingresoClave.text?.clear()
        binding.etCorreo.text?.clear()

        // Limpiar errores
        tilUsuario.error = null
        tilClave.error = null
        tilReingresoClave.error = null
        tilCorreo.error = null

        // Deshabilitar botón
        binding.btnRegistrar.isEnabled = false

        // Regresar foco al primer campo
        binding.etUsuario.requestFocus()
    }

    // Manejar cambios de configuración (rotación)
    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        configurarLayoutPorOrientacion()
    }
}