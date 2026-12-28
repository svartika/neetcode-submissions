class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        val hashMapS = mutableMapOf<Char, Int>()
        s.forEach { ch ->
            if (hashMapS[ch] != null) {
                hashMapS[ch] = hashMapS[ch]!! + 1
            } else {
                hashMapS[ch] = 1
            }
        }

        
        t.forEach { ch ->
            if (hashMapS[ch] == null) return false
            hashMapS[ch] = hashMapS[ch]!!-1
            if(hashMapS[ch]==0) hashMapS.remove(ch)
        }

        return hashMapS.isEmpty()
    }
}
