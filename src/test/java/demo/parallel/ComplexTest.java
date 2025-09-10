package demo.parallel;

import org.junit.Test;
import static org.junit.Assert.*;

public class ComplexTest {
    private static final double EPS = 1e-9;

    @Test
    public void testPlus() {
        Complex a = new Complex(1, 2);
        Complex b = new Complex(3, -5);
        a.plus(b);
        assertEquals(4.0, a.getRe(), EPS);
        assertEquals(-3.0, a.getIm(), EPS);
    }

    @Test
    public void testMinus() {
        Complex a = new Complex(1, 2);
        Complex b = new Complex(3, -5);
        a.minus(b);
        assertEquals(-2.0, a.getRe(), EPS);
        assertEquals(7.0, a.getIm(), EPS);
    }

    @Test
    public void testTimes() {
        Complex a = new Complex(2, 3);
        Complex b = new Complex(-1, 4);
        // (2+3i)*(-1+4i) = 2*(-1) - 3*4 + i(2*4 + 3*(-1)) = -2 - 12 + i(8 - 3) = -14 + 5i
        a.times(b);
        assertEquals(-14.0, a.getRe(), EPS);
        assertEquals(5.0, a.getIm(), EPS);
    }

    @Test
    public void testScale() {
        Complex a = new Complex(2, -3);
        a.scale(0.5);
        assertEquals(1.0, a.getRe(), EPS);
        assertEquals(-1.5, a.getIm(), EPS);
    }

    @Test
    public void testConjugate() {
        Complex a = new Complex(2.5, -7.1);
        a.conjugate();
        assertEquals(2.5, a.getRe(), EPS);
        assertEquals(7.1, a.getIm(), EPS);
    }

    @Test
    public void testDivide() {
        Complex a = new Complex(3, 2);
        Complex b = new Complex(4, -1);
        // (3+2i)/(4-1i) = ((3+2i)*(4+1i))/((4-1i)*(4+1i)) = (12+3i+8i+2i^2)/(16+1) = (10+11i)/17
        a.divide(b);
        assertEquals(10.0/17.0, a.getRe(), EPS);
        assertEquals(11.0/17.0, a.getIm(), EPS);
    }

    @Test
    public void testDivideScalar() {
        Complex a = new Complex(4, -2);
        a.divide(2);
        assertEquals(2.0, a.getRe(), EPS);
        assertEquals(-1.0, a.getIm(), EPS);
    }

    @Test
    public void testNegate() {
        Complex a = new Complex(3, -5);
        a.negate();
        assertEquals(-3.0, a.getRe(), EPS);
        assertEquals(5.0, a.getIm(), EPS);
    }

    @Test
    public void testSquare() {
        Complex a = new Complex(2, -1);
        a.square();
        // (2 - i)^2 = 3 - 4i
        assertEquals(3.0, a.getRe(), EPS);
        assertEquals(-4.0, a.getIm(), EPS);
    }

    @Test
    public void testCube() {
        Complex a = new Complex(1, 1);
        a.cube();
        // (1 + i)^3 = -2 + 2i
        assertEquals(-2.0, a.getRe(), EPS);
        assertEquals(2.0, a.getIm(), EPS);
    }

    @Test
    public void testAbsAndArg() {
        Complex a = new Complex(3, 4);
        assertEquals(5.0, a.abs(), EPS);

        Complex b = new Complex(1, Math.sqrt(3));
        assertEquals(Math.PI / 3, b.arg(), 1e-9);
    }

    @Test
    public void testSquareEqualsTimesSelf() {
        Complex a = new Complex(2, 5);
        Complex s = new Complex(a).square();
        Complex t = new Complex(a).times(new Complex(a));
        assertEquals(t.getRe(), s.getRe(), EPS);
        assertEquals(t.getIm(), s.getIm(), EPS);
    }

    @Test
    public void testCubeEqualsTimesThree() {
        Complex a = new Complex(-1.5, 0.5);
        Complex c1 = new Complex(a).cube();
        Complex c2 = new Complex(a).times(new Complex(a)).times(new Complex(a));
        assertEquals(c2.getRe(), c1.getRe(), EPS);
        assertEquals(c2.getIm(), c1.getIm(), EPS);
    }

    @Test
    public void testConjugateTwiceIsIdentity() {
        Complex a = new Complex(2.2, -3.3);
        Complex b = new Complex(a).conjugate().conjugate();
        assertEquals(a.getRe(), b.getRe(), EPS);
        assertEquals(a.getIm(), b.getIm(), EPS);
    }

    @Test
    public void testDivideScalarThenScaleBack() {
        Complex a = new Complex(-7, 14);
        Complex b = new Complex(a).divide(7).scale(7);
        assertEquals(a.getRe(), b.getRe(), EPS);
        assertEquals(a.getIm(), b.getIm(), EPS);
    }

    @Test
    public void testLengthSQEqualsAbsSquared() {
        Complex a = new Complex(0.3, -0.4);
        double lsq = a.lengthSQ();
        double abs2 = a.abs() * a.abs();
        assertEquals(abs2, lsq, EPS);
    }

    @Test
    public void testArgQuadrants() {
        assertEquals(0.0, new Complex(2, 0).arg(), EPS);
        assertEquals(Math.PI / 2, new Complex(0, 3).arg(), EPS);
        assertEquals(-Math.PI / 2, new Complex(0, -3).arg(), EPS);
        assertEquals(Math.PI, Math.abs(new Complex(-2, 0).arg()), 1e-9); // could be pi or -pi
    }
}
