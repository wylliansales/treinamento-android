package com.example.modulonavegacao.projeto2

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.modulonavegacao.projeto2.rotas.NavGraph

@Composable
fun Projeto2() {
    val navController = rememberNavController()

    Column(
        modifier = Modifier
            .safeDrawingPadding()
            .fillMaxSize()
    ) {
        NavGraph(navController)
    }
}