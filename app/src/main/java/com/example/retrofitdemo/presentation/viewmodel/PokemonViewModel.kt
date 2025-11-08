package com.example.retrofitdemo.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.retrofitdemo.data.repository.PokemonRepository
import com.example.retrofitdemo.domain.model.PokemonItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed interface PokemonUiState {
    data object Loading : PokemonUiState
    data class Success(val items: List<PokemonItem>) : PokemonUiState
    data class Error(val message: String) : PokemonUiState
}

class PokemonViewModel(
    private val repository: PokemonRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<PokemonUiState>(PokemonUiState.Loading)
    val uiState: StateFlow<PokemonUiState> = _uiState

    init {
        refresh()
    }

    fun refresh(limit: Int = DEFAULT_LIMIT) {
        _uiState.value = PokemonUiState.Loading
        viewModelScope.launch {
            val result = repository.fetchPokemon(limit)
            _uiState.value = result.fold(
                onSuccess = { items ->
                    if (items.isEmpty()) {
                        PokemonUiState.Error(EMPTY_STATE_MESSAGE)
                    } else {
                        PokemonUiState.Success(items)
                    }
                },
                onFailure = { throwable ->
                    PokemonUiState.Error(throwable.message ?: DEFAULT_ERROR_MESSAGE)
                }
            )
        }
    }

    private companion object {
        const val DEFAULT_LIMIT = 20
        const val EMPTY_STATE_MESSAGE = "No hay Pokémon disponibles."
        const val DEFAULT_ERROR_MESSAGE = "No se pudo cargar la lista de Pokémon."
    }
}

class PokemonViewModelFactory(
    private val repository: PokemonRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PokemonViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PokemonViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
