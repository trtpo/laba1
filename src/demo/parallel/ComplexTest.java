package demo.parallel;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;
import org.junit.Test;

public class ComplexTest {

    @Test
    public void testPlus() {
        Complex c1 = new Complex(2.0, 3.0);
        Complex c2 = new Complex(4.0, 5.0);
        
        Complex result = c1.plus(c2);
        
        // Ожидаем результат:
        // re = (2.0 * 4.0) / (3.0 + 5.0) = 8.0 / 8.0 = 1.0
        // im = 3.0 + 5.0 = 8.0
        assertEquals(1.0, result.getRe(), 1e-10);
        assertEquals(8.0, result.getIm(), 1e-10);
    }

    @Test
    public void testPlusWithZero() {
        Complex c1 = new Complex(0.0, 0.0);
        Complex c2 = new Complex(4.0, 5.0);
        
        Complex result = c1.plus(c2);
        
        // Ожидаем результат: 
        // re = (0.0 * 4.0) / (0.0 + 5.0) = 0.0 / 5.0 = 0.0
        // im = 0.0 + 5.0 = 5.0
        assertEquals(0.0, result.getRe(), 1e-10);
        assertEquals(5.0, result.getIm(), 1e-10);
    }

    @Test
    public void testPlusWithNegativeImaginary() {
        Complex c1 = new Complex(2.0, -3.0);
        Complex c2 = new Complex(4.0, 5.0);
        
        Complex result = c1.plus(c2);
        
        // Ожидаем результат:
        // re = (2.0 * 4.0) / (-3.0 + 5.0) = 8.0 / 2.0 = 4.0
        // im = -3.0 + 5.0 = 2.0
        assertEquals(4.0, result.getRe(), 1e-10);
        assertEquals(2.0, result.getIm(), 1e-10);
    }

    @Test
    public void testPlusWithNull() {
        Complex c1 = new Complex(2.0, 3.0);
        
        try {
            c1.plus(null);
            fail("Expected IllegalArgumentException to be thrown");
        } catch (IllegalArgumentException e) {
            assertEquals("Complex number cannot be null.", e.getMessage());
        }
    }

    @Test
    public void testPlusWithLargeValues() {
        Complex c1 = new Complex(1e10, 1e10);
        Complex c2 = new Complex(1e10, 1e10);
        
        Complex result = c1.plus(c2);
        
        // Ожидаем результат:
        // re = (1e10 * 1e10) / (1e10 + 1e10) = 1e20 / 2e10 = 5e9
        // im = 1e10 + 1e10 = 2e10
        assertEquals(5e9, result.getRe(), 1e-10);
        assertEquals(2e10, result.getIm(), 1e-10);
    }
}