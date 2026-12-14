
//package com.exam;
package com.exam;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class calciTest {

    @Test
    public void testAddition() {
        assertEquals(30, calci.add(10, 20));
    }

    @Test
    public void testSubtraction() {
        assertEquals(10, calci.subtract(20, 10));
    }

    @Test
    public void testMultiplication() {
        assertEquals(200, calci.multiply(10, 20));
    }

    @Test
    public void testDivision() {
        assertEquals(2, calci.divide(20, 10));
    }

    @Test
    public void testDivisionByZero() {
        assertEquals(0, calci.divide(10, 0));
    }
}
