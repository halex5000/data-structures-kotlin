package ds.interview

/** HashMap two-sum. Time: O(n), Space: O(n) */
fun twoSum(nums: IntArray, target: Int): IntArray {
    val map = HashMap<Int, Int>() // value -> index
    for (i in nums.indices) {
        val v = nums[i]
        map[v]?.let { return intArrayOf(it, i) }
        map[target - v] = i
    }
    return intArrayOf()
}

