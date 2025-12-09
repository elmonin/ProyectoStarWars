package com.juan.starwarsuniverseexplorer.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juan.starwarsuniverseexplorer.data.model.Person
import com.juan.starwarsuniverseexplorer.data.repository.StarWarsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class PeopleUiState {
    object Loading : PeopleUiState()
    data class Success(val people: List<Person>) : PeopleUiState()
    data class Error(val message: String) : PeopleUiState()
}

sealed class PersonDetailUiState {
    object Loading : PersonDetailUiState()
    data class Success(val person: Person) : PersonDetailUiState()
    data class Error(val message: String) : PersonDetailUiState()
}

class PeopleViewModel : ViewModel() {
    private val repository = StarWarsRepository()

    private val _uiState = MutableStateFlow<PeopleUiState>(PeopleUiState.Loading)
    val uiState: StateFlow<PeopleUiState> = _uiState

    private val _detailUiState = MutableStateFlow<PersonDetailUiState>(PersonDetailUiState.Loading)
    val detailUiState: StateFlow<PersonDetailUiState> = _detailUiState

    init {
        fetchPeople()
    }

    fun fetchPeople(query: String? = null) {
        viewModelScope.launch {
            _uiState.value = PeopleUiState.Loading
            try {
                val result = repository.getPeople(query)
                _uiState.value = PeopleUiState.Success(result)
            } catch (e: Exception) {
                _uiState.value = PeopleUiState.Error("Error: ${e.message}")
            }
        }
    }

    fun fetchPersonDetail(id: String) {
        viewModelScope.launch {
            _detailUiState.value = PersonDetailUiState.Loading
            try {
                val person = repository.getPersonDetail(id)
                _detailUiState.value = PersonDetailUiState.Success(person)
            } catch (e: Exception) {
                _detailUiState.value = PersonDetailUiState.Error("Error detalle")
            }
        }
    }
}