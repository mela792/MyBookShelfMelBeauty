package com.example.melbeauty.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.melbeauty.domain.model.Servicio

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    usuario: String,
    serviciosNuevos: List<Servicio>,
    onVolver: () -> Unit,
    onAnadirServicio: () -> Unit
) {

    // Nueva paleta BeautyMap
    val blanco = Color(0xFFFFFFFF)
    val rosaClaro = Color(0xFFF8EAF0)
    val rosaSuave = Color(0xFFD9AFC0)
    val textoOscuro = Color(0xFF382D35)
    val textoSecundario = Color(0xFF9A8991)

    // Opción seleccionada del menú
    var pantallaSeleccionada by remember {
        mutableStateOf("Inicio")
    }

    Scaffold(
        containerColor = blanco,

        // Encabezado
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "BeautyMap",
                        color = textoOscuro
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver",
                            tint = textoOscuro
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onAnadirServicio) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Añadir servicio",
                            tint = textoOscuro
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = rosaClaro
                )
            )
        },

        // Menú inferior
        bottomBar = {
            NavigationBar(
                containerColor = blanco
            ) {

                NavigationBarItem(
                    selected = pantallaSeleccionada == "Inicio",
                    onClick = {
                        pantallaSeleccionada = "Inicio"
                    },
                    icon = {
                        Icon(
                            Icons.Default.Home,
                            contentDescription = "Inicio"
                        )
                    },
                    label = { Text("Inicio") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = textoOscuro,
                        selectedTextColor = textoOscuro,
                        indicatorColor = rosaClaro,
                        unselectedIconColor = textoSecundario,
                        unselectedTextColor = textoSecundario
                    )
                )

                NavigationBarItem(
                    selected = pantallaSeleccionada == "Mapa",
                    onClick = {
                        pantallaSeleccionada = "Mapa"
                    },
                    icon = {
                        Icon(
                            Icons.Default.Place,
                            contentDescription = "Mapa"
                        )
                    },
                    label = { Text("Mapa") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = textoOscuro,
                        selectedTextColor = textoOscuro,
                        indicatorColor = rosaClaro,
                        unselectedIconColor = textoSecundario,
                        unselectedTextColor = textoSecundario
                    )
                )

                NavigationBarItem(
                    selected = pantallaSeleccionada == "Citas",
                    onClick = {
                        pantallaSeleccionada = "Citas"
                    },
                    icon = {
                        Icon(
                            Icons.Default.DateRange,
                            contentDescription = "Citas"
                        )
                    },
                    label = { Text("Citas") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = textoOscuro,
                        selectedTextColor = textoOscuro,
                        indicatorColor = rosaClaro,
                        unselectedIconColor = textoSecundario,
                        unselectedTextColor = textoSecundario
                    )
                )

                NavigationBarItem(
                    selected = pantallaSeleccionada == "Favoritos",
                    onClick = {
                        pantallaSeleccionada = "Favoritos"
                    },
                    icon = {
                        Icon(
                            Icons.Default.FavoriteBorder,
                            contentDescription = "Favoritos"
                        )
                    },
                    label = { Text("Favoritos") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = textoOscuro,
                        selectedTextColor = textoOscuro,
                        indicatorColor = rosaClaro,
                        unselectedIconColor = textoSecundario,
                        unselectedTextColor = textoSecundario
                    )
                )

                NavigationBarItem(
                    selected = pantallaSeleccionada == "Perfil",
                    onClick = {
                        pantallaSeleccionada = "Perfil"
                    },
                    icon = {
                        Icon(
                            Icons.Default.Person,
                            contentDescription = "Perfil"
                        )
                    },
                    label = { Text("Perfil") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = textoOscuro,
                        selectedTextColor = textoOscuro,
                        indicatorColor = rosaClaro,
                        unselectedIconColor = textoSecundario,
                        unselectedTextColor = textoSecundario
                    )
                )
            }
        },

        // Botón flotante
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAnadirServicio,
                containerColor = rosaSuave
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Añadir servicio",
                    tint = textoOscuro
                )
            }
        }

    ) { innerPadding ->

        // Contenido vacío por ahora
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        )
    }
}
