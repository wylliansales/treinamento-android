package com.example.modulonavegacao.projeto3.rotas

import kotlinx.serialization.Serializable


@Serializable
object FormularioUsuario

@Serializable
data class DadosUsuario(
    val nome: String,
    val idade: Int,
    val cidade: String
)