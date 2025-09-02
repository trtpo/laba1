package demo.parallel;

import org.junit.Test;
import static org.junit.Assert.*;

public class ComplexTest {

    @Test
    public void testPlus() {
        Complex a = new Complex(2, 3);
        Complex b = new Complex(1, 2);
        a.plus(b);

        assertEquals(3.0, a.getRe(), 0.001);
        assertEquals(5.0, a.getIm(), 0.001);
    }

    @Test
    public void testTimes() {
        Complex a = new Complex(2, 3);
        Complex b = new Complex(1, 2);
        a.times(b);

        // (2+3i)*(1+2i) = 2*1 + 2*2i + 3i*1 + 3i*2i = 2 + 4i + 3i + 6i² = 2 + 7i - 6 = -4 + 7i
        assertEquals(-4.0, a.getRe(), 0.001);
        assertEquals(7.0, a.getIm(), 0.001);
    }

    @Test
    public void testMinus() {
        Complex a = new Complex(5, 3);
        Complex b = new Complex(2, 1);
        a.minus(b);

        assertEquals(3.0, a.getRe(), 0.001);
        assertEquals(2.0, a.getIm(), 0.001);
    }

    @Test
    public void testDivide() {
        Complex a = new Complex(4, 4);
        Complex b = new Complex(2, 2);
        a.divide(b);

        assertEquals(2.0, a.getRe(), 0.001);
        assertEquals(0.0, a.getIm(), 0.001);
    }

    @Test
    public void testPower() {
        Complex a = new Complex(2, 1);
        a.power(3);

        // (2+i)^3 = 2+11i
        assertEquals(2.0, a.getRe(), 0.001);
    }

    @Test
    public void testCopy() {
        Complex original = new Complex(3, 4);
        Complex copy = original.copy();

        assertEquals(original.getRe(), copy.getRe(), 0.001);
        assertEquals(original.getIm(), copy.getIm(), 0.001);

        // Проверяем, что это разные объекты
        original.plus(new Complex(1, 1));
        assertNotEquals(original.getRe(), copy.getRe(), 0.001);
    }

    @Test
    public void testLengthSQ() {
        Complex a = new Complex(3, 4);
        double lengthSQ = a.lengthSQ();

        assertEquals(25.0, lengthSQ, 0.001);
    }
}