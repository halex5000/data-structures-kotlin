package ds.sorting

/** In-place quicksort (pointer partition). Avg Time: O(n log n), Space: O(log n) */
fun quickSort(arr: IntArray) {
    fun swap(i: Int, j: Int) {
        val t = arr[i]
        arr[i] = arr[j]
        arr[j] = t
    }
    fun qs(start: Int, end: Int) {
        if (start >= end) return
        val pivot = start
        var left = start + 1
        var right = end
        while (right >= left) {
            if (arr[left] > arr[pivot] && arr[right] < arr[pivot]) {
                swap(left, right)
            }
            if (arr[left] <= arr[pivot]) left++
            if (arr[right] >= arr[pivot]) right--
        }
        swap(pivot, right)
        qs(start, right - 1)
        qs(right + 1, end)
    }
    qs(0, arr.lastIndex)
}
