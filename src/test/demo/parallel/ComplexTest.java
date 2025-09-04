package demo.parallel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ComplexTest {

    @Test
    void testMinusPositiveNumbers() {
        Complex a = new Complex(5, 3);
        Complex b = new Complex(2, 1);
        a.minus(b);
        assertEquals(3.0, a.getRe(), 1e-9);
        assertEquals(2.0, a.getIm(), 1e-9);
    }

    @Test
    void testMinusNegativeNumbers() {
        Complex a = new Complex(-4, -6);
        Complex b = new Complex(-2, -3);
        a.minus(b);
        assertEquals(-2.0, a.getRe(), 1e-9);
        assertEquals(-3.0, a.getIm(), 1e-9);
    }

    @Test
    void testMinusWithZero() {
        Complex a = new Complex(7, -5);
        Complex b = new Complex(0, 0);
        a.minus(b);
        assertEquals(7.0, a.getRe(), 1e-9);
        assertEquals(-5.0, a.getIm(), 1e-9);
    }

    @Test
    void testMinusSelf() {
        Complex a = new Complex(9, -4);
        a.minus(a);
        assertEquals(0.0, a.getRe(), 1e-9);
        assertEquals(0.0, a.getIm(), 1e-9);
    }
}
