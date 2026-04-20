package ru.netology;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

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

    @Test
    void  givenZeroDivisor_whenDivide_thenThrowArithmeticException(){
        //Arrange

        int a = 12;
        int b = 0;

        //Act & Assert
        assertThrows(ArithmeticException.class,()->calculator.divive(a,b));

    }

    @Test
    void givenPositiveNumbers_whenDivide_thenReturnCorrectQuotient() {
        // Arrange
        int a = 12;
        int b = 3;

        // Act
        int result = calculator.divive(a, b);

        // Assert
        assertEquals(4, result);
    }
}