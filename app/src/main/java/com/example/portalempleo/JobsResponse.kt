package com.example.portalempleo

import com.example.portalempleo.datos.OfertaLaboral
import com.google.gson.annotations.SerializedName

class JobsResponse {
    @SerializedName("status")
    val status: String? = null

    @SerializedName("message")
    val jobs: List<OfertaLaboral>? = null
}