class Solution {
    fun numJewelsInStones(jewels: String, stones: String): Int {
        var count = 0
        for(stone in stones){
            if(stone in jewels){
                count ++
            }
        }
        return count
    }
}