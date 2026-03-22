package com.example.calculator

import org.junit.Test
import org.junit.Assert.*
import org.mockito.ArgumentMatchers.anyString
import org.mockito.Mockito.mock
import org.mockito.Mockito.times
import org.mockito.Mockito.verify


class CalculatorUnitTest {
    val mockLogger = mock(ILogger::class.java)
    val calculator = Calculator(mockLogger)

    //------Calculator.add----------------------------------------------------
    @Test
    fun add_TwoNumbers_ReturnsSum() {
        val result = calculator.add(2, 3)
        assertEquals(5, result)

        verify(mockLogger, times(1)).log("Add operation: 2 + 3 = 5")
    }

    @Test
    fun add_NegativeNumbers() {
        val result = calculator.add(-2, -3)
        assertEquals(-5, result)

        verify(mockLogger, times(1)).log("Add operation: -2 + -3 = -5")
    }

    @Test
    fun add_logsOperationOnce() {
        calculator.add(2, 3)

        verify(mockLogger, times(1)).log(anyString())
    }

    @Test
    fun add_IntegerOverflow_WrapsAround() {
        val result = calculator.add(Int.MAX_VALUE, 1)
        assertEquals(Int.MIN_VALUE, result)

        verify(mockLogger, times(1)).log("Add operation: ${Int.MAX_VALUE} + 1 = ${Int.MIN_VALUE}")
    }

    //------Calculator.subtract-----------------------------------------------
    @Test
    fun subtract_TwoNumbers_ReturnsDifference() {
        val result = calculator.subtract(5, 2)
        assertEquals(3, result)

        verify(mockLogger, times(1)).log("Subtract operation: 5 - 2 = 3")
    }

    @Test
    fun subtraсt_NegativeNumberResult() {
        val result = calculator.subtract(5, 10)
        assertEquals(-5, result)

        verify(mockLogger, times(1)).log("Subtract operation: 5 - 10 = -5")
    }

    //------Calculator.multiply-----------------------------------------------
    @Test
    fun multiply_ReturnsMult() {
        val result = calculator.multiply(5, 9)
        assertEquals(45, result)

        verify(mockLogger, times(1)).log("Multiply operation: 5 * 9 = 45")
    }

    @Test
    fun multiply_PositiveAndNegative() {
        val result = calculator.multiply(5, -3)
        assertEquals(-15, result)

        verify(mockLogger, times(1)).log("Multiply operation: 5 * -3 = -15")
    }

    @Test
    fun multiply_ByZero_ReturnsZero() {
        val result = calculator.multiply(5, 0)
        assertEquals(0, result)

        verify(mockLogger, times(1)).log("Multiply operation: 5 * 0 = 0")
    }

    //------Calculator.divide-------------------------------------------------
    @Test
    fun divide_ReturnsDiv() {
        val result = calculator.divide(10, 2)
        assertEquals(5, result)

        verify(mockLogger, times(1)).log("Divide operation: 10 / 2 = 5")
    }

    @Test
    fun divide_ByZero_ThrowsException() {
        assertThrows(IllegalArgumentException::class.java) {
            calculator.divide(10, 0)
        }
    }

    @Test
    fun divide_IntegerDivision() {
        val result = calculator.divide(5, 2)
        assertEquals(2, result)

        verify(mockLogger, times(1)).log("Divide operation: 5 / 2 = 2")
    }

    @Test
    fun divide_NegativeNumbers() {
        val result = calculator.divide(-10, 2)
        assertEquals(-5, result)

        verify(mockLogger, times(1)).log("Divide operation: -10 / 2 = -5")
    }
}