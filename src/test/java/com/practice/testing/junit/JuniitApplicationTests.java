package com.practice.testing.junit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class JuniitApplicationTests {

    Calculator calculator;

    @Test
    void contextLoads() {
    }

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void testAdd() {
        int result = calculator.add(2, 3);
        assertEquals(5, result);
    }

    @Test
    void testSubtract() {
        calculator.subtract(2, 3);
        int result = calculator.subtract(5, 3);
        assertEquals(2, result);
    }

}
