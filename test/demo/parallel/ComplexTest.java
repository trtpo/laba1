package demo.parallel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ComplexTest {

    @Test
    void testAddition() {
        Complex a = new Complex(1, 2);
        Complex b = new Complex(3, 4);
        a.plus(b);
        assertEquals(4.0, a.re, 0.001);
        assertEquals(6.0, a.im, 0.001);
    }

    @Test
    void testMultiplication() {
        Complex a = new Complex(1, 1);
        Complex b = new Complex(2, 3);
        a.times(b);
        assertEquals(-1.0, a.re, 0.001);
        assertEquals(5.0, a.im, 0.001);
    }

    @Test
    void testDivision() {
        Complex a = new Complex(2, 4);
        Complex b = new Complex(1, 1);
        Complex result = a.divide(b);
        assertEquals(3.0, result.re, 0.001);
        assertEquals(1.0, result.im, 0.001);
    }

    @Test
    void testAbs() {
        Complex z = new Complex(3, 4);
        assertEquals(5.0, z.abs(), 0.001);
    }

    @Test
    void testPow() {
        Complex z = new Complex(2, 0);
        Complex result = z.pow(3);
        assertEquals(8.0, result.re, 0.001);
        assertEquals(0.0, result.im, 0.001);
    }
}