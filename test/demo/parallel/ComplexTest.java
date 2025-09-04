package demo.parallel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ComplexTest {

    private Complex c1;
    private Complex c2;
    private Complex zero;
    private Complex one;

    @BeforeEach
    void setUp() {
        c1 = new Complex(1.0, 2.0); // 1 + 2i
        c2 = new Complex(3.0, 4.0); // 3 + 4i
        zero = new Complex(0.0, 0.0); // 0 + 0i
        one = new Complex(1.0, 0.0); // 1 + 0i
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals(1.0, c1.getRe(), 0.0001);
        assertEquals(2.0, c1.getIm(), 0.0001);
        assertEquals(3.0, c2.getRe(), 0.0001);
        assertEquals(4.0, c2.getIm(), 0.0001);
    }

    @Test
    void testPlus() {
        // (1 + 2i) + (3 + 4i) = 4 + 6i
        c1.plus(c2);
        assertEquals(4.0, c1.getRe(), 0.0001);
        assertEquals(6.0, c1.getIm(), 0.0001);

        // (0 + 0i) + (3 + 4i) = 3 + 4i
        zero.plus(c2);
        assertEquals(3.0, zero.getRe(), 0.0001);
        assertEquals(4.0, zero.getIm(), 0.0001);
    }

    @Test
    void testTimes() {
        // (1 + 2i) * (3 + 4i) = (1*3 - 2*4) + (1*4 + 2*3)i = (3 - 8) + (4 + 6)i = -5 + 10i
        c1.times(c2);
        assertEquals(-5.0, c1.getRe(), 0.0001);
        assertEquals(10.0, c1.getIm(), 0.0001);

        // (1 + 2i) * (0 + 0i) = 0 + 0i
        c1 = new Complex(1.0, 2.0); // reset c1
        c1.times(zero);
        assertEquals(0.0, c1.getRe(), 0.0001);
        assertEquals(0.0, c1.getIm(), 0.0001);

        // c*c test (2i)*(2i) = -4
        Complex twoI = new Complex(0.0, 2.0);
        twoI.times(new Complex(0.0, 2.0));
        assertEquals(-4.0, twoI.getRe(), 0.0001);
        assertEquals(0.0, twoI.getIm(), 0.0001);
    }

    @Test
    void testLengthSQ() {
        // |1 + 2i|^2 = 1^2 + 2^2 = 1 + 4 = 5
        assertEquals(5.0, c1.lengthSQ(), 0.0001);
        // |3 + 4i|^2 = 3^2 + 4^2 = 9 + 16 = 25
        assertEquals(25.0, c2.lengthSQ(), 0.0001);
        // |0 + 0i|^2 = 0
        assertEquals(0.0, zero.lengthSQ(), 0.0001);
    }

    // --- Тесты для НОВЫХ операций ---

    @Test
    void testMinus() {
        // (1 + 2i) - (3 + 4i) = (1-3) + (2-4)i = -2 - 2i
        c1.minus(c2);
        assertEquals(-2.0, c1.getRe(), 0.0001);
        assertEquals(-2.0, c1.getIm(), 0.0001);

        // (3 + 4i) - (0 + 0i) = 3 + 4i
        c2.minus(zero);
        assertEquals(3.0, c2.getRe(), 0.0001);
        assertEquals(4.0, c2.getIm(), 0.0001);
    }

    @Test
    void testConjugate() {
        // Conjugate of (1 + 2i) is (1 - 2i)
        c1.conjugate();
        assertEquals(1.0, c1.getRe(), 0.0001);
        assertEquals(-2.0, c1.getIm(), 0.0001);

        // Conjugate of (3 + 4i) is (3 - 4i)
        c2.conjugate();
        assertEquals(3.0, c2.getRe(), 0.0001);
        assertEquals(-4.0, c2.getIm(), 0.0001);

        // Conjugate of (0 + 0i) is (0 + 0i)
        zero.conjugate();
        assertEquals(0.0, zero.getRe(), 0.0001);
        assertEquals(0.0, zero.getIm(), 0.0001);
    }

    @Test
    void testPow() {
        // (1 + 2i)^0 = 1 + 0i
        Complex testPowZero = new Complex(5.0, 5.0);
        testPowZero.pow(0);
        assertEquals(1.0, testPowZero.getRe(), 0.0001);
        assertEquals(0.0, testPowZero.getIm(), 0.0001);

        // (1 + 2i)^1 = 1 + 2i
        Complex testPowOne = new Complex(c1.getRe(), c1.getIm());
        testPowOne.pow(1);
        assertEquals(1.0, testPowOne.getRe(), 0.0001);
        assertEquals(2.0, testPowOne.getIm(), 0.0001);

        // (2i)^2 = -4 + 0i
        Complex twoI = new Complex(0.0, 2.0);
        twoI.pow(2);
        assertEquals(-4.0, twoI.getRe(), 0.0001);
        assertEquals(0.0, twoI.getIm(), 0.0001);

        // (1 + i)^2 = 1 + 2i + i^2 = 1 + 2i - 1 = 2i
        Complex onePlusI = new Complex(1.0, 1.0);
        onePlusI.pow(2);
        assertEquals(0.0, onePlusI.getRe(), 0.0001);
        assertEquals(2.0, onePlusI.getIm(), 0.0001);

        // (1 + i)^3 = (1 + i)^2 * (1 + i) = 2i * (1 + i) = 2i + 2i^2 = 2i - 2 = -2 + 2i
        Complex onePlusI_cubed = new Complex(1.0, 1.0);
        onePlusI_cubed.pow(3);
        assertEquals(-2.0, onePlusI_cubed.getRe(), 0.0001);
        assertEquals(2.0, onePlusI_cubed.getIm(), 0.0001);

        // Тестируем случай с IllegalArgumentException
        Complex negativePow = new Complex(1.0, 1.0);
        assertThrows(IllegalArgumentException.class, () -> negativePow.pow(-1));
    }
}