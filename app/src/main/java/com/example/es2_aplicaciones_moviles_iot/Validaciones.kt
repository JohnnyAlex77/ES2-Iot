package com.example.es2_aplicaciones_moviles_iot

// Clase utilitaria para realizar todas las validaciones del formulario
object Validaciones {

    // Validar que el campo no esté vacío
    fun validarCampoObligatorio(valor: String): Boolean {
        return valor.isNotBlank()
    }

    // Validar longitud máxima del usuario (máximo 20 caracteres)
    fun validarLongitudUsuario(usuario: String): Boolean {
        return usuario.length <= 20
    }

    // Validar formato de la clave: 6-10 caracteres, al menos 1 mayúscula, 1 minúscula y 1 número
    fun validarFormatoClave(clave: String): Boolean {
        // Verificar longitud
        if (clave.length < 6 || clave.length > 10) {
            return false
        }

        // Verificar que tenga al menos una mayúscula
        val tieneMayuscula = clave.any { it.isUpperCase() }
        // Verificar que tenga al menos una minúscula
        val tieneMinuscula = clave.any { it.isLowerCase() }
        // Verificar que tenga al menos un número
        val tieneNumero = clave.any { it.isDigit() }

        return tieneMayuscula && tieneMinuscula && tieneNumero
    }

    // Validar que las claves coincidan
    fun validarClavesCoinciden(clave: String, reingresoClave: String): Boolean {
        return clave == reingresoClave
    }

    // Validar formato básico de email
    fun validarFormatoEmail(email: String): Boolean {
        val emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\$"
        return email.matches(emailRegex.toRegex())
    }

    // Eliminar espacios en blanco de un texto
    fun eliminarEspacios(texto: String): String {
        return texto.replace("\\s".toRegex(), "")
    }
}