class Solution {
    fun findErrorNums(nums: IntArray): IntArray {
        val n = nums.size
        val seen = BooleanArray(n + 1)

        var duplicate = 0
        var missing = 0

        for (num in nums) {
            if (seen[num]) {
                duplicate = num
            } else {
                seen[num] = true
            }
        }

        for (i in 1..n) {
            if (!seen[i]) {
                missing = i
                break
            }
        }

        return intArrayOf(duplicate, missing)
    }
}