package com.example.practica3_equipos

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ScoreViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ScoreUiState())
    val uiState: StateFlow<ScoreUiState> = _uiState.asStateFlow()

    fun addPointRed() {
        _uiState.update { state ->
            state.copy(scoreRed = state.scoreRed + 1)
        }
    }

    fun subtractPointRed() {
        _uiState.update { state ->
            state.copy(scoreRed = state.scoreRed - 1)
        }
    }

    fun addPointBlue() {
        _uiState.update { state ->
            state.copy(scoreBlue = state.scoreBlue + 1)
        }
    }

    fun subtractPointBlue() {
        _uiState.update { state ->
            state.copy(scoreBlue = state.scoreBlue - 1)
        }
    }
}