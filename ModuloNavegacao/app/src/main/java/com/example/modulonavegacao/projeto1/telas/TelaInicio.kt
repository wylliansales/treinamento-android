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
import com.example.modulonavegacao.projeto1.navegacao.Rotas

@Composable
fun TelaInicio(navController: androidx.navigation.NavController) {

    // Verificar se há histórico de telas
    val existeHistorico = navController.previousBackStackEntry != null

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Tela inicial",
            fontSize = 26.sp
        )

        Button(
            onClick = { navController.navigate("tela_perfil")}
        ) {
            Text("Perfil")
        }

        Button(
            onClick = { navController.navigate("tela_configuracao")}
        ) {
            Text("Configuração")
        }

        Button(
            onClick = { navController.popBackStack() },
            enabled = existeHistorico
        ) {
            Text("Voltar")
        }

//        if (existeHistorico) {
//            Button(
//                onClick = { navController.popBackStack() }
//            ) {
//                Text("Voltar")
//            }
//        }
    }
}