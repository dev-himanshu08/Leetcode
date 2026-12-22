class Solution {
    fun findRestaurant(list1: Array<String>, list2: Array<String>): Array<String> {
        val map = HashMap<String, Int>()

        for (i in list1.indices) {
            map[list1[i]] = i
        }

        var minSum = Int.MAX_VALUE
        val result = mutableListOf<String>()

        for (j in list2.indices) {
            val str = list2[j]

            if (map.containsKey(str)) {
                val sum = map[str]!! + j

                if (sum < minSum) {
                    minSum = sum
                    result.clear()
                    result.add(str)
                } else if (sum == minSum) {
                    result.add(str)
                }
            }
        }

        return result.toTypedArray()
    }
}