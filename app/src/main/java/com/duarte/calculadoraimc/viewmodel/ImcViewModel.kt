package com.duarte.calculadoraimc.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.duarte.calculadoraimc.model.ImcResult
import kotlin.math.pow

class ImcViewModel : ViewModel() {

    var peso by mutableStateOf("")
        private set
    var altura by mutableStateOf("")
        private set

    var resultado by mutableStateOf(ImcResult())
        private set
    var mensajeError by mutableStateOf<String?>(null)
        private set

    fun onPesoChange(nuevo: String) { peso = nuevo }
    fun onAlturaChange(nuevo: String) { altura = nuevo }

    fun calcularImc() {
        mensajeError = null
        if (peso.isBlank() || altura.isBlank()) {
            mensajeError = "Por favor, complete peso y altura."
            return
        }
        val pesoKg = peso.toDoubleOrNull()
        val alturaCm = altura.toDoubleOrNull()
        if (pesoKg == null || alturaCm == null || pesoKg <= 0 || alturaCm <= 0) {
            mensajeError = "Valores inválidos. Use números mayores a 0."
            return
        }
        val alturaM = alturaCm / 100.0
        val imc = pesoKg / alturaM.pow(2.0)
        val imc2dec = String.format("%.2f", imc).toDouble()

        val (clas, color) = when {
            imc < 18.5 -> "Bajo peso" to 0xFFBBDEFB
            imc < 25.0 -> "Peso normal" to 0xFFC8E6C9
            imc < 30.0 -> "Sobrepeso"   to 0xFFFFF9C4
            else       -> "Obesidad"    to 0xFFFFCDD2
        }

        resultado = ImcResult(imc = imc2dec, clasificacion = clas, color = color)
    }

    fun limpiarCampos() {
        peso = ""
        altura = ""
        resultado = ImcResult()
        mensajeError = null
    }
}
