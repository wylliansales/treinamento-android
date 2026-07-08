package com.example.modulonavegacao.projeto3

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.modulonavegacao.projeto3.rotas.NavGraph

@Composable
fun Projeto3() {
    val navController = rememberNavController()

    Column(
        modifier = Modifier.fillMaxSize().safeDrawingPadding()
    ) {
        NavGraph(navController)
    }
}