
class Solution {
    private val memo = HashMap<String, Boolean>()

    fun isScramble(s1: String, s2: String): Boolean {
        if (s1 == s2) return true
        if (s1.length != s2.length) return false

        val key = "$s1#$s2"

        if (memo.containsKey(key)) {
            return memo[key]!!
        }

        if (s1.length != s2.length) return false

        if (s1.toCharArray().sorted() != s2.toCharArray().sorted()) {
            memo[key] = false
            return false
        }

        val n = s1.length

        for (i in 1 until n) {
            // Case 1: Without swapping
            val withoutSwap =
                isScramble(s1.substring(0, i), s2.substring(0, i)) &&
                isScramble(s1.substring(i), s2.substring(i))

            if (withoutSwap) {
                memo[key] = true
                return true
            }

            // Case 2: With swapping
            val withSwap =
                isScramble(s1.substring(0, i), s2.substring(n - i)) &&
                isScramble(s1.substring(i), s2.substring(0, n - i))

            if (withSwap) {
                memo[key] = true
                return true
            }
        }

        memo[key] = false
        return false
    }
}
