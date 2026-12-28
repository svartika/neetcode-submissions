class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val hashMap = mutableMapOf<String, List<String>>()
        for(str in strs) {
            val key = String(str.toCharArray().apply {sort()})
            if(hashMap[key]!=null) {
                hashMap[key] = hashMap[key]!! + str 
            }
            else {
                hashMap[key] = listOf(str)
            }
        }
        val result = mutableListOf<List<String>>()
        for((key, value) in hashMap) {
            result.add(value)
        }
        return result
    }
}
