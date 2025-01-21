class Part2 {

    /**
     * Expected result for input `(firstName = "John", lastName = "Doe")` is `"J D"`
     */
    fun initials(firstName: String, lastName: String): String {
        val firstNameI = firstName.firstOrNull()?.uppercase() ?: ""
        val lastNameI = lastName.firstOrNull()?.uppercase() ?: ""
        return listOf(firstNameI, lastNameI).filter { it.isNotEmpty() }.joinToString(" ")
        //filter function will iterate over the elements in our list, and if they are empty they will kinda get removed
    }

    /**
     * Expected result for input `Triple(23, 10, 2024)` is `"23/10/2024"`
     */
    fun formattedDate(date: Triple<Int, Int, Int>): String {
        return "%02d/%02d/%04d".format(date.first, date.second, date.third)
    }

    /**
     * Expected result for input `58` is `False`
     * Expected result for input `5B` is `True`
     */
    fun isBadNumbers(number: String): Boolean {
        return number.any { it.isLetter() }
    }
}