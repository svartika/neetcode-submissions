
class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
        val map = mutableMapOf<Int,Int>()

        val maxHeap = PriorityQueue<Pair<Int,Int>>(compareByDescending{it.second})
        for(num in nums) {
            map[num] = map.getOrDefault(num,0)+1
        }
        for((key,value) in map) {
            maxHeap.add(key to value)
        }
        var iter = 1
        val results = mutableListOf<Int>()
        while(iter<=k){
            results.add(maxHeap.remove().first)
            iter++
        }
        return results.toIntArray()
    }
}
