package demo.parallel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ComplexTest {

    private static final double EPS = 1e-9;

    @Test
    void testMinusAndAbs() {
        Complex a = new Complex(3.0, 4.0);
        Complex b = new Complex(1.0, 1.0);
        Complex c = a.minus(b); // c = (2,3)
        assertEquals(2.0, c.re, EPS);
        assertEquals(3.0, c.im, EPS);
        assertEquals(5.0, a.abs(), EPS); // abs of original a
    }

    @Test
    void testDivide() {
        Complex a = new Complex(2.0, 3.0);
        Complex b = new Complex(1.0, -1.0);
        // (2+3i)/(1-i) = (-0.5 + 2.5i)
        Complex r = a.divide(b);
        assertEquals(-0.5, r.re, 1e-9);
        assertEquals(2.5, r.im, 1e-9);
    }

    @Test
    void testDivideByZeroThrows() {
        Complex a = new Complex(1.0, 1.0);
        Complex zero = new Complex(0.0, 0.0);
        assertThrows(ArithmeticException.class, () -> a.divide(zero));
    }

    @Test
    void testPowSimple() {
        Complex a = new Complex(1.0, 1.0);
        Complex a2 = a.pow(2); // (1+i)^2 = 0 + 2i
        assertEquals(0.0, a2.re, 1e-9);
        assertEquals(2.0, a2.im, 1e-9);
    }

    @Test
    void testTimesIsMutable() {
        Complex a = new Complex(1.0, 2.0);
        Complex b = new Complex(3.0, 4.0);
        a.times(b); // a becomes (1+2i)*(3+4i) = -5 + 10i
        assertEquals(-5.0, a.re, 1e-9);
        assertEquals(10.0, a.im, 1e-9);
    }
}
