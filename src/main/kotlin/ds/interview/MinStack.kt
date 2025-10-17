package ds.interview

/** Stack with O(1) getMin using auxiliary stack. */
class MinStack {
    private val stack = ArrayDeque<Int>()
    private val mins = ArrayDeque<Int>()

    fun push(x: Int) {
        stack.addLast(x)
        if (mins.isEmpty()) mins.addLast(x) else if (x <= mins.last()) mins.addLast(x)
    }

    fun pop() {
        if (stack.isEmpty()) return
        val v = stack.removeLast()
        if (mins.isNotEmpty() && v == mins.last()) mins.removeLast()
    }

    fun top(): Int = stack.last()

    fun getMin(): Int = mins.last()
}

