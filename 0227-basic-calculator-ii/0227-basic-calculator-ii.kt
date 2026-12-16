
class Solution {
    fun calculate(s: String): Int {
        val stack = ArrayDeque<Int>()
        var num = 0
        var sign = '+'

        for (i in s.indices) {
            val ch = s[i]

            if (ch.isDigit()) {
                num = num * 10 + (ch - '0')
            }

            if ((!ch.isDigit() && ch != ' ') || i == s.lastIndex) {
                when (sign) {
                    '+' -> stack.addLast(num)
                    '-' -> stack.addLast(-num)
                    '*' -> stack.addLast(stack.removeLast() * num)
                    '/' -> stack.addLast(stack.removeLast() / num)
                }

                sign = ch
                num = 0
            }
        }

        return stack.sum()
    }
}
