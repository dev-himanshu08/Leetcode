class Solution {
    fun findWords(words: Array<String>): Array<String> {
        val row1 = "qwertyuiop"
        val row2 = "asdfghjkl"
        val row3 = "zxcvbnm"

        return words.filter { word ->
            val wordLower = word.lowercase()

            wordLower.all { it in row1 } ||
            wordLower.all { it in row2 } ||
            wordLower.all { it in row3 }
        }.toTypedArray()
    }
}