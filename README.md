# Tic Tac Toe

A two-player Tic Tac Toe game for one Android device, built with Jetpack Compose and Material 3.

Assignment 1 (A1) for Mobile Application Development (681180), Colman, by Alon Ganot and Ariel Amosi.

## Screen recording

[Watch the screen recording](https://drive.google.com/file/d/1CJIzgpyxwJSmnAL5ZQmq29nA8RcF6Kih/view?usp=sharing)

## How to play

- Player 1 is **X** and always starts. Player 2 is **O**.
- Tap an empty cell to place your mark. The card under the board shows whose turn it is.
- Three in a row (across, down or diagonally) wins. A full board with no line is a draw.
- When the game ends the board stops accepting moves. Tap **Play again** to start over.
- Rotating the device keeps the board, the turn and the result. Closing the app does not.

## How it works

State flows down to the UI, and taps flow back up as function calls:

```
Game.kt (rules)  <-  GameViewModel (StateFlow)  <->  GameScreen (Compose)
```

| File | What it does |
| --- | --- |
| [`game/Game.kt`](app/src/main/java/com/alonganot/tictactoe/game/Game.kt) | The rules in plain Kotlin: the board, moves, win and draw detection. No Android imports. |
| [`GameViewModel.kt`](app/src/main/java/com/alonganot/tictactoe/GameViewModel.kt) | Holds the game state and exposes it as a `StateFlow`. It survives rotation. |
| [`ui/GameScreen.kt`](app/src/main/java/com/alonganot/tictactoe/ui/GameScreen.kt) | The screen, with separate portrait and landscape layouts. |
| [`MainActivity.kt`](app/src/main/java/com/alonganot/tictactoe/MainActivity.kt) | Applies the theme and shows the screen. |

## Built with

- Kotlin, Jetpack Compose and Material 3 (no XML layouts)
- `ViewModel` and `StateFlow` from AndroidX Lifecycle
- JUnit 4 for unit tests
- Android 7.0 (API 24) or newer

## How to run

1. Open the project folder in Android Studio and let Gradle sync.
2. Pick an emulator or a connected device and press **Run**.

To build from the command line, Gradle needs Java and the Android SDK. If they are not set up, first set `JAVA_HOME` to the `jbr` folder inside your Android Studio installation, and `ANDROID_HOME` to your SDK folder (not needed if `local.properties` exists). Then run:

```
./gradlew assembleDebug
```

## Tests

```
./gradlew testDebugUnitTest
```

The unit tests cover the game rules and the `ViewModel`.

## Project documents

| Document | Contents |
| --- | --- |
| [`SPEC.md`](SPEC.md) | What we are building |
| [`PLAN.md`](PLAN.md) | Milestones |
| [`CLAUDE.md`](CLAUDE.md) | Rules we gave the coding agent |
| [`REVIEW_LOG.md`](REVIEW_LOG.md) | What the agent got wrong and how we fixed it |
| [`AI_DECLARATION.md`](AI_DECLARATION.md) | Declaration of AI use |
