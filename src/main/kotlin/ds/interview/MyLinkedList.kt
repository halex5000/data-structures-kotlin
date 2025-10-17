package ds.interview

private class ListNode(var `val`: Int) {
    var prev: ListNode? = null
    var next: ListNode? = null
}

class MyLinkedList {
    private var head: ListNode? = null
    private var tail: ListNode? = null
    private var size: Int = 0

    fun get(index: Int): Int {
        if (index < 0 || index >= size) return -1
        var cur = head
        var i = index
        while (i != 0) {
            cur = cur?.next
            i--
        }
        return cur?.`val` ?: -1
    }

    fun addAtHead(v: Int) {
        val node = ListNode(v)
        if (head == null) {
            head = node; tail = node
        } else {
            node.next = head
            head!!.prev = node
            head = node
        }
        size++
    }

    fun addAtTail(v: Int) {
        val node = ListNode(v)
        if (tail == null) {
            head = node; tail = node
        } else {
            node.prev = tail
            tail!!.next = node
            tail = node
        }
        size++
    }

    fun addAtIndex(index: Int, v: Int) {
        when {
            index < 0 || index > size -> return
            index == 0 -> addAtHead(v)
            index == size -> addAtTail(v)
            else -> {
                var cur = head
                var i = index - 1
                while (i != 0) { cur = cur?.next; i-- }
                val node = ListNode(v)
                node.next = cur?.next
                cur?.next?.prev = node
                cur?.next = node
                node.prev = cur
                size++
            }
        }
    }

    fun deleteAtIndex(index: Int) {
        when {
            index < 0 || index >= size -> return
            index == 0 -> {
                val nxt = head?.next
                nxt?.prev = null
                head = nxt
                size--
                if (size == 0) tail = null
            }
            index == size - 1 -> {
                val prev = tail?.prev
                prev?.next = null
                tail = prev
                size--
                if (size == 0) head = null
            }
            else -> {
                var cur = head
                var i = index - 1
                while (i != 0) { cur = cur?.next; i-- }
                val toRemove = cur?.next
                cur?.next = toRemove?.next
                toRemove?.next?.prev = cur
                size--
            }
        }
    }
}

