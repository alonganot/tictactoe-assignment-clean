# CLAUDE.md: rules for the agent

Project: Tic Tac Toe for Android. See `SPEC.md` for what to build. If anything conflicts with `SPEC.md`, ask before changing it.

## Stack
- Kotlin, Jetpack Compose, Material 3 only.
- **No XML layouts**, no Views, no Fragments, no `findViewById`.
- State lives in a `ViewModel` and is exposed as `StateFlow`. Collect it in Compose with `collectAsStateWithLifecycle()`.
- Rotation must not reset the game. Do not work around this with `android:configChanges` in the manifest.
- No extra libraries unless I approve them first (no Hilt, Room, Retrofit, etc.).

## Code rules
- Keep game logic (board, moves, win/draw detection) in plain Kotlin with no Android or Compose imports.
- Composables are stateless: they take state and lambdas, and state is hoisted up.
- Keep it small and simple. No abstractions, interfaces, or layers beyond what the spec needs.
- Use a `sealed`/`enum` type for player marks and game result. No magic strings or ints.
- No hard-coded user-facing text in composables: put strings in `strings.xml`.
- Follow the conventions taught in class. If unsure, ask rather than guess.

## Workflow
- Make small changes and explain each one briefly. I must understand every line, so no large unexplained rewrites.
- Do not touch files unrelated to the current task.
- Before saying a change is done, run `./gradlew assembleDebug` and the unit tests, and report the real result.
- Never commit or push unless I ask. Never commit secrets (keys, `google-services.json`, `local.properties`).
- When you make a mistake that I catch, remind me to add it to `REVIEW_LOG.md`.
