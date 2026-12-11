# SPEC: Tic Tac Toe (A1)

## What we are building
A two-player Tic Tac Toe game for one Android device, built with Jetpack Compose and Material 3 only (no XML layouts). Two people take turns on the same screen.

## Rules and behavior
- 3x3 board. Player 1 is **X** and always starts. Player 2 is **O**.
- The screen always shows whose turn it is.
- Tapping an empty cell places the current player's mark. Tapping a filled cell does nothing.
- The game ends when a player has three in a row (horizontal, vertical, or diagonal), or when all 9 cells are filled with no winner (draw).
- When the game ends, the board stops accepting moves. The screen shows the result ("X wins", "O wins", or "Draw") and a **Play again** button.
- **Play again** clears the board and starts a new game with X.
- Rotating the device mid-game keeps the board, the current turn, and the result.

## Out of scope
- No AI opponent, no online play, no score history, no persistence after the app is closed.

## Design
- **State:** a single UI state (board, current player, result) held in a `ViewModel` and exposed as a `StateFlow`. This is what survives rotation.
- **Game logic:** pure Kotlin, with no Android or Compose imports, so it can be unit tested (winner detection, draw detection, rejecting moves on filled cells).
- **UI:** stateless composables that take state and callbacks. State is hoisted up to the screen.
- **UI structure:** a screen composable with a status text, a 3x3 board, and a Play again button that appears only when the game is over.

## Done when
- All behavior above works on an emulator or device, including rotation.
- Unit tests cover the game logic.
- `./gradlew assembleDebug` succeeds.
- `SPEC.md`, `CLAUDE.md`, `REVIEW_LOG.md` and `README.md` (with the screen recording link) are in the repo.
