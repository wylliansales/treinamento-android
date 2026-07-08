package com.example.modulonavegacao.projeto2.telas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun RetornoSoma(navController: NavController) {

    var argumentos = navController.currentBackStackEntry?.arguments
    val numero1 = argumentos?.getString("n1")?.toIntOrNull() ?: 0
    val numero2 = argumentos?.getString("n2")?.toIntOrNull() ?: 0

    val soma = numero1 + numero2

    Column(
        modifier = Modifier.fillMaxSize()
            .padding(15.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text("A soma de $numero1 + $numero2 é $soma")

        Button (
            onClick = { navController.popBackStack() }
        ){ Text("Voltar") }
    }
}