import org.junit.jupiter.api.Test

import org.junit.jupiter.api.Assertions.*

class Part1Test {

    private val instance: Part1 = Part1()

    @Test
    fun sayHello() {
        // case 1
        val expected1 = "Hello, John!"
        assertEquals(instance.sayHello("John"), expected1)

        // case 2
        val expected2 = "Hello, BHOS!"
        assertEquals(instance.sayHello("BHOS"), expected2)

        // case 3
        val expected3 = "Hello, Luna_r!"
        assertEquals(instance.sayHello("Luna_r"), expected3)
    }

    @Test
    fun printInRange() {
        // case 1
        val expected = "2,4,6,8"
        assertEquals(instance.printInRange(2,8,2), expected)

        // case 2
        val expected2 = "3,6,9"
        assertEquals(instance.printInRange(3,10,3), expected2)

        // case 3
        val expected3 = ""
        assertEquals(instance.printInRange(100,50,9), expected3)

        // case 4
        val expected4 = "50,58,66,74"
        assertEquals(instance.printInRange(50,80,8), expected4)
    }

    @Test
    fun isVisible() {
        // case 1
        val expected1 = false
        val ghost1 = Ghost("Casper", false)
        assertEquals(instance.isVisible(ghost1), expected1)

        // case 2
        val expected2 = true
        val ghost2 = Ghost("Darth Vader", true)
        assertEquals(instance.isVisible(ghost2), expected2)

        // case 3
        val expected3 = false
        val ghost3 = null
        assertEquals(instance.isVisible(ghost3), expected3)
    }
}