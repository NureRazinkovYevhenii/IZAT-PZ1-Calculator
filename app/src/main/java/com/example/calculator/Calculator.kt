package com.example.calculator

class Calculator(private val logger: ILogger) {
    fun add(a: Int, b: Int): Int {
        val result = a + b
        logger.log("Add operation: $a + $b = $result")
        return result
    }

    fun subtract(a: Int, b: Int): Int {
        val result = a - b
        logger.log("Subtract operation: $a - $b = $result")
        return result
    }

    fun multiply(a: Int, b: Int): Int {
        val result = a * b
        logger.log("Multiply operation: $a * $b = $result")
        return result
    }

    fun divide(a: Int, b: Int): Int {
        if (b == 0) {
            throw IllegalArgumentException("Division by zero")
        }
        val result = a / b
        logger.log("Divide operation: $a / $b = $result")
        return result
    }
}