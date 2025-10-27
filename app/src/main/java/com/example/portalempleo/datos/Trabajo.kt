package com.example.portalempleo.datos

data class Trabajo (
    var candidatoId: String? = null,
    var ofertaId: String? = null,
    var resultado: String? = null,
    var fechaAplicacion: String? = null,
    var observaciones: String? = null,
    var key: String? = null,
    var per: MutableMap<String, Boolean> = mutableMapOf()
) {
    fun toMap(): Map<String, Any?> {
        return mapOf(
            "cadidatoId" to candidatoId,
            "ofertaId" to ofertaId,
            "resultado" to resultado,
            "fechaAplicacion" to fechaAplicacion,
            "observaciones" to observaciones,
            "per" to per
        )
    }
}