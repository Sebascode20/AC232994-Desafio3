package com.example.portalempleo.datos

data class Usuario (
    var nombre: String? = null,
    var apellido: String? = null,
    var correo: String? = null,
    var rol: String? = null,
    var anios_experiencia: Int? = null,
    var titulo_academico: String? = null,
    var key: String? = null,
    var per: MutableMap<String, Boolean> = mutableMapOf()
) {
    fun toMap(): Map<String, Any?> {
        return mapOf(
            "nombre" to nombre,
            "apellido" to apellido,
            "correo" to correo,
            "rol" to rol,
            "anios_experiencia" to anios_experiencia,
            "titulo_academico" to titulo_academico,
            "per" to per
        )
    }
}