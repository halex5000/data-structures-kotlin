package ds.interview

/** Reverse in-place. */
fun reverseString(s: CharArray) {
    var l = 0
    var r = s.lastIndex
    while (l < r) {
        val t = s[l]
        s[l] = s[r]
        s[r] = t
        l++; r--
    }
}

