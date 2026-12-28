class Solution {
  
fun countBinarySubstrings(s: String): Int {
    var previous = 0
    var current = 1
    var result = 0

    for (i in 1 until s.length) {
        if (s[i] == s[i - 1]) {
            current++
        } else {
            result += minOf(previous, current)
            previous = current
            current = 1
        }
    }

    result += minOf(previous, current)

    return result
}

}