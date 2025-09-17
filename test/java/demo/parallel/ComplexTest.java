package demo.parallel;

import org.junit.Test;
import static org.junit.Assert.*;

public class ComplexTest {

    private static final double EPS = 1e-6;

    @Test
    public void testPlus() {
        Complex a = new Complex(2, 3);
        Complex b = new Complex(1, 4);
        a.plus(b);
        assertEquals(3, a.getRe(), EPS);
        assertEquals(7, a.getIm(), EPS);
    }

    @Test
    public void testTimes() {
        Complex a = new Complex(2, 3);
        Complex b = new Complex(1, 4);
        a.times(b);
        // (2+3i)*(1+4i) = -10 + 11i
        assertEquals(-10, a.getRe(), EPS);
        assertEquals(11, a.getIm(), EPS);
    }

    @Test
    public void testCube() {
        Complex a = new Complex(1, 2);
        a.cube();
        // (1+2i)^3 = -11 - 2i
        assertEquals(-11, a.getRe(), EPS);
        assertEquals(-2, a.getIm(), EPS);
    }


    @Test
    public void testLengthSQ() {
        Complex a = new Complex(3, 4);
        assertEquals(25, a.lengthSQ(), EPS);
    }
}
