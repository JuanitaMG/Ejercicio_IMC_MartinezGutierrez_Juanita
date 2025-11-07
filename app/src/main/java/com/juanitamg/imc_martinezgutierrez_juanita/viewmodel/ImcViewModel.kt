package com.juanitamg.imc_martinezgutierrez_juanita.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.juanitamg.imc_martinezgutierrez_juanita.model.ImcResult
import kotlin.math.pow

class ImcViewModel : ViewModel() {

    var peso by mutableStateOf("")
    var altura by mutableStateOf("")
    var resultado by mutableStateOf(ImcResult())
    var mostrarError by mutableStateOf(false)
    var mensajeError by mutableStateOf("")

    fun calcularImc() {

        mostrarError = false
        mensajeError = ""

        if (peso.isBlank() || altura.isBlank()) {
            mostrarError = true
            mensajeError = "Por favor ingresa peso y altura."
            return
        }

        val pesoVal = peso.replace(",", ".").toDoubleOrNull()
        val alturaVal = altura.replace(",", ".").toDoubleOrNull()

        if (pesoVal == null || alturaVal == null || pesoVal <= 0 || alturaVal <= 0) {
            mostrarError = true
            mensajeError = "Valores inválidos."
            return
        }

        val alturaM = if (alturaVal < 3) alturaVal else alturaVal / 100

        val imc = pesoVal / alturaM.pow(2)

        val (clasificacion, color) = when {
            imc < 18.5 -> "Bajo peso" to 0xFFBBDEFB
            imc < 25 -> "Peso normal" to 0xFFC8E6C9
            imc < 30 -> "Sobrepeso" to 0xFFFFF9C4
            else -> "Obesidad" to 0xFFFFCDD2
        }

        resultado = ImcResult(
            imc = String.format("%.2f", imc).toDouble(),
            clasificacion = clasificacion,
            color = color
        )
    }

    fun limpiar() {
        peso = ""
        altura = ""
        resultado = ImcResult()
        mostrarError = false
        mensajeError = ""
    }
}
