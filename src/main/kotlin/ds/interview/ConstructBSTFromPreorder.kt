package ds.interview

/** Construct BST from preorder traversal using a stack. */
fun bstFromPreorder(preorder: IntArray): TNode? {
    if (preorder.isEmpty()) return null
    val root = TNode(preorder[0])
    val stack = ArrayDeque<TNode>()
    stack.addLast(root)
    for (i in 1 until preorder.size) {
        val value = preorder[i]
        var parent = stack.last()
        if (value < parent.`val`) {
            val node = TNode(value)
            parent.left = node
            stack.addLast(node)
        } else {
            while (stack.isNotEmpty() && stack.last().`val` < value) {
                parent = stack.removeLast()
            }
            val node = TNode(value)
            parent.right = node
            stack.addLast(node)
        }
    }
    return root
}

