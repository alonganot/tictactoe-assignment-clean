package com.alonganot.tictactoe

import com.alonganot.tictactoe.game.GameResult
import com.alonganot.tictactoe.game.GameState
import com.alonganot.tictactoe.game.Player
import org.junit.Assert.assertEquals
import org.junit.Test

class GameViewModelTest {
    private val viewModel = GameViewModel()

    @Test
    fun startsWithNewGame() {
        assertEquals(GameState(), viewModel.uiState.value)
    }

    @Test
    fun cellClick_placesMarkAndPassesTurn() {
        viewModel.onCellClick(4)

        assertEquals(Player.X, viewModel.uiState.value.board[4])
        assertEquals(Player.O, viewModel.uiState.value.currentPlayer)
    }

    @Test
    fun clickOnFilledCell_changesNothing() {
        viewModel.onCellClick(4)
        val before = viewModel.uiState.value

        viewModel.onCellClick(4)

        assertEquals(before, viewModel.uiState.value)
    }

    @Test
    fun playAgain_afterWin_startsNewGame() {
        // X takes the top row: 0, 1, 2.
        listOf(0, 3, 1, 4, 2).forEach { viewModel.onCellClick(it) }
        assertEquals(GameResult.Win(Player.X), viewModel.uiState.value.result)

        viewModel.onPlayAgain()

        assertEquals(GameState(), viewModel.uiState.value)
    }
}
