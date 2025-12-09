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
import com.juan.starwarsuniverseexplorer.ui.viewmodel.PeopleViewModel
import com.juan.starwarsuniverseexplorer.ui.viewmodel.PersonDetailUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PeopleDetailScreen(
    personId: String,
    navController: NavController,
    viewModel: PeopleViewModel
) {
    LaunchedEffect(personId) {
        viewModel.fetchPersonDetail(personId)
    }

    val state by viewModel.detailUiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle del Personaje") },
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
                is PersonDetailUiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                is PersonDetailUiState.Error -> {
                    Text(
                        text = currentState.message,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                is PersonDetailUiState.Success -> {
                    val person = currentState.person
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = person.name, style = MaterialTheme.typography.headlineMedium)
                        Spacer(modifier = Modifier.height(16.dp))

                        Text("Altura: ${person.height} cm", style = MaterialTheme.typography.bodyLarge)
                        Text("Peso: ${person.mass} kg", style = MaterialTheme.typography.bodyLarge)
                        Text("Género: ${person.gender}", style = MaterialTheme.typography.bodyLarge)

                        Text("Link original: ${person.url}", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}