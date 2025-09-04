package demo.parallel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ComplexTest {

    private static final double EPS = 1e-9;

    @Test
    void testMinus() {
        Complex a = new Complex(5, 3);
        Complex b = new Complex(2, 1);
        a.minus(b); // (5+3i) - (2+1i) = (3+2i)

        assertEquals(3.0, a.re, EPS);
        assertEquals(2.0, a.im, EPS);
    }

    @Test
    void testDivide() {
        Complex a = new Complex(4, 2);
        Complex b = new Complex(1, -1);
        a.divide(b); // (4+2i) / (1- i) = (1+3i)

        assertEquals(1.0, a.re, EPS);
        assertEquals(3.0, a.im, EPS);
    }

    @Test
    void testSin() {
        Complex a = new Complex(Math.PI / 2, 0);
        a.sin(); // sin(pi/2) = 1

        assertEquals(1.0, a.re, EPS);
        assertEquals(0.0, a.im, EPS);
    }

    @Test
    void testExp() {
        Complex a = new Complex(0, Math.PI);
        a.exp(); // exp(iπ) = -1

        assertEquals(-1.0, a.re, EPS);
        assertEquals(0.0, a.im, EPS);
    }

    @Test
    void testExpWithReal() {
        Complex a = new Complex(1, 0);
        a.exp(); // exp(1) = e

        assertEquals(Math.E, a.re, EPS);
        assertEquals(0.0, a.im, EPS);
    }
}
