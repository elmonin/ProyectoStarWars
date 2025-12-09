package com.juan.starwarsuniverseexplorer.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.juan.starwarsuniverseexplorer.ui.viewmodel.PlanetDetailUiState
import com.juan.starwarsuniverseexplorer.ui.viewmodel.PlanetsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlanetDetailScreen(
    planetId: String,
    navController: NavController,
    viewModel: PlanetsViewModel
) {
    LaunchedEffect(planetId) { viewModel.fetchPlanetDetail(planetId) }
    val state by viewModel.detailUiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle de Planeta") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize()) {
            when (val currentState = state) {
                is PlanetDetailUiState.Loading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                is PlanetDetailUiState.Error -> Text(currentState.message, color = MaterialTheme.colorScheme.error)
                is PlanetDetailUiState.Success -> {
                    val planet = currentState.planet
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(planet.name, style = MaterialTheme.typography.headlineMedium)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Clima: ${planet.climate}")
                        Text("Terreno: ${planet.terrain}")
                        Text("Población: ${planet.population}")
                        Text("Diámetro: ${planet.diameter}")
                    }
                }
            }
        }
    }
}