package com.juan.starwarsuniverseexplorer.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.juan.starwarsuniverseexplorer.ui.viewmodel.StarshipDetailUiState
import com.juan.starwarsuniverseexplorer.ui.viewmodel.StarshipsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StarshipDetailScreen(id: String, navController: NavController, viewModel: StarshipsViewModel) {
    LaunchedEffect(id) { viewModel.fetchStarshipDetail(id) }
    val state by viewModel.detailUiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle de Nave") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { p ->
        Column(modifier = Modifier.padding(p).padding(16.dp)) {
            when (val s = state) {
                is StarshipDetailUiState.Success -> {
                    Text(s.starship.name, style = MaterialTheme.typography.headlineMedium)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Fabricante: ${s.starship.manufacturer}")
                    Text("Pasajeros: ${s.starship.passengers}")
                    Text("Modelo: ${s.starship.model}")
                }
                is StarshipDetailUiState.Loading -> CircularProgressIndicator()
                is StarshipDetailUiState.Error -> Text("Error al cargar")
            }
        }
    }
}