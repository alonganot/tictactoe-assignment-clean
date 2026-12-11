package com.alonganot.tictactoe.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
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
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        if (maxWidth > maxHeight) {
            // Landscape: the board goes beside the title and card, so it stays big.
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(32.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Board(
                    board = state.board,
                    onCellClick = onCellClick,
                    // The equal weights mean the board can never squeeze out the column.
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .aspectRatio(1f),
                )
                Column(
                    // Scrolls, so Play again is reachable in a short window.
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .widthIn(max = 320.dp)
                        .verticalScroll(rememberScrollState())
                        // Scrolling clips its content, so leave room for the card shadow.
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(24.dp),
                ) {
                    Title()
                    StatusCard(state, onPlayAgain)
                }
            }
        } else {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterVertically),
            ) {
                Title()
                Board(
                    board = state.board,
                    onCellClick = onCellClick,
                    // weight leaves room for the title and card, aspectRatio keeps it square.
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .widthIn(max = 400.dp)
                        .aspectRatio(1f),
                )
                StatusCard(state, onPlayAgain, Modifier.widthIn(max = 400.dp))
            }
        }
    }
}

@Composable
private fun Title() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
            text = stringResource(R.string.subtitle),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun StatusCard(
    state: GameState,
    onPlayAgain: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            StatusText(state.currentPlayer, state.result)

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
}

@Composable
private fun StatusText(currentPlayer: Player, result: GameResult) {
    val text = when (result) {
        GameResult.InProgress -> stringResource(R.string.status_turn, playerName(currentPlayer))
        is GameResult.Win -> stringResource(R.string.status_win, playerName(result.winner))
        GameResult.Draw -> stringResource(R.string.status_draw)
    }
    Text(
        text = text,
        // Screen readers announce the new text when it changes.
        modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = FontWeight.Bold,
    )
}

@Composable
private fun Board(
    board: List<Player?>,
    onCellClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val gridColor = MaterialTheme.colorScheme.outlineVariant
    val blue = MaterialTheme.colorScheme.primary
    val red = MaterialTheme.colorScheme.tertiary

    Column(
        modifier = modifier
            .padding(2.dp)
            .drawBehind {
                val thin = 1.5.dp.toPx()
                val thick = 4.dp.toPx()
                // Two vertical and two horizontal grid lines.
                for (i in 1..2) {
                    val x = size.width * i / 3
                    val y = size.height * i / 3
                    drawLine(gridColor, Offset(x, 0f), Offset(x, size.height), thin)
                    drawLine(gridColor, Offset(0f, y), Offset(size.width, y), thin)
                }
                // Blue frame, with a red corner along the top and upper left.
                drawRect(blue, style = Stroke(thick))
                drawLine(red, Offset.Zero, Offset(size.width, 0f), thick, StrokeCap.Round)
                drawLine(red, Offset.Zero, Offset(0f, size.height / 3), thick, StrokeCap.Round)
            },
    ) {
        repeat(3) { row ->
            Row(modifier = Modifier.weight(1f)) {
                repeat(3) { column ->
                    val index = row * 3 + column
                    val mark = board[index]
                    val description = stringResource(
                        R.string.cell_description,
                        row + 1,
                        column + 1,
                        if (mark == null) stringResource(R.string.cell_empty) else playerName(mark),
                    )
                    Cell(
                        mark = mark,
                        onClick = { onCellClick(index) },
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .semantics { contentDescription = description },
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
    // Transparent, so the board's grid lines show through.
    Surface(onClick = onClick, modifier = modifier, color = Color.Transparent) {
        if (mark != null) {
            Mark(mark)
        }
    }
}

@Composable
private fun Mark(player: Player) {
    val color = when (player) {
        Player.X -> MaterialTheme.colorScheme.tertiary
        Player.O -> MaterialTheme.colorScheme.primary
    }
    Canvas(modifier = Modifier.fillMaxSize()) {
        val width = size.minDimension * 0.13f
        val radius = size.minDimension * 0.23f
        when (player) {
            Player.X -> {
                drawLine(color, center + Offset(-radius, -radius), center + Offset(radius, radius), width)
                drawLine(color, center + Offset(-radius, radius), center + Offset(radius, -radius), width)
            }
            Player.O -> drawCircle(color, radius, style = Stroke(width))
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
