package com.juan.starwarsuniverseexplorer.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juan.starwarsuniverseexplorer.data.model.Film
import com.juan.starwarsuniverseexplorer.data.repository.StarWarsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class FilmsUiState {
    object Loading : FilmsUiState()
    data class Success(val films: List<Film>) : FilmsUiState()
    data class Error(val message: String) : FilmsUiState()
}

sealed class FilmDetailUiState {
    object Loading : FilmDetailUiState()
    data class Success(val film: Film) : FilmDetailUiState()
    data class Error(val message: String) : FilmDetailUiState()
}

class FilmsViewModel : ViewModel() {
    private val repository = StarWarsRepository()

    private val _uiState = MutableStateFlow<FilmsUiState>(FilmsUiState.Loading)
    val uiState: StateFlow<FilmsUiState> = _uiState

    private val _detailUiState = MutableStateFlow<FilmDetailUiState>(FilmDetailUiState.Loading)
    val detailUiState: StateFlow<FilmDetailUiState> = _detailUiState

    init {
        fetchFilms()
    }

    fun fetchFilms(query: String? = null) {
        viewModelScope.launch {
            _uiState.value = FilmsUiState.Loading
            try {
                val result = repository.getFilms(query)
                _uiState.value = FilmsUiState.Success(result)
            } catch (e: Exception) {
                _uiState.value = FilmsUiState.Error("Error al cargar películas")
            }
        }
    }

    fun fetchFilmDetail(id: String) {
        viewModelScope.launch {
            _detailUiState.value = FilmDetailUiState.Loading
            try {
                val film = repository.getFilmDetail(id)
                _detailUiState.value = FilmDetailUiState.Success(film)
            } catch (e: Exception) {
                _detailUiState.value = FilmDetailUiState.Error("Error al cargar detalle")
            }
        }
    }
}