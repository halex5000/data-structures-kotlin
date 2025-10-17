package ds.interview

class SLNode(var `val`: Int) {
    var next: SLNode? = null
}

/** Iterative reverse of singly linked list. */
fun reverseList(head: SLNode?): SLNode? {
    var pre: SLNode? = null
    var cur = head
    while (cur != null) {
        val suc = cur.next
        cur.next = pre
        pre = cur
        cur = suc
    }
    return pre
}

