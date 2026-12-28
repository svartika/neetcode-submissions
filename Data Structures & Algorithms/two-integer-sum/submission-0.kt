class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val hashMap = mutableMapOf<Int, Int>()
        for(i in 0 until nums.size) {
            val desiredNum = target-nums[i]
            if(hashMap[desiredNum]!=null) {
                return listOf(hashMap[desiredNum]!!,i).toIntArray()
            }
            hashMap.put(nums[i], i)
        }
        return  listOf(-1,-1).toIntArray()
    }
}
