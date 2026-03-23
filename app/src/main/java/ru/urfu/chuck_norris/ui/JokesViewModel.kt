package ru.urfu.chuck_norris.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import ru.urfu.chuck_norris.data.local.JokeEntity
import ru.urfu.chuck_norris.data.repository.JokesRepository
import javax.inject.Inject

@HiltViewModel
class JokesViewModel @Inject constructor(
    private val repository: JokesRepository
) : ViewModel() {

    private val API_KEY = "YOUR_API_KEY_HERE"

    val jokes: StateFlow<List<JokeEntity>> = repository.allJokes
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    fun fetchJoke() {
        if (API_KEY == "YOUR_API_KEY_HERE") {
            _error.value = "Please set your API Key in JokesViewModel.kt"
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                repository.fetchAndSaveJoke(API_KEY)
            } catch (e: Exception) {
                _error.value = "Error: ${e.localizedMessage}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun deleteJoke(joke: JokeEntity) {
        viewModelScope.launch {
            repository.deleteJoke(joke)
        }
    }

    fun clearError() {
        _error.value = null
    }
}



