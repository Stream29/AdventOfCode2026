# Advent of Code 2026 (Kotlin)

Solutions for [Advent of Code 2026](https://adventofcode.com/2026) (Day 01 – Day 12), built with the standalone **Kotlin CLI / Amper** (`./kotlin`, Kotlin 2.4, JDK 25, Power-Assert enabled).

## Project Layout

- `src/dayXX/DayXX.kt` — Solution object (`DaySolution`) + standalone `main()` entry point per day (`package dayXX`).
- `test/dayXX/DayXXTest.kt` — Example-input unit tests (`assertEquals` powered by Kotlin Power-Assert).
- `src/util/` — Input loader/downloader (`AocInput.kt`), timed runner (`DaySolution.kt`), and text helpers (`Parsing.kt`).
- `inputs/dayXX.txt` — Personal puzzle inputs (git-ignored per AoC rules).

## Puzzle Inputs & `AOC_SESSION`

`readInput(day)` reads `inputs/dayXX.txt` if present; otherwise it automatically downloads and caches it using `AOC_SESSION` resolved in order:

1. Process environment variable `AOC_SESSION`
2. Repo-local `.env` (git-ignored): `AOC_SESSION=<your_session_cookie>`
3. Shared workspace env `~/ACodeSpace/aoc.env`: `AOC_SESSION=<your_session_cookie>`

## Running

- **IntelliJ IDEA**: Click the gutter Run icon on `main()` in `src/dayXX/DayXX.kt` or on `@Test` in `test/dayXX/DayXXTest.kt`.
- **CLI**:
  ```bash
  ./kotlin test                              # Run all tests
  ./kotlin test --include-classes='*Day01*'  # Run Day 01 tests only
  ./kotlin run -- 1                          # Run Day 01 solution
  ./kotlin run --main-class=day01.Day01Kt    # Run Day 01 main() directly
  ./kotlin run                               # Run all registered days
  ```
