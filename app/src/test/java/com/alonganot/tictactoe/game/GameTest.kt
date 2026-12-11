package com.alonganot.tictactoe.game

import org.junit.Assert.assertEquals
import org.junit.Test

class GameTest {
    // Plays the moves in order, starting from a new game.
    private fun play(vararg moves: Int): GameState =
        moves.fold(GameState()) { state, index -> makeMove(state, index) }

    @Test
    fun newGame_isEmptyAndXStarts() {
        val state = GameState()

        assertEquals(List<Player?>(9) { null }, state.board)
        assertEquals(Player.X, state.currentPlayer)
        assertEquals(GameResult.InProgress, state.result)
    }

    @Test
    fun move_placesMarkAndPassesTurn() {
        val afterX = play(4)
        assertEquals(Player.X, afterX.board[4])
        assertEquals(Player.O, afterX.currentPlayer)

        val afterO = makeMove(afterX, 0)
        assertEquals(Player.O, afterO.board[0])
        assertEquals(Player.X, afterO.currentPlayer)
    }

    @Test
    fun filledCell_isIgnored() {
        val state = play(4)

        assertEquals(state, makeMove(state, 4))
    }

    @Test
    fun everyLine_winsForX() {
        val lines = listOf(
            listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8),
            listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8),
            listOf(0, 4, 8), listOf(2, 4, 6),
        )
        for (line in lines) {
            // O plays two cells outside the line, so O cannot win first.
            val (o1, o2) = (0..8).filter { it !in line }
            val state = play(line[0], o1, line[1], o2, line[2])

            assertEquals("line $line", GameResult.Win(Player.X), state.result)
        }
    }

    @Test
    fun o_canWin() {
        // O takes the middle row: 3, 4, 5.
        val state = play(0, 3, 1, 4, 8, 5)

        assertEquals(GameResult.Win(Player.O), state.result)
        // The turn does not pass after the winning move.
        assertEquals(Player.O, state.currentPlayer)
    }

    @Test
    fun fullBoardWithoutLine_isDraw() {
        // X O X / X O O / O X X
        val state = play(0, 1, 2, 4, 3, 5, 7, 6, 8)

        assertEquals(GameResult.Draw, state.result)
        // X made the last move, and the turn does not pass after it.
        assertEquals(Player.X, state.currentPlayer)
    }

    @Test
    fun winOnLastMove_isNotDraw() {
        // The 9th move (cell 2) completes the top row for X.
        val state = play(0, 3, 1, 4, 5, 6, 7, 8, 2)

        assertEquals(GameResult.Win(Player.X), state.result)
    }

    @Test
    fun moveAfterWin_isIgnored() {
        val won = play(0, 3, 1, 4, 2)

        assertEquals(won, makeMove(won, 8))
    }

    @Test
    fun moveAfterDraw_isIgnored() {
        val draw = play(0, 1, 2, 4, 3, 5, 7, 6, 8)

        assertEquals(draw, makeMove(draw, 0))
    }
}
