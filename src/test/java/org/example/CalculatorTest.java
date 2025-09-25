package org.example;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    Calculator calc = new Calculator();
    @Test
    void testAdd_OnePlusTwo_ShouldReturnThree() {
        int answer = calc.add(1,2);
        assertEquals(3, answer);

    }
    @Test
    void testSubstract_ThreeMinusTwo_ShouldReturnOne(){
        int answer = calc.substract(3,2);
        assertEquals(1,answer);
    }

    @Test
    void testMultiply_ThreeTimesFive_ShouldReturnFifteen(){
        int answer = calc.multiply(3,5);
        assertEquals(15,answer);
    }

    @Test
    void testDivide_TenByFive_ShouldReturnTwo(){
        int answer = calc.divide(10,5);
        assertEquals(2,answer);

    }
    @Test
    void testDivide_ByZero_ShouldThrowArithmeticException(){
        assertThrows(ArithmeticException.class,()->{calc.divide(10,0);});
    }
}