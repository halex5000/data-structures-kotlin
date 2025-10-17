# Kotlin Port

This folder contains Kotlin implementations of the algorithms in the repository, organized by package:

- `ds.searching`: linear/binary search (iterative + recursive)
- `ds.sorting`: bubble, selection, insertion, quick, merge sort
- `ds.tree`: tree node + DFS/BFS traversals
- `ds.graph`: graph node + DFS/BFS traversals
- `ds.interview`: common interview problems (Two Sum, Min/Max Stack, LinkedList, reverse list/string, tree construction/inversion, longest palindrome, etc.)

Build and test (requires Java 17+):

- Build: `./gradlew build`
- Run tests: `./gradlew test`
- Kotlin REPL import (example): `kotlinc -script` or use IDE; functions are top-level.

File examples:

- `src/main/kotlin/ds/sorting/QuickSort.kt` → `fun quickSort(arr: IntArray)`
- `src/main/kotlin/ds/searching/BinarySearch.kt` → `fun binarySearch(arr: List<Int>, target: Int): Int`

Note: No application entrypoint is provided; functions are library-style for learning and reuse.
