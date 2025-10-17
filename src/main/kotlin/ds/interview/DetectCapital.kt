package ds.interview

fun detectCapitalUse(word: String): Boolean {
    var caps = 0
    for (c in word) if (c in 'A'..'Z') caps++
    return caps == word.length || caps == 0 || (caps == 1 && word.first() in 'A'..'Z')
}

