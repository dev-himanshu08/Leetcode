class Solution {
    fun licenseKeyFormatting(s: String, k: Int): String {
        val chars = s.filter { it != '-' }.uppercase()
        val result = StringBuilder()

        for (i in chars.indices) {
            if (i > 0 && (chars.length - i) % k == 0) {
                result.append('-')
            }
            result.append(chars[i])
        }

        return result.toString()
    }
}