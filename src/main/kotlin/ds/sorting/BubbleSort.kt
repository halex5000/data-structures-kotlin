package ds.sorting

/** In-place bubble sort. Time: O(n^2), Space: O(1) */
fun bubbleSort(arr: IntArray) {
    for (iter in arr.indices) {
        for (i in 0 until arr.size - 1 - iter) {
            if (arr[i] > arr[i + 1]) {
                val tmp = arr[i]
                arr[i] = arr[i + 1]
                arr[i + 1] = tmp
            }
        }
    }
}

