package ru.netology;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {
    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void givenPositiveNumbers_whenAdd_thenReturnCorrectSum() {
        int result = calculator.add(5, 6);
        assertEquals(11, result);
    }
}