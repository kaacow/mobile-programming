class Part3 {

    /**
     * Expected result for input `(start = 30, end = 100)` is `true`
     */
    fun containsLucky(start: Int, end: Int, isLucky: (Int) -> Boolean): Boolean {
        for (i in start..end) {
            if (isLucky(i)) return true
        }
        return false
    }

    /**
     * Expected result for input `[{"Hello": arrayOf(0,3,4)}, {"World": arrayOf(0,0,1)},]` is `{"Hlo", "WWo"}`
     */
    fun selectedChars(map: Map<String, Array<Int>>): Set<String> {
        return map.map { (key, indices) ->
            indices.map { index -> key.getOrNull(index) ?: "" }.joinToString("") }.toSet()
    }
}