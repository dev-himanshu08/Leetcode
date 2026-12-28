class Solution {
 
fun toLowerCase(s: String): String {
    val result = StringBuilder()

    for (ch in s) {
        if (ch in 'A'..'Z') {
            result.append(ch + 32)
        } else {
            result.append(ch)
        }
    }

    return result.toString()
}

}