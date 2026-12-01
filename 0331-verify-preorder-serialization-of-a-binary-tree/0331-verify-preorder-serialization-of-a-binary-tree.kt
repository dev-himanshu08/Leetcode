class Solution {
    fun isValidSerialization(preorder: String): Boolean {
        val nodes = preorder.split(",")
        var slots = 1

        for (node in nodes) {
            slots--

            if (slots < 0) {
                return false
            }

            if (node != "#") {
                slots += 2
            }
        }

        return slots == 0
    }
}