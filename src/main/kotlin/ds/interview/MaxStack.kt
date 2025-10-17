package ds.interview

/** Stack with O(1) getMax using auxiliary stack. */
class MaxStack {
    private val stack = ArrayDeque<Int>()
    private val maxs = ArrayDeque<Int>()

    fun push(x: Int) {
        stack.addLast(x)
        if (maxs.isEmpty()) maxs.addLast(x) else if (x >= maxs.last()) maxs.addLast(x)
    }

    fun pop() {
        if (stack.isEmpty()) return
        val v = stack.removeLast()
        if (maxs.isNotEmpty() && v == maxs.last()) maxs.removeLast()
    }

    fun top(): Int = stack.last()

    fun getMax(): Int = maxs.last()
}

