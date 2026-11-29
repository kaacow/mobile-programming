import org.junit.jupiter.api.Test

import org.junit.jupiter.api.Assertions.*

class Part3Test {

    private val instance: Part3 = Part3()

    @Test
    fun containsLucky() {
        // case 1
        val expected1 = true
        assertEquals(instance.containsLucky(30, 100) { it == 80 }, expected1)

        // case 2
        val expected2 = false
        assertEquals(instance.containsLucky(40, 60) { it == 80 }, expected2)
    }

    @Test
    fun selectedChars() {
        // case 1
        val expected1 = setOf("Hlo", "WWo")
        val input1 = mapOf(Pair("Hello", arrayOf(0, 3, 4)), Pair("World", arrayOf(0, 0, 1)))
        assertEquals(instance.selectedChars(input1), expected1)

        // case 2
        val expected2 = setOf("SOS", "aspu")
        val input2 = mapOf(Pair("BHOS", arrayOf(3,2,3)), Pair("Campus", arrayOf(1,5,3,4)))
        assertEquals(instance.selectedChars(input2), expected2)
    }
}