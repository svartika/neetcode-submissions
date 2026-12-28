class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
        val numSet = mutableSetOf<Int>()
        var i=0
        while(i<nums.size) {
            if(numSet.contains(nums[i])) return true
            else numSet.add(nums[i])
            i++
        }
        return false
    }
}