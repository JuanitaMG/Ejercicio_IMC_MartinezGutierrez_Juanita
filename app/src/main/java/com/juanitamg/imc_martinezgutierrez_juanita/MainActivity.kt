package com.juanitamg.imc_martinezgutierrez_juanita

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.juanitamg.imc_martinezgutierrez_juanita.ui.ImcScreen
import com.juanitamg.imc_martinezgutierrez_juanita.viewmodel.ImcViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: ImcViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ImcScreen(viewModel = viewModel)
        }
    }
}
