class Solution {
    fun removeKdigits(num: String, k: Int): String {
        val stack = StringBuilder()
        var remaining = k

        for (digit in num) {
            while (stack.isNotEmpty() && remaining > 0 && stack.last() > digit) {
                stack.deleteCharAt(stack.length - 1)
                remaining--
            }
            stack.append(digit)
        }

        while (remaining > 0) {
            stack.deleteCharAt(stack.length - 1)
            remaining--
        }

        val result = stack.toString().trimStart('0')

        return if (result.isEmpty()) "0" else result
    }
}