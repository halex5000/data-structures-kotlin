package ds.searching

/**
 * Iterative binary search on a sorted list.
 * Returns index of target or -1.
 * Time: O(log n), Space: O(1)
 */
fun binarySearch(arr: List<Int>, target: Int): Int {
    var left = 0
    var right = arr.lastIndex
    while (left <= right) {
        val mid = (left + right) ushr 1
        val value = arr[mid]
        when {
            value == target -> return mid
            target < value -> right = mid - 1
            else -> left = mid + 1
        }
    }
    return -1
}

/**
 * Recursive binary search on a sorted list.
 * Returns index of target or -1.
 * Time: O(log n), Space: O(log n) recursion
 */
fun binarySearchRecursive(arr: List<Int>, target: Int): Int =
    binarySearchRecursive(arr, target, 0, arr.lastIndex)

private fun binarySearchRecursive(arr: List<Int>, target: Int, left: Int, right: Int): Int {
    if (left > right) return -1
    val mid = (left + right) ushr 1
    val value = arr[mid]
    return when {
        value == target -> mid
        target < value -> binarySearchRecursive(arr, target, left, mid - 1)
        else -> binarySearchRecursive(arr, target, mid + 1, right)
    }
}

