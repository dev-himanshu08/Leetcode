class Solution {
    fun detectCapitalUse(word: String): Boolean {
        return word == word.uppercase() ||
               word == word.lowercase() ||
               word == word[0].uppercase() + word.substring(1).lowercase()
    }
}
