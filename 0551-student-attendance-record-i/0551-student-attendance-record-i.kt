class Solution {
       fun checkRecord(s: String): Boolean {
        if (s.count { it == 'A' } >= 2) return false
        if (s.contains("LLL")) return false

        return true
    }
}