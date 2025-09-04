package demo.parallel;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class ComplexTest {

    private Complex a;
    private Complex b;

    @Before
    public void setUp() {
        a = new Complex(3.0, 4.0);
        b = new Complex(1.0, 2.0);
    }

    @Test
    public void testPlus() {
        Complex result = a.plus(b);
        assertEquals(4.0, result.re, 0.001);
        assertEquals(6.0, result.im, 0.001);
    }

    @Test
    public void testMinus() {
        Complex result = a.minus(b);
        assertEquals(2.0, result.re, 0.001);
        assertEquals(2.0, result.im, 0.001);
    }

    @Test
    public void testTimes() {
        Complex result = a.times(b);
        assertEquals(-5.0, result.re, 0.001);
        assertEquals(10.0, result.im, 0.001);
    }

    @Test
    public void testDivide() {
        Complex c = new Complex(4.0, 6.0);
        Complex d = new Complex(2.0, 2.0);
        Complex result = c.divide(d);
        assertEquals(2.5, result.re, 0.001);
        assertEquals(0.5, result.im, 0.001);
    }

    @Test
    public void testDivideByZero() {
        Complex zero = new Complex(0.0, 0.0);
        Complex result = a.divide(zero);
        assertTrue(Double.isNaN(result.re) || Double.isNaN(result.im));
    }

    @Test
    public void testPowerZero() {
        Complex result = a.power(0);
        assertEquals(1.0, result.re, 0.001);
        assertEquals(0.0, result.im, 0.001);
    }

    @Test
    public void testPowerOne() {
        Complex result = a.power(1);
        assertEquals(3.0, result.re, 0.001);
        assertEquals(4.0, result.im, 0.001);
    }

    @Test
    public void testPowerTwo() {
        Complex result = a.power(2);
        assertEquals(-7.0, result.re, 0.001);
        assertEquals(24.0, result.im, 0.001);
    }
}