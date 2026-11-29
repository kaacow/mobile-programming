import org.junit.jupiter.api.Test

import org.junit.jupiter.api.Assertions.*

class Part4Test {

    @Test
    fun applyOperationWithDouble() {
        val instance = Part4<Double>(0.0)

        instance.applyOperation(Operator.Add(1.0))
        instance.applyOperation(Operator.Multiply(5.0))
        instance.applyOperation(Operator.Subtract(2.0))

        assertEquals(instance.getCurrentValue(), 3.0)

        instance.applyOperation(Operator.Multiply(10.0))
        instance.applyOperation(Operator.Subtract(20.0))

        assertEquals(instance.getCurrentValue(), 10.0)

        instance.applyOperation(Operator.Divide(2.0))

        assertEquals(instance.getCurrentValue(), 5.0)

        instance.applyOperation(Operator.Add(4.3))
        instance.applyOperation(Operator.Add(7.6))
        assertEquals(instance.getCurrentValue(), 16.9)
    }

    @Test
    fun applyOperationWithInteger() {
        val instance = Part4<Int>(0.0)

        instance.applyOperation(Operator.Add(1))
        instance.applyOperation(Operator.Multiply(6))
        instance.applyOperation(Operator.Subtract(9))

        assertEquals(instance.getCurrentValue(), -3.0)

        instance.applyOperation(Operator.Add(80))
        instance.applyOperation(Operator.Divide(11))
        instance.applyOperation(Operator.Subtract(2))

        assertEquals(instance.getCurrentValue(), 5.0)

        instance.applyOperation(Operator.Add(1007))

        assertEquals(instance.getCurrentValue(), 1012.0)
    }
}