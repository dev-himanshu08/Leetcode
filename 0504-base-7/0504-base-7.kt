class Solution {
    fun convertToBase7(num: Int): String {
        if (num == 0) return "0"

        var n = kotlin.math.abs(num)
        val sb = StringBuilder()

        while (n > 0) {
            sb.append(n % 7)
            n /= 7
        }

        if (num < 0) sb.append('-')

        return sb.reverse().toString()
    }
}