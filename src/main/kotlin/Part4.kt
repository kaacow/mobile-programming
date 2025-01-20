/**
 * Expected behavior is to apply all operations correctly to the initial `value`
 * and maintain the correct state
 */

class Part4<T : Number>(private var value: Double) {

    fun applyOperation(operator: Operator<T>) {
        TODO("Not implemented")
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