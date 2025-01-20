import org.junit.jupiter.api.Test

import org.junit.jupiter.api.Assertions.*

class Part2Test {

    private val instance: Part2 = Part2()

    @Test
    fun initials() {
        // case 1
        val expected1 = "J D"
        assertEquals(instance.initials("Jhon", "Doe"), expected1)

        // case 2
        val expected2 = "M C"
        assertEquals(instance.initials("Marie", "Curie"), expected2)

        // case 2
        val expected3 = "B"
        assertEquals(instance.initials("Bob", ""), expected3)

        // case 2
        val expected4 = "M"
        assertEquals(instance.initials("", "Marley"), expected4)
    }

    @Test
    fun formattedDate() {
        // case 1
        val expected1 = "23/10/2024"
        assertEquals(instance.formattedDate(Triple(23, 10, 2024)), expected1)

        // case 2
        val expected2 = "04/05/2024"
        assertEquals(instance.formattedDate(Triple(4, 5, 2024)), expected2)
    }

    @Test
    fun isBadNumber() {
        // case 1
        val expected1 = false
        assertEquals(instance.isBadNumbers("58"), expected1)

        // case 2
        val expected2 = true
        assertEquals(instance.isBadNumbers("5B"), expected2)

        // case 3
        val expected3 = true
        assertEquals(instance.isBadNumbers("10000O"), expected3)
    }
}