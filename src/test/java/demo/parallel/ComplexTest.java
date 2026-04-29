package test.java.demo.parallel;

import demo.parallel.Complex;

public class ComplexTest {
    @org.junit.Test
    public void testMinus() {
        Complex a = new Complex(5, 3);
        Complex b = new Complex(2, 1);
        a.minus(b);

        assert Math.abs(a.lengthSQ() - (3*3 + 2*2)) < 1e-9;
    }

    @org.junit.Test
    public void testMultiplyScalar() {
        Complex a = new Complex(2, -3);
        a.multiply(2);

        assert Math.abs(a.lengthSQ() - (4*4 + 6*6)) < 1e-9;
    }

    @org.junit.Test
    public void testTimes() {
        Complex a = new Complex(1, 1);
        Complex b = new Complex(1, -1);
        a.times(b);

        assert Math.abs(a.lengthSQ() - 4) < 1e-9;
    }
}
