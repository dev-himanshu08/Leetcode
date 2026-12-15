class Solution {
    fun smallerNumbersThanCurrent(nums: IntArray): IntArray {
        val sorted = nums.sorted()
        val map = HashMap<Int, Int>()

        for (i in sorted.indices) {
            map.putIfAbsent(sorted[i], i)
        }

        return IntArray(nums.size) { i ->
            map[nums[i]]!!
        }
    }
}