package com.example.modulonavegacao.projeto6

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.modulonavegacao.projeto6.rotas.NavGraph
import com.example.modulonavegacao.projeto6.rotas.Rotas
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Projeto6() {

    val navController = rememberNavController()
    val rotaAtual = navController.currentBackStackEntryAsState().value?.destination?.route

    val estadoDrawer = rememberDrawerState(initialValue = DrawerValue.Closed)

    val escopo = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = estadoDrawer,
        drawerContent = {
            ModalDrawerSheet() {
                Column(
                    modifier = Modifier.fillMaxHeight()
                ) {
                    Text("Meu App")
                    Spacer(modifier = Modifier.height(15.dp))
                    NavigationDrawerItem(
                        label = { Text("Inicio")},
                        selected = false,
                        onClick = {
                            navController.navigate(Rotas.INICIO)
                            escopo.launch { estadoDrawer.close() }
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Home,
                                contentDescription = null
                            )
                        }
                    )

                    NavigationDrawerItem(
                        label = { Text("Favoritos")},
                        selected = false,
                        onClick = {
                            navController.navigate(Rotas.FAVORITOS)
                            escopo.launch { estadoDrawer.close() }
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Favorite,
                                contentDescription = null
                            )
                        }
                    )

                    NavigationDrawerItem(
                        label = { Text("Perfil")},
                        selected = false,
                        onClick = {
                            navController.navigate(Rotas.PERFIL)
                            escopo.launch { estadoDrawer.close() }
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = null
                            )
                        }
                    )
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Meu APP") },
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                escopo.launch { estadoDrawer.open() }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = null
                            )
                        }
                    }
                )
            },
            bottomBar = {
                BottomAppBar {
                    NavigationBar() {
                        NavigationBarItem(
                            selected = rotaAtual == Rotas.INICIO,
                            onClick = { navController.navigate(Rotas.INICIO)},
                            icon = {
                                Icon(
                                    imageVector = Icons.Default.Home,
                                    contentDescription = null
                                )
                            },
                            label = { Text("Inicio")}
                        )

                        NavigationBarItem(
                            selected = rotaAtual == Rotas.FAVORITOS,
                            onClick = { navController.navigate(Rotas.FAVORITOS)},
                            icon = {
                                Icon(
                                    imageVector = Icons.Default.Favorite,
                                    contentDescription = null
                                )
                            },
                            label = { Text("Favoritos")}
                        )

                        NavigationBarItem(
                            selected = rotaAtual == Rotas.PERFIL,
                            onClick = { navController.navigate(Rotas.PERFIL)},
                            icon = {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = null
                                )
                            },
                            label = { Text("Perfil")}
                        )
                    }
                }
            }
        ) {
                espacamento ->
            NavGraph(
                navController = navController,
                modifier = Modifier.padding(espacamento)
            )
        }
    }
}