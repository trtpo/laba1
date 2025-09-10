package test.java.demo;

import demo.parallel.Complex;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ComplexTest {

    @Test
    void testPlus() {
        Complex c1 = new Complex(1.0, 2.0);
        Complex c2 = new Complex(3.0, -1.0);

        c1.plus(c2); // результат в c1

        assertEquals(4.0, c1.getRe(), 1e-9);
        assertEquals(1.0, c1.getIm(), 1e-9);
    }

    @Test
    void testTimes() {
        Complex c1 = new Complex(1.0, 2.0);
        Complex c2 = new Complex(3.0, 4.0);

        c1.times(c2); // результат в c1

        // (1 + 2i)(3 + 4i) = 3 + 4i + 6i + 8i² = -5 + 10i
        assertEquals(-5.0, c1.getRe(), 1e-9);
        assertEquals(10.0, c1.getIm(), 1e-9);
    }

    @Test
    void testLengthSQ() {
        Complex c = new Complex(3.0, 4.0);
        assertEquals(25.0, c.lengthSQ(), 1e-9); // 3² + 4² = 25
    }

    @Test
    void testCos() {
        Complex c = new Complex(0.0, 0.0);
        Complex result = c.cos();

        // cos(0) = 1
        assertEquals(1.0, result.getRe(), 1e-9);
        assertEquals(0.0, result.getIm(), 1e-9);

        Complex c2 = new Complex(Math.PI, 0.0);
        Complex result2 = c2.cos();

        // cos(pi) = -1
        assertEquals(-1.0, result2.getRe(), 1e-9);
        assertEquals(0.0, result2.getIm(), 1e-9);
    }
}
