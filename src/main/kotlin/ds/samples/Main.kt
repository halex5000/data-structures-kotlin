package ds.samples

import ds.searching.binarySearch
import ds.sorting.quickSort

fun main() {
    // Quick demo: sort an array and binary search in a list
    val arr = intArrayOf(5, 2, 9, 2, -1, 7)
    quickSort(arr)
    println("sorted: ${arr.joinToString()}")

    val list = listOf(-5, -1, 0, 2, 2, 7, 9)
    val idx = binarySearch(list, 2)
    println("binarySearch(2) -> index=$idx, value=${if (idx >= 0) list[idx] else null}")
}

