package com.juanitamg.imc_martinezgutierrez_juanita.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.juanitamg.imc_martinezgutierrez_juanita.viewmodel.ImcViewModel

@Composable
fun ImcScreen(viewModel: ImcViewModel) {

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {

        Text(text = "Calculadora de IMC", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = viewModel.peso,
            onValueChange = { viewModel.peso = it },
            label = { Text("Peso (kg)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = viewModel.altura,
            onValueChange = { viewModel.altura = it },
            label = { Text("Altura (cm)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(onClick = { viewModel.calcularImc() }) {
                Text("Calcular")
            }
            OutlinedButton(onClick = { viewModel.limpiar() }) {
                Text("Limpiar")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (viewModel.mostrarError) {
            Text(text = viewModel.mensajeError, color = Color.Red)
        }

        if (viewModel.resultado.imc > 0) {
            Spacer(modifier = Modifier.height(20.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(viewModel.resultado.color))
                    .padding(16.dp)
            ) {
                Text(
                    text = "IMC: ${viewModel.resultado.imc}\n${viewModel.resultado.clasificacion}",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}
