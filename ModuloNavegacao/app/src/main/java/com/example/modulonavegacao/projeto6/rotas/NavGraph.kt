package com.example.modulonavegacao.projeto6.rotas

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.modulonavegacao.projeto6.telas.TelaPerfil
import com.example.modulonavegacao.projeto6.telas.TelaFavoritos
import com.example.modulonavegacao.projeto6.telas.TelaInicio

@Composable
fun NavGraph(navController: NavHostController, modifier: Modifier) {

    NavHost(
        navController = navController,
        startDestination = Rotas.INICIO,
        modifier = modifier
    ) {
        composable(Rotas.INICIO) {
            TelaInicio()
        }
        composable(Rotas.FAVORITOS) {
            TelaFavoritos()
        }
        composable(Rotas.PERFIL) {
            TelaPerfil()
        }
    }

}