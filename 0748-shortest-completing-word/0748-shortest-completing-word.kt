class Solution {
   fun shortestCompletingWord(licensePlate: String, words: Array<String>): String {
    val required = IntArray(26)

    for (ch in licensePlate) {
        if (ch.isLetter()) {
            required[ch.lowercaseChar() - 'a']++
        }
    }

    var result = ""

    for (word in words) {
        val count = IntArray(26)

        for (ch in word) {
            count[ch.lowercaseChar() - 'a']++
        }

        var isCompleting = true

        for (i in 0 until 26) {
            if (count[i] < required[i]) {
                isCompleting = false
                break
            }
        }

        if (isCompleting) {
            if (result.isEmpty() || word.length < result.length) {
                result = word
            }
        }
    }

    return result
}
}