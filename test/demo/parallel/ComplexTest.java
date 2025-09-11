package demo.parallel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ComplexTest {

    private static final double DELTA = 1e-10; // Tolerance for floating-point comparisons

    @Test
    void testMinus() {
        // Test case 1: Subtract two complex numbers with positive real and imaginary parts
        Complex a = new Complex(3.0, 4.0);
        Complex b = new Complex(1.0, 2.0);
        Complex result = a.minus(b);
        assertEquals(2.0, result.getRe(), DELTA, "Real part should be 3.0 - 1.0 = 2.0");
        assertEquals(2.0, result.getIm(), DELTA, "Imaginary part should be 4.0 - 2.0 = 2.0");
        assertSame(a, result, "minus() should return the same object (this)");

        // Test case 2: Subtract complex number with negative parts
        a = new Complex(-2.0, -3.0);
        b = new Complex(-1.0, -1.0);
        result = a.minus(b);
        assertEquals(-1.0, result.getRe(), DELTA, "Real part should be -2.0 - (-1.0) = -1.0");
        assertEquals(-2.0, result.getIm(), DELTA, "Imaginary part should be -3.0 - (-1.0) = -2.0");

        // Test case 3: Subtract zero
        a = new Complex(5.0, 6.0);
        b = new Complex(0.0, 0.0);
        result = a.minus(b);
        assertEquals(5.0, result.getRe(), DELTA, "Real part should remain 5.0 when subtracting zero");
        assertEquals(6.0, result.getIm(), DELTA, "Imaginary part should remain 6.0 when subtracting zero");

        // Test case 4: Subtract from zero
        a = new Complex(0.0, 0.0);
        b = new Complex(2.0, 3.0);
        result = a.minus(b);
        assertEquals(-2.0, result.getRe(), DELTA, "Real part should be 0.0 - 2.0 = -2.0");
        assertEquals(-3.0, result.getIm(), DELTA, "Imaginary part should be 0.0 - 3.0 = -3.0");
    }

    @Test
    void testConjugate() {
        // Test case 1: Conjugate of a complex number with positive imaginary part
        Complex a = new Complex(3.0, 4.0);
        Complex result = a.conjugate();
        assertEquals(3.0, result.getRe(), DELTA, "Real part should remain 3.0");
        assertEquals(-4.0, result.getIm(), DELTA, "Imaginary part should be negated to -4.0");
        assertNotSame(a, result, "conjugate() should return a new object");

        // Test case 2: Conjugate of a complex number with negative imaginary part
        a = new Complex(2.0, -5.0);
        result = a.conjugate();
        assertEquals(2.0, result.getRe(), DELTA, "Real part should remain 2.0");
        assertEquals(5.0, result.getIm(), DELTA, "Imaginary part should be negated to 5.0");

        // Test case 3: Conjugate of a complex number with zero imaginary part
        a = new Complex(7.0, 0.0);
        result = a.conjugate();
        assertEquals(7.0, result.getRe(), DELTA, "Real part should remain 7.0");
        assertEquals(0.0, result.getIm(), DELTA, "Imaginary part should remain 0.0");

        // Test case 4: Conjugate of a purely imaginary number
        a = new Complex(0.0, 6.0);
        result = a.conjugate();
        assertEquals(0.0, result.getRe(), DELTA, "Real part should remain 0.0");
        assertEquals(-6.0, result.getIm(), DELTA, "Imaginary part should be negated to -6.0");
    }
}