package com.juanitamg.imc_martinezgutierrez_juanita.model

data class ImcResult(
    val imc: Double = 0.0,
    val clasificacion: String = "",
    val color: Long = 0xFFFFFFFF
)
