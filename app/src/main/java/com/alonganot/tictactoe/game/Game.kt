package com.alonganot.tictactoe.game

enum class Player { X, O }

sealed interface GameResult {
    data object InProgress : GameResult
    data class Win(val winner: Player) : GameResult
    data object Draw : GameResult
}

data class GameState(
    // 9 cells, row by row (indexes 0..8). null means the cell is empty.
    val board: List<Player?> = List(9) { null },
    val currentPlayer: Player = Player.X,
    val result: GameResult = GameResult.InProgress,
)

private val winningLines = listOf(
    // rows
    listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8),
    // columns
    listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8),
    // diagonals
    listOf(0, 4, 8), listOf(2, 4, 6),
)

// Returns the state after the current player taps the cell at index.
// An illegal move returns the same state.
fun makeMove(state: GameState, index: Int): GameState {
    if (state.result != GameResult.InProgress || state.board[index] != null) return state

    val player = state.currentPlayer
    val board = state.board.toMutableList()
    board[index] = player

    val result = when {
        winningLines.any { line -> line.all { board[it] == player } } -> GameResult.Win(player)
        board.none { it == null } -> GameResult.Draw
        else -> GameResult.InProgress
    }

    val nextPlayer = when {
        result != GameResult.InProgress -> player
        player == Player.X -> Player.O
        else -> Player.X
    }

    return GameState(board, nextPlayer, result)
}
