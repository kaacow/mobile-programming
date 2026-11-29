class Part1 {

    /**
     * Expected result for input `"John"` is `"Hello, John!"`
     */
    fun sayHello(name: String): String {
        return "Hello, $name!"
    }

    /**
     * Expected result for input `(from = 2, to = 8, withStep = 2)` is `"2,4,6,8"`
     */
    fun printInRange(from: Int, to: Int, withStep: Int): String {
        return (from..to step withStep).joinToString(",")
    }

    /**
     * Expected result for input `Ghost("Casper", isVisible = false)` is `False`
     */
    fun isVisible(ghost: Ghost?): Boolean {
        return ghost?.isVisible ?: false
    }
}

data class Ghost(
    val name: String,
    var isVisible: Boolean
)