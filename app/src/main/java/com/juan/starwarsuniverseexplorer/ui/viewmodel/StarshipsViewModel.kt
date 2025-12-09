package com.juan.starwarsuniverseexplorer.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juan.starwarsuniverseexplorer.data.model.Starship
import com.juan.starwarsuniverseexplorer.data.repository.StarWarsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class StarshipsUiState {
    object Loading : StarshipsUiState()
    data class Success(val starships: List<Starship>) : StarshipsUiState()
    data class Error(val message: String) : StarshipsUiState()
}

sealed class StarshipDetailUiState {
    object Loading : StarshipDetailUiState()
    data class Success(val starship: Starship) : StarshipDetailUiState()
    data class Error(val message: String) : StarshipDetailUiState()
}

class StarshipsViewModel : ViewModel() {
    private val repository = StarWarsRepository()

    private val _uiState = MutableStateFlow<StarshipsUiState>(StarshipsUiState.Loading)
    val uiState: StateFlow<StarshipsUiState> = _uiState

    private val _detailUiState = MutableStateFlow<StarshipDetailUiState>(StarshipDetailUiState.Loading)
    val detailUiState: StateFlow<StarshipDetailUiState> = _detailUiState

    init {
        fetchStarships()
    }

    fun fetchStarships(query: String? = null) {
        viewModelScope.launch {
            _uiState.value = StarshipsUiState.Loading
            try {
                val result = repository.getStarships(query)
                _uiState.value = StarshipsUiState.Success(result)
            } catch (e: Exception) {
                _uiState.value = StarshipsUiState.Error("Error cargando naves")
            }
        }
    }

    fun fetchStarshipDetail(id: String) {
        viewModelScope.launch {
            _detailUiState.value = StarshipDetailUiState.Loading
            try {
                val starship = repository.getStarshipDetail(id)
                _detailUiState.value = StarshipDetailUiState.Success(starship)
            } catch (e: Exception) {
                _detailUiState.value = StarshipDetailUiState.Error("Error detalle nave")
            }
        }
    }
}