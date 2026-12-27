class Solution {
  fun wordPattern(pattern: String, s: String): Boolean {
    val words = s.split(" ")

    if (pattern.length != words.size) return false

    val charToWord = mutableMapOf<Char, String>()
    val wordToChar = mutableMapOf<String, Char>()

    for (i in pattern.indices) {
        val char = pattern[i]
        val word = words[i]

        if (charToWord.containsKey(char) && charToWord[char] != word) {
            return false
        }

        if (wordToChar.containsKey(word) && wordToChar[word] != char) {
            return false
        }

        charToWord[char] = word
        wordToChar[word] = char
    }

    return true
}
}