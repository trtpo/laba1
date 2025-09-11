
import com.laba1.Complex;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ComplexTest {
    private Complex a;
    private Complex b;
    private static final double DELTA = 1e-10; // Tolerance for floating-point comparisons

    @Before
    public void setUp() {
        a = new Complex(3.0, 4.0);
        b = new Complex(1.0, 2.0);
    }

    @Test
    public void testMinus() {
        Complex result = a.minus(b);
        assertEquals("Real part after subtraction", 2.0, result.getRe(), DELTA);
        assertEquals("Imaginary part after subtraction", 2.0, result.getIm(), DELTA);
        assertEquals("Original real part modified", 2.0, a.getRe(), DELTA);
        assertEquals("Original imaginary part modified", 2.0, a.getIm(), DELTA);
    }

    @Test
    public void testDivide() {
        Complex result = a.divide(b);
        assertEquals("Real part after division", 2.2, result.getRe(), DELTA);
        assertEquals("Imaginary part after division", -0.4, result.getIm(), DELTA);
        assertEquals("Original real part modified", 2.2, a.getRe(), DELTA);
        assertEquals("Original imaginary part modified", -0.4, a.getIm(), DELTA);
    }

    @Test
    public void testMinusWithZero() {
        Complex zero = new Complex(0.0, 0.0);
        Complex result = a.minus(zero);
        assertEquals("Real part after subtracting zero", 3.0, result.getRe(), DELTA);
        assertEquals("Imaginary part after subtracting zero", 4.0, result.getIm(), DELTA);
    }

    @Test
    public void testDivideByOnePlusZeroI() {
        Complex one = new Complex(1.0, 0.0);
        Complex result = a.divide(one);
        assertEquals("Real part after division by 1+0i", 3.0, result.getRe(), DELTA);
        assertEquals("Imaginary part after division by 1+0i", 4.0, result.getIm(), DELTA);
    }

    @Test(expected = ArithmeticException.class)
    public void testDivideByZero() {
        Complex zero = new Complex(0.0, 0.0);
        a.divide(zero);
    }
}