package ds.interview

data class TNode(var `val`: Int, var left: TNode? = null, var right: TNode? = null)

/** Build binary tree from preorder and inorder traversals. */
fun buildTree(preorder: IntArray, inorder: IntArray): TNode? {
    val idx = HashMap<Int, Int>(inorder.size)
    inorder.forEachIndexed { i, v -> idx[v] = i }
    var prePos = 0
    fun helper(l: Int, r: Int): TNode? {
        if (l >= r) return null
        val v = preorder[prePos++]
        val root = TNode(v)
        val m = idx[v]!!
        root.left = helper(l, m)
        root.right = helper(m + 1, r)
        return root
    }
    return helper(0, inorder.size)
}

