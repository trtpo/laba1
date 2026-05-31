package demo.parallel;

public class ComplexTest {

    private static final double EPS = 0.000001;

    public static void main(String[] args) {
        testPlus();
        testMinus();
        testTimes();
        testScale();
        testConjugate();
        testCopy();
        testLengthSQ();
        System.out.println("All Complex tests passed");
    }

    private static void testPlus() {
        Complex result = new Complex(2, 3).plus(new Complex(4, -1));

        assertComplexEquals(6, 2, result, "plus");
    }

    private static void testMinus() {
        Complex result = new Complex(2, 3).minus(new Complex(4, -1));

        assertComplexEquals(-2, 4, result, "minus");
    }

    private static void testTimes() {
        Complex result = new Complex(2, 3).times(new Complex(4, -1));

        assertComplexEquals(11, 10, result, "times");
    }

    private static void testScale() {
        Complex result = new Complex(2, -3).scale(2.5);

        assertComplexEquals(5, -7.5, result, "scale");
    }

    private static void testConjugate() {
        Complex result = new Complex(2, -3).conjugate();

        assertComplexEquals(2, 3, result, "conjugate");
    }

    private static void testCopy() {
        Complex original = new Complex(2, 3);
        Complex copy = original.copy();

        copy.plus(new Complex(1, 1));
        assertComplexEquals(2, 3, original, "copy should not change original");
        assertComplexEquals(3, 4, copy, "copy should be independent");
    }

    private static void testLengthSQ() {
        Complex value = new Complex(3, 4);

        assertDoubleEquals(25, value.lengthSQ(), "lengthSQ");
    }

    private static void assertComplexEquals(double expectedReal, double expectedImag, Complex actual, String message) {
        assertDoubleEquals(expectedReal, actual.getReal(), message + " real part");
        assertDoubleEquals(expectedImag, actual.getImag(), message + " imaginary part");
    }

    private static void assertDoubleEquals(double expected, double actual, String message) {
        if (Math.abs(expected - actual) > EPS) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
    }
}
