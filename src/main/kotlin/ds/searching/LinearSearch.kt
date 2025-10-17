package ds.searching

/**
 * Returns the index of [target] in [arr] using linear search, or -1 if not found.
 * Time: O(n), Space: O(1)
 */
fun linearSearch(arr: List<Int>, target: Int): Int {
    for (i in arr.indices) {
        if (arr[i] == target) return i
    }
    return -1
}

