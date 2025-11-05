package com.duarte.calculadoraimc.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.duarte.calculadoraimc.viewmodel.ImcViewModel

@Composable
fun ImcScreen(vm: ImcViewModel = viewModel()) {
    val focus = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        Text("CALCULADORA DE IMC", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = vm.peso,
            onValueChange = vm::onPesoChange,
            label = { Text("Peso (kg)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = vm.altura,
            onValueChange = vm::onAlturaChange,
            label = { Text("Altura (cm)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = {
                    focus.clearFocus()
                    vm.calcularImc()
                },
                modifier = Modifier.weight(1f)
            ) { Text("CALCULAR") }

            OutlinedButton(
                onClick = {
                    focus.clearFocus()
                    vm.limpiarCampos()
                },
                modifier = Modifier.weight(1f)
            ) { Text("LIMPIAR") }
        }

        vm.mensajeError?.let { msg ->
            Spacer(Modifier.height(12.dp))
            Text(msg, color = MaterialTheme.colorScheme.error)
        }

        if (vm.resultado.imc > 0.0) {
            Spacer(Modifier.height(16.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(vm.resultado.color))
                    .padding(16.dp)
            ) {
                Text("Tu IMC es: ${"%.2f".format(vm.resultado.imc)}")
                Text("Clasificación: ${vm.resultado.clasificacion}")
            }
        }
    }
}
