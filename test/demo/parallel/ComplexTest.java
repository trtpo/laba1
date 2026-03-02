package demo.parallel;

public class ComplexTest {

    private static final double EPS = 1e-9;

    public static void main(String[] args) {
        testMinus();
        testConjugate();
        testCopyCreatesIndependentInstance();
        System.out.println("All Complex tests passed.");
    }

    private static void testMinus() {
        Complex value = new Complex(3.0, 2.0);
        value.minus(new Complex(1.5, -4.0));
        assertClose("minus real part", value.getRe(), 1.5);
        assertClose("minus imaginary part", value.getIm(), 6.0);
    }

    private static void testConjugate() {
        Complex value = new Complex(-2.0, 5.0);
        value.conjugate();
        assertClose("conjugate real part", value.getRe(), -2.0);
        assertClose("conjugate imaginary part", value.getIm(), -5.0);
    }

    private static void testCopyCreatesIndependentInstance() {
        Complex original = new Complex(1.0, 1.0);
        Complex copy = original.copy();
        copy.plus(new Complex(2.0, 3.0));

        assertClose("copy real part", copy.getRe(), 3.0);
        assertClose("copy imaginary part", copy.getIm(), 4.0);
        assertClose("original real unchanged", original.getRe(), 1.0);
        assertClose("original imaginary unchanged", original.getIm(), 1.0);
    }

    private static void assertClose(String message, double actual, double expected) {
        if (Math.abs(actual - expected) > EPS) {
            throw new AssertionError(message + ": expected " + expected + ", actual " + actual);
        }
    }
}
