class Solution {
    fun magicalString(n: Int): Int {
        if (n <= 0) return 0
        if (n <= 3) return 1

        val s = IntArray(n + 2)
        s[0] = 1
        s[1] = 2
        s[2] = 2

        var read = 2
        var write = 3
        var current = 1
        var count = 1

        while (write < n) {
            val length = s[read]

            repeat(length) {
                if (write >= n) return@repeat

                s[write] = current

                if (current == 1) {
                    count++
                }

                write++
            }

            current = if (current == 1) 2 else 1
            read++
        }

        return count
    }
}