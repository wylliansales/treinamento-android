package com.example.modulonavegacao.projeto1.telas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp

@Composable
fun TelaPerfil(navController: androidx.navigation.NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Tela perfil",
            fontSize = 26.sp
        )

        Button(
            onClick = { navController.navigate("tela_inicio")}
        ) {
            Text("Inicio")
        }

        Button(
            onClick = { navController.navigate("tela_configuracao")}
        ) {
            Text("Configuração")
        }

        Button(
            onClick = { navController.popBackStack() }
        ) {
            Text("Voltar")
        }
    }
}