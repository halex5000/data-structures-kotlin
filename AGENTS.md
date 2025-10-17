# Repository Guidelines

## Project Structure & Module Organization
- Source: `src/main/kotlin/ds/...` (packages: `searching`, `sorting`, `tree`, `graph`, `interview`, `bigo`).
- Tests: `src/test/kotlin/...` mirroring `src/main/kotlin` packages (create if adding tests).
- Build scripts: `build.gradle.kts`, `settings.gradle.kts`.
- No application entrypoint; functions are library-style for reuse and learning.

## Build, Test, and Development Commands
- Build all: `./gradlew build` — compiles and runs tests.
- Test only: `./gradlew test` — runs JUnit Platform with Kotlin Test.
- Clean: `./gradlew clean` — removes build outputs.
- Run demo: `./gradlew run` — executes `ds.samples.MainKt` with sample output.
- IDE usage: Open in IntelliJ IDEA, use Gradle tool window for tasks.
- Ad‑hoc exploration: use Kotlin REPL/IDE; call functions like `quickSort(arr)`.

Requirements: JDK 17+, Kotlin JVM 1.9.x (configured via Gradle wrapper).

Gradle defaults: see `gradle.properties` (`parallel`, `caching`, toolchain auto-download). Test logging shows passed/skipped/failed.

## Coding Style & Naming Conventions
- Indentation: 4 spaces; Kotlin official code style.
- Packages: lowercase dot notation (e.g., `ds.sorting`).
- Classes/objects: `PascalCase` (e.g., `Graph`, `MinStack`).
- Functions/variables: `camelCase` (e.g., `binarySearch`, `quickSort`).
- Constants: `UPPER_SNAKE_CASE` with `const val`.
- Files: match primary type or topic (e.g., `QuickSort.kt`).
- Prefer `val` + immutability; keep functions small, pure, and side‑effect free.
- Add brief KDoc for public APIs and non‑obvious algorithms (complexity, approach).

## Testing Guidelines
- Frameworks: Kotest (runner on JUnit 5) with property-based tests.
- Location: `src/test/kotlin/...` mirroring package under test.
- Naming: `FooBarTest.kt`; descriptive test names/specs (e.g., StringSpec/ShouldSpec).
- Coverage: include happy path, edge cases (empty/singleton, negatives, duplicates), and large inputs.
- Run: `./gradlew test` (uses JUnit Platform). Keep tests deterministic and fast.

## Commit & Pull Request Guidelines
- Commits: follow Conventional Commits (enforced by `.githooks/commit-msg`).
  - Examples: `feat(sorting): add merge sort`, `fix(searching): handle empty list`.
- PRs: clear description, rationale, complexity notes, and links to issues.
- Include: examples/inputs used, performance notes if relevant, and before/after behavior.
- Checklist: code formatted, builds cleanly, tests added/updated and passing.

Hooking & Linting
- Configure hooks after cloning: `git config core.hooksPath .githooks`.
- Pre-commit runs `ktlintCheck` and `test` (use `./gradlew ktlintFormat` to auto-fix style).
- `./gradlew build` also fails on style issues (ktlint wired into `check`).

## Adding New Algorithms
- Place under the most specific `ds.<topic>` package.
- Keep APIs minimal and consistent with existing functions (collections in/out, zero I/O).
- Document time/space complexity and typical use cases.
