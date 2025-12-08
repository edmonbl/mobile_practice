package com.edmonbl.starawars.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.edmonbl.starawars.data.PokemonDatabase
import com.edmonbl.starawars.model.FavoritePokemon
import com.edmonbl.starawars.model.PokemonDetails
import com.edmonbl.starawars.network.RetrofitInstance
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonDetailsScreen(
    personId: Int,
    onBackClick: () -> Unit
) {
    val context = LocalContext.current
    val dao = remember { PokemonDatabase.getDatabase(context).favoritePokemonDao() }
    val scope = rememberCoroutineScope()

    var personDetails by remember { mutableStateOf<PokemonDetails?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }
    var isFavorite by remember { mutableStateOf(false) }

    LaunchedEffect(personId) {
        isLoading = true
        error = null
        try {
            personDetails = RetrofitInstance.api.getPersonDetails(personId)
            isFavorite = dao.getFavoriteById(personId) != null
        } catch (e: Exception) {
            error = "Error al cargar detalles: ${e.message}"
        } finally {
            isLoading = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalles del Personaje") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                actions = {
                    if (personDetails != null) {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    val details = personDetails!!
                                    if (isFavorite) {
                                        dao.deleteFavoriteById(personId)
                                        isFavorite = false
                                    } else {
                                        val favorite = FavoritePokemon(
                                            id = personId,
                                            name = details.name,
                                            height = details.height,
                                            mass = details.mass,
                                            hairColor = details.hair_color,
                                            skinColor = details.skin_color,
                                            eyeColor = details.eye_color,
                                            birthYear = details.birth_year,
                                            gender = details.gender
                                        )
                                        dao.insertFavorite(favorite)
                                        isFavorite = true
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = if (isFavorite) "Quitar de favoritos" else "Agregar a favoritos",
                                tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when {
                isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                error != null -> {
                    Text(
                        text = error ?: "Error desconocido",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp)
                    )
                }
                personDetails != null -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = personDetails!!.name,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold
                        )

                        HorizontalDivider()

                        DetailItem("Altura", personDetails!!.height + " cm")
                        DetailItem("Peso", personDetails!!.mass + " kg")
                        DetailItem("Color de cabello", personDetails!!.hair_color)
                        DetailItem("Color de piel", personDetails!!.skin_color)
                        DetailItem("Color de ojos", personDetails!!.eye_color)
                        DetailItem("Año de nacimiento", personDetails!!.birth_year)
                        DetailItem("Género", personDetails!!.gender)

                        HorizontalDivider()

                        Text(
                            text = "Apariciones en películas: ${personDetails!!.films.size}",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )

                        Text(
                            text = "Vehículos: ${personDetails!!.vehicles.size}",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )

                        Text(
                            text = "Naves estelares: ${personDetails!!.starships.size}",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DetailItem(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "$label:",
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp
        )
        Text(
            text = value,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

