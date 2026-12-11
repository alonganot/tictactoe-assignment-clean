# REVIEW_LOG

Things the agent got wrong (at least 3 are required before submitting).

| # | What the agent got wrong | How we noticed | How we fixed it |
| --- | --- | --- | --- |
| 1 | Added the wizard project with a hard-coded "Hello" text in a composable, against `CLAUDE.md`. | Ran `/code-review`. | Moved the text to `strings.xml`. |
| 2 | Left the window theme light only, so dark mode could flash white at startup (not reproduced). | Ran `/code-review`. | Added `values-night/themes.xml` with a dark parent. |
| 3 | Wrote a `PLAN.md` that missed the two lifecycle libraries M3/M4 need approval for. | Ran `/code-review`. | Added an approval step to M3. |
| 4 | Wrote README build steps that did not mention the Java and Android SDK setup. | Ran `/code-review`. | Documented `JAVA_HOME` and `ANDROID_HOME`. |
| 5 | Wrote `.gitattributes` that pinned line endings for `gradlew` but not `gradlew.bat`. | Ran `/code-review`. | Added `*.bat text eol=crlf`. |
| 6 | Kept an unused import in `Theme.kt` and an unused `colors.xml` from the template. | Ran `/code-review`. | Removed both. |
| 7 | Told us to use "File > Sync Project with Gradle Files", but that option was not in our menu because Android Studio had not linked the folder as a Gradle project. | The option was missing from the File menu. | Linked the Gradle project, then recreated the `.idea` settings and reopened the folder. |
| 8 | Dropped the space in `={` on the `activity-compose` line of `libs.versions.toml` while adding the lifecycle libraries. | Ran `/code-review`. | Restored the space. |
| 9 | Reused the version key `lifecycleRuntimeKtx` for two more lifecycle libraries, so its name was misleading. | Ran `/code-review`. | Renamed the key to `lifecycle`. |
| 10 | Laid out landscape so that on a nearly square window the board squeezed the status and **Play again** off to almost no width. | Ran `/code-review`. | Gave the board and the side column equal weights. |
| 11 | Left empty cells with no screen reader label, and filled cells without their row and column. | Ran `/code-review`. | Gave every cell a description from `strings.xml`. |
| 12 | Put the landscape title and card in a column that did not scroll, so a short window cut off **Play again**. | Ran `/code-review`. | Added `verticalScroll` to that column. |
| 13 | Changed the status text with no announcement for screen readers. | Ran `/code-review`. | Made the status text a polite live region. |
