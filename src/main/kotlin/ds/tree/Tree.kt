package ds.tree

data class TreeNode(var value: Int, var left: TreeNode? = null, var right: TreeNode? = null)

/** Level-order (BFS) traversal. Time: O(n), Space: O(n) */
fun levelOrder(root: TreeNode?): List<Int> {
    if (root == null) return emptyList()
    val q: ArrayDeque<TreeNode> = ArrayDeque()
    val out = mutableListOf<Int>()
    q.add(root)
    while (q.isNotEmpty()) {
        val node = q.removeFirst()
        out.add(node.value)
        node.left?.let { q.add(it) }
        node.right?.let { q.add(it) }
    }
    return out
}

/** Preorder DFS: root, left, right */
fun preorder(root: TreeNode?): List<Int> {
    val out = mutableListOf<Int>()
    fun go(n: TreeNode?) {
        if (n == null) return
        out.add(n.value)
        go(n.left)
        go(n.right)
    }
    go(root)
    return out
}

/** Inorder DFS: left, root, right */
fun inorder(root: TreeNode?): List<Int> {
    val out = mutableListOf<Int>()
    fun go(n: TreeNode?) {
        if (n == null) return
        go(n.left)
        out.add(n.value)
        go(n.right)
    }
    go(root)
    return out
}

/** Postorder DFS: left, right, root */
fun postorder(root: TreeNode?): List<Int> {
    val out = mutableListOf<Int>()
    fun go(n: TreeNode?) {
        if (n == null) return
        go(n.left)
        go(n.right)
        out.add(n.value)
    }
    go(root)
    return out
}

