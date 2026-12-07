package com.example.melbeauty.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.melbeauty.R
import com.example.melbeauty.data.repository.PeluqueriaRepositoryImpl
import com.example.melbeauty.domain.model.Peluqueria
import com.example.melbeauty.domain.model.Servicio

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    usuario: String,
    serviciosNuevos: List<Servicio>,
    onVolver: () -> Unit,
    onAnadirServicio: () -> Unit
) {

    val blanco = Color(0xFFFFFFFF)
    val rosaClaro = Color(0xFFF8EAF0)
    val rosaSuave = Color(0xFFD9AFC0)
    val textoOscuro = Color(0xFF382D35)
    val textoSecundario = Color(0xFF9A8991)

    var pantallaSeleccionada by remember {
        mutableStateOf("Inicio")
    }

    var busqueda by remember {
        mutableStateOf("")
    }

    var peluqueriaSeleccionada by remember {
        mutableStateOf<Peluqueria?>(null)
    }

    val peluquerias = remember {
        PeluqueriaRepositoryImpl().obtenerPeluquerias()
    }

    val peluqueriasFiltradas = peluquerias.filter {
        it.nombre.contains(busqueda, ignoreCase = true) ||
                it.direccion.contains(busqueda, ignoreCase = true)
    }

    // Relacionamos cada imagen con el ID de su peluquería.
    // Las demás mostrarán un icono hasta tener su fotografía.
    fun imagenPeluqueria(id: Int): Int? {
        return when (id) {
            1 -> R.drawable.salon_pascual
            2 -> R.drawable.tony_guy
            3 -> R.drawable.tool_valencia
            else -> null
        }
    }

    Scaffold(
        containerColor = blanco,

        topBar = {
            TopAppBar(
                title = {
                    Text("BeautyMap", color = textoOscuro)
                },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onAnadirServicio) {
                        Icon(
                            Icons.Default.Add,
                            contentDescription = "Añadir servicio"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = rosaClaro
                )
            )
        },

        bottomBar = {
            NavigationBar(containerColor = blanco) {
                val opciones = listOf(
                    Triple("Inicio", Icons.Default.Home, "Inicio"),
                    Triple("Mapa", Icons.Default.Place, "Mapa"),
                    Triple("Citas", Icons.Default.DateRange, "Citas"),
                    Triple("Favoritos", Icons.Default.FavoriteBorder, "Favoritos"),
                    Triple("Perfil", Icons.Default.Person, "Perfil")
                )

                opciones.forEach { (nombre, icono, descripcion) ->
                    NavigationBarItem(
                        selected = pantallaSeleccionada == nombre,
                        onClick = {
                            pantallaSeleccionada = nombre
                        },
                        icon = {
                            Icon(icono, contentDescription = descripcion)
                        },
                        label = {
                            Text(nombre)
                        },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = rosaClaro,
                            selectedIconColor = textoOscuro,
                            selectedTextColor = textoOscuro
                        )
                    )
                }
            }
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = onAnadirServicio,
                containerColor = rosaSuave
            ) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = "Añadir servicio"
                )
            }
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Encuentra tu peluquería",
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold,
                color = textoOscuro
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = busqueda,
                onValueChange = { busqueda = it },
                label = { Text("Buscar peluquerías") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null)
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {

                items(peluqueriasFiltradas) { peluqueria ->

                    Card(
                        onClick = {
                            peluqueriaSeleccionada = peluqueria
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = blanco
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 3.dp
                        )
                    ) {

                        Row(
                            modifier = Modifier.padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            // Fotografía pequeña
                            Box(
                                modifier = Modifier
                                    .size(100.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(rosaClaro),
                                contentAlignment = Alignment.Center
                            ) {

                                val imagen = imagenPeluqueria(peluqueria.id)

                                if (imagen != null) {
                                    Image(
                                        painter = painterResource(imagen),
                                        contentDescription = peluqueria.nombre,
                                        modifier = Modifier.fillMaxSize(),
                                        contentScale = ContentScale.Crop
                                    )
                                } else {
                                    Icon(
                                        Icons.Default.Place,
                                        contentDescription = null,
                                        tint = rosaSuave,
                                        modifier = Modifier.size(36.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {

                                Text(
                                    text = peluqueria.nombre,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = textoOscuro
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        Icons.Default.Place,
                                        contentDescription = null,
                                        tint = rosaSuave,
                                        modifier = Modifier.size(16.dp)
                                    )

                                    Spacer(modifier = Modifier.width(4.dp))

                                    Text(
                                        text = peluqueria.direccion,
                                        fontSize = 12.sp,
                                        maxLines = 2,
                                        color = textoSecundario
                                    )
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "Ver detalles",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = Color(0xFFB66A85)
                                )
                            }

                            Icon(
                                Icons.Default.ChevronRight,
                                contentDescription = null,
                                tint = rosaSuave
                            )
                        }
                    }
                }
            }
        }
    }

    // Modal con fotografía grande
    peluqueriaSeleccionada?.let { peluqueria ->

        ModalBottomSheet(
            onDismissRequest = {
                peluqueriaSeleccionada = null
            },
            containerColor = blanco,
            shape = RoundedCornerShape(
                topStart = 28.dp,
                topEnd = 28.dp
            )
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp)
            ) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(rosaClaro),
                    contentAlignment = Alignment.Center
                ) {

                    val imagen = imagenPeluqueria(peluqueria.id)

                    if (imagen != null) {
                        Image(
                            painter = painterResource(imagen),
                            contentDescription = peluqueria.nombre,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Icon(
                            Icons.Default.Place,
                            contentDescription = null,
                            tint = rosaSuave,
                            modifier = Modifier.size(48.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                Column(
                    modifier = Modifier.padding(horizontal = 24.dp)
                ) {

                    Text(
                        text = peluqueria.nombre,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = textoOscuro
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = peluqueria.descripcion,
                        fontSize = 15.sp,
                        color = textoSecundario
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Place,
                            contentDescription = null,
                            tint = rosaSuave
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            text = peluqueria.direccion,
                            color = textoOscuro,
                            fontSize = 14.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    if (peluqueria.telefono.isNotBlank()) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.Phone,
                                contentDescription = null,
                                tint = rosaSuave
                            )

                            Spacer(modifier = Modifier.width(10.dp))

                            Text(
                                text = peluqueria.telefono,
                                color = textoOscuro,
                                fontSize = 14.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = {
                            peluqueriaSeleccionada = null
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = rosaSuave,
                            contentColor = textoOscuro
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("Cerrar")
                    }
                }
            }
        }
    }
}
