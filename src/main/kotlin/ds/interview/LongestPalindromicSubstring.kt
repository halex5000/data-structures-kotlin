package ds.interview

fun longestPalindrome(s: String): String {
    if (s.isEmpty()) return ""
    var bestStart = 0
    var bestLen = 1
    fun expand(l0: Int, r0: Int) {
        var l = l0; var r = r0
        while (l >= 0 && r < s.length && s[l] == s[r]) { l--; r++ }
        val len = r - l - 1
        if (len > bestLen) {
            bestLen = len
            bestStart = l + 1
        }
    }
    for (i in s.indices) {
        expand(i, i)     // odd
        expand(i, i + 1) // even
    }
    return s.substring(bestStart, bestStart + bestLen)
}

