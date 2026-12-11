package com.alonganot.tictactoe.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.alonganot.tictactoe.GameViewModel
import com.alonganot.tictactoe.R
import com.alonganot.tictactoe.game.GameResult
import com.alonganot.tictactoe.game.GameState
import com.alonganot.tictactoe.game.Player
import com.alonganot.tictactoe.ui.theme.TicTacToeTheme

// The only composable that knows about the ViewModel.
@Composable
fun GameScreen(
    modifier: Modifier = Modifier,
    viewModel: GameViewModel = viewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    GameContent(
        state = state,
        onCellClick = viewModel::onCellClick,
        onPlayAgain = viewModel::onPlayAgain,
        modifier = modifier,
    )
}

@Composable
private fun GameContent(
    state: GameState,
    onCellClick: (Int) -> Unit,
    onPlayAgain: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
    ) {
        StatusText(state.currentPlayer, state.result)

        Board(
            board = state.board,
            onCellClick = onCellClick,
            // weight leaves room for the text and button, aspectRatio keeps the board square.
            modifier = Modifier
                .weight(1f, fill = false)
                .widthIn(max = 400.dp)
                .aspectRatio(1f),
        )

        // The space is reserved even without a button, so the board does not move.
        Box(
            modifier = Modifier.heightIn(min = 48.dp),
            contentAlignment = Alignment.Center,
        ) {
            if (state.result != GameResult.InProgress) {
                Button(onClick = onPlayAgain) {
                    Text(stringResource(R.string.play_again))
                }
            }
        }
    }
}

@Composable
private fun StatusText(currentPlayer: Player, result: GameResult) {
    val text = when (result) {
        GameResult.InProgress -> stringResource(R.string.status_turn, playerName(currentPlayer))
        is GameResult.Win -> stringResource(R.string.status_win, playerName(result.winner))
        GameResult.Draw -> stringResource(R.string.status_draw)
    }
    Text(text = text, style = MaterialTheme.typography.headlineMedium)
}

@Composable
private fun Board(
    board: List<Player?>,
    onCellClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        repeat(3) { row ->
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                repeat(3) { column ->
                    val index = row * 3 + column
                    Cell(
                        mark = board[index],
                        onClick = { onCellClick(index) },
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                    )
                }
            }
        }
    }
}

// Cells are never disabled: makeMove already ignores illegal taps.
@Composable
private fun Cell(
    mark: Player?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        // The default button padding would clip the mark in a small cell.
        contentPadding = PaddingValues(0.dp),
    ) {
        if (mark != null) {
            Text(text = playerName(mark), style = MaterialTheme.typography.displayMedium)
        }
    }
}

@Composable
private fun playerName(player: Player): String = stringResource(
    when (player) {
        Player.X -> R.string.mark_x
        Player.O -> R.string.mark_o
    }
)

@Preview(showBackground = true)
@Composable
private fun GameContentPreview() {
    TicTacToeTheme {
        GameContent(
            state = GameState(
                board = listOf(Player.X, Player.O, null, null, Player.X, null, null, null, Player.O),
            ),
            onCellClick = {},
            onPlayAgain = {},
        )
    }
}
