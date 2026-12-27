class Solution {
   fun titleToNumber(columnTitle: String): Int {
    var result = 0

    for (char in columnTitle) {
        result = result * 26 + (char - 'A' + 1)
    }

    return result
}
}