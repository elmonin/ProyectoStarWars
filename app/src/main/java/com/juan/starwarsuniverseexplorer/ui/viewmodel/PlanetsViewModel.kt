package com.juan.starwarsuniverseexplorer.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juan.starwarsuniverseexplorer.data.model.Planet
import com.juan.starwarsuniverseexplorer.data.repository.StarWarsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class PlanetsUiState {
    object Loading : PlanetsUiState()
    data class Success(val planets: List<Planet>) : PlanetsUiState()
    data class Error(val message: String) : PlanetsUiState()
}

sealed class PlanetDetailUiState {
    object Loading : PlanetDetailUiState()
    data class Success(val planet: Planet) : PlanetDetailUiState()
    data class Error(val message: String) : PlanetDetailUiState()
}

class PlanetsViewModel : ViewModel() {
    private val repository = StarWarsRepository()

    private val _uiState = MutableStateFlow<PlanetsUiState>(PlanetsUiState.Loading)
    val uiState: StateFlow<PlanetsUiState> = _uiState

    private val _detailUiState = MutableStateFlow<PlanetDetailUiState>(PlanetDetailUiState.Loading)
    val detailUiState: StateFlow<PlanetDetailUiState> = _detailUiState

    init {
        fetchPlanets()
    }

    fun fetchPlanets(query: String? = null) {
        viewModelScope.launch {
            _uiState.value = PlanetsUiState.Loading
            try {
                val result = repository.getPlanets(query)
                _uiState.value = PlanetsUiState.Success(result)
            } catch (e: Exception) {
                _uiState.value = PlanetsUiState.Error("Error cargando planetas")
            }
        }
    }

    fun fetchPlanetDetail(id: String) {
        viewModelScope.launch {
            _detailUiState.value = PlanetDetailUiState.Loading
            try {
                val planet = repository.getPlanetDetail(id)
                _detailUiState.value = PlanetDetailUiState.Success(planet)
            } catch (e: Exception) {
                _detailUiState.value = PlanetDetailUiState.Error("Error cargando detalle")
            }
        }
    }
}