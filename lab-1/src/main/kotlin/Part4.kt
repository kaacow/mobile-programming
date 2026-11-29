/**
 * Expected behavior is to apply all operations correctly to the initial `value`
 * and maintain the correct state
 */

class Part4<T : Number>(private var value: Double) {

    fun applyOperation(operator: Operator<T>) {
        when (operator) {
            is Operator.Add -> value += operator.value.toDouble()
            is Operator.Subtract -> value -= operator.value.toDouble()
            is Operator.Multiply -> value *= operator.with.toDouble()
            is Operator.Divide -> {
                if (operator.by.toDouble() == 0.0) {
                    throw ArithmeticException("cannot divide by zero.")
                }
                value /= operator.by.toDouble()
            }
        }
    }

    fun getCurrentValue(): Double {
        return this.value
    }
}

sealed class Operator<T : Number> {
    class Add<T : Number>(val value: T) : Operator<T>()
    class Subtract<T : Number>(val value: T) : Operator<T>()
    class Multiply<T : Number>(val with: T) : Operator<T>()
    class Divide<T : Number>(val by: T) : Operator<T>()
}