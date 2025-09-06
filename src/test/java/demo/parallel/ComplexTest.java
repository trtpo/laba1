package demo.parallel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ComplexTest {
    @Test
    void testCos() {
        Complex a = new Complex(5, 4);
        Complex b = a.cos();

        assertEquals(Math.cos(a.getReal()) * Math.cosh(a.getImag()), b.getReal());
        assertEquals(-Math.sin(a.getReal()) * Math.sinh(a.getImag()), b.getImag());
    }

    @Test
    void testScale() {
        Complex a = new Complex(5, -2);
        Complex b = a.scale(2);

        assertEquals(10, b.getReal());
        assertEquals(-4, b.getImag());
    }

    @Test
    void testPlus() {
        Complex a = new Complex(7, -4);
        Complex b = new Complex(9, 3);
        Complex c = a.plus(b);

        assertEquals(16, c.getReal());
        assertEquals(-1, c.getImag());
    }
}
