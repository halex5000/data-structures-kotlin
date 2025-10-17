package ds.graph

class GraphNode(val value: String) {
    val adjacent: MutableList<GraphNode> = mutableListOf()
    var visited: Boolean = false
}

/** Breadth-first search traversal order. */
fun bfs(start: GraphNode): List<String> {
    val out = mutableListOf<String>()
    val q: ArrayDeque<GraphNode> = ArrayDeque()
    q.add(start)
    start.visited = true
    while (q.isNotEmpty()) {
        val n = q.removeFirst()
        out.add(n.value)
        for (adj in n.adjacent) {
            if (!adj.visited) {
                adj.visited = true
                q.add(adj)
            }
        }
    }
    return out
}

/** Depth-first search traversal order (recursive). */
fun dfs(start: GraphNode): List<String> {
    val out = mutableListOf<String>()
    fun go(n: GraphNode) {
        n.visited = true
        out.add(n.value)
        for (adj in n.adjacent) if (!adj.visited) go(adj)
    }
    go(start)
    return out
}

