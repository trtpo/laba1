package demo.parallel;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ComplexTest {

    @Test
    void testSquarePositiveNumbers() {
        Complex c = new Complex(1, 2);
        c.square(); // (1 + 2i)^2 = -3 + 4i

        assertEquals(-3.0, c.getRe(), 1e-9);
        assertEquals(4.0, c.getIm(), 1e-9);
    }

    @Test
    void testSquareNegativeNumbers() {
        Complex c = new Complex(-2, -3);
        c.square(); // (-2 - 3i)^2 = (-2)^2 - (-3)^2 + 2*(-2)*(-3)i = -5 + 12i

        assertEquals(-5.0, c.getRe(), 1e-9);
        assertEquals(12.0, c.getIm(), 1e-9);
    }

    @Test
    void testSquarePureReal() {
        Complex c = new Complex(5, 0);
        c.square(); // (5 + 0i)^2 = 25

        assertEquals(25.0, c.getRe(), 1e-9);
        assertEquals(0.0, c.getIm(), 1e-9);
    }

    @Test
    void testSquarePureImaginary() {
        Complex c = new Complex(0, 4);
        c.square(); // (0 + 4i)^2 = -16

        assertEquals(-16.0, c.getRe(), 1e-9);
        assertEquals(0.0, c.getIm(), 1e-9);
    }

    @Test
    void testSquareZero() {
        Complex c = new Complex(0, 0);
        c.square(); // (0 + 0i)^2 = 0

        assertEquals(0.0, c.getRe(), 1e-9);
        assertEquals(0.0, c.getIm(), 1e-9);
    }
}