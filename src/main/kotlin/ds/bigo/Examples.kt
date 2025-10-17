package ds.bigo

/** O(n): simple for-loop summation */
fun forLoopSum(n: Int): Int {
    var s = 0
    for (i in 0 until n) s += i
    return s
}

/** O(n): while-loop counting */
fun whileLoop(n: Int): Int {
    var c = 0
    var i = 0
    while (i < n) { c++; i++ }
    return c
}

/** O(n): linear search */
fun contains(arr: IntArray, target: Int): Boolean {
    for (v in arr) if (v == target) return true
    return false
}

/** O(n^2): pairs count */
fun quadraticPairsCount(n: Int): Int {
    var c = 0
    for (i in 0 until n) {
        for (j in i + 1 until n) c++
    }
    return c
}

/** O(1): constant-time example */
fun constantFirst(arr: IntArray): Int? = arr.firstOrNull()

