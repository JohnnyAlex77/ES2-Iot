package com.example.es2_aplicaciones_moviles_iot

// Clase que representa un usuario con sus datos básicos
data class Usuario(
    val usuario: String,    // Nombre de usuario
    val clave: String,      // Contraseña
    val correo: String      // Correo electrónico
) {
    // Método para mostrar información del usuario en logs
    override fun toString(): String {
        return "Usuario: $usuario - Clave: $clave - Correo: $correo"
    }
}