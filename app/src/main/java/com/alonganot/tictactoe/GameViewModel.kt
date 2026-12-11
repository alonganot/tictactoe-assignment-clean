package com.alonganot.tictactoe

import androidx.lifecycle.ViewModel
import com.alonganot.tictactoe.game.GameState
import com.alonganot.tictactoe.game.makeMove
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GameViewModel : ViewModel() {
    // Only the ViewModel can change the state. The UI gets a read-only view of it.
    private val _uiState = MutableStateFlow(GameState())
    val uiState: StateFlow<GameState> = _uiState.asStateFlow()

    fun onCellClick(index: Int) {
        _uiState.update { makeMove(it, index) }
    }

    fun onPlayAgain() {
        _uiState.value = GameState()
    }
}
