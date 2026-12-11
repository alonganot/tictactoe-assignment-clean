# PLAN: Tic Tac Toe (A1)

Milestones in order. Each one ends in a state that builds, and gets its own commit. `SPEC.md` says what to build, `CLAUDE.md` says how.

## M1: Project setup
- [x] Create an Android Studio project (Empty Activity, Kotlin, Compose, Material 3) in the repo root.
- [x] Keep the existing `.md` files and `.gitignore`.
- [x] Check that no XML layouts and no extra libraries were added.

**Done when:** `./gradlew assembleDebug` succeeds and the empty app opens on an emulator.

## M2: Game logic
- [x] Types for the player mark and the game result (`enum` / `sealed`).
- [x] Board, making a move, switching turns.
- [x] Win detection (rows, columns, diagonals) and draw detection.
- [x] Ignore moves on a filled cell or after the game is over.
- [x] Unit tests for all of the above.

**Done when:** the logic has no Android or Compose imports and the unit tests pass.

## M3: ViewModel
- [x] Get approval to add `lifecycle-viewmodel-compose` and `lifecycle-runtime-compose` (needed for `viewModel()` and `collectAsStateWithLifecycle()`).
- [x] A UI state with the board, current player and result.
- [x] A `ViewModel` that exposes it as a `StateFlow`.
- [x] Actions: tap a cell, play again.

**Done when:** the project builds and the tests pass.

## M4: UI
- [x] Stateless composables: status text, 3x3 board, **Play again** button (only when the game is over).
- [x] Screen composable that collects the state with `collectAsStateWithLifecycle()`.
- [x] All user-facing text in `strings.xml`.

**Done when:** a full game can be played to X wins, O wins and a draw, and restarted.

## M5: Verification
- [x] Rotate mid-game and after a game ends: board, turn and result stay.
- [x] Check that the board fits on screen in portrait and landscape.
- [x] Go through every line of `SPEC.md`.
- [x] Both partners can explain every line of the code.

**Done when:** all of the above passes on an emulator or device.

## M6: Submission
- [x] `REVIEW_LOG.md` has at least 3 entries (add them as they happen, not at the end).
- [x] Record a 1-3 minute screen recording and put the link in `README.md`.
- [ ] GitHub repo is private and the lecturer is invited.
- [x] No secrets in git.
- [x] Fill in the course AI declaration form.
- [ ] Tag the submitted commit `a1` and push the tag.

**Done when:** everything is pushed before Thursday 23:59 of the last week of the semester.
