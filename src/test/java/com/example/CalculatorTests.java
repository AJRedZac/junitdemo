package com.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class CalculatorTests {

    private final Calculator calculator = new Calculator();

    @Test
    void testAddition() {
        assertEquals(5, calculator.add(2, 3), "2 + 3 should equal 5");
        assertEquals(-1, calculator.add(-2, 1), "-2 + 1 should equal -1");
        assertEquals(0, calculator.add(0, 0), "0 + 0 should equal 0");
    }

    @Test
    void testSubtraction() {
        assertEquals(1, calculator.sub(3, 2), "3 - 2 should equal 1");
        assertEquals(-5, calculator.sub(-2, 3), "-2 - 3 should equal -5");
    }

    @Test
    void testMultiplication() {
        assertEquals(6, calculator.mul(2, 3), "2 * 3 should equal 6");
        assertEquals(0, calculator.mul(0, 5), "0 * 5 should equal 0");
        assertEquals(-15, calculator.mul(-3, 5), "-3 * 5 should equal -15");
    }

    @Test
    void testDivision() {
        assertEquals(2, calculator.div(6, 3), "6 / 3 should equal 2");
        assertEquals(-4, calculator.div(-8, 2), "-8 / 2 should equal -4");
    }

    @Test
    void testDivisionByZeroThrowsException() {
        Exception exception = assertThrows(ArithmeticException.class, () -> calculator.div(1, 0),
            "Division by Zero should throw ArithmeticException");

        String expectedMessage = "Can't divide by zero";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));
    }
}
