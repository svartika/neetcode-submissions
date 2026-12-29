class Solution {

    fun encode(strs: List<String>): String {
        
        var strBuilder = StringBuilder()
        for(str in strs) {
            //strBuilder.append(str.length()+"#")
            strBuilder.append("|#@")
            strBuilder.append(str)
        }
        return strBuilder.toString()
        
    }
// #hello#world
    fun decode(str: String): List<String> {
        var index = 0
        if(str.length==0) return emptyList<String>()
        val result = mutableListOf<String>()
        while(index!=-1) {
            val prevIndex = index
            index = str.indexOf("|#@", index + 3)
            if(index == -1) {
                result.add(str.substring(prevIndex + 3))
                break
            } else {
                result.add(str.substring(prevIndex + 3, index))
            }
            
        }
        return result
    }
}
