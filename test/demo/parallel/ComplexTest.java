package demo.parallel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ComplexTest {

    private Complex a;
    private Complex b;

    @BeforeEach
    void setUp() {
        a = new Complex(5.0, 3.0); // 5 + 3i
        b = new Complex(2.0, 1.0); // 2 + i
    }

    @Test
    void testMinus() {
        Complex expected = new Complex(3.0, 2.0);

        a.minus(b);

        assertEquals(expected.getRe(), a.getRe(), "Real part after MINUS is incorrect");
        assertEquals(expected.getIm(), a.getIm(),  "Imaginary part after MINUS is incorrect");
    }

    @Test
    void testDivideByReal() {
        Complex expected = new Complex(2.5, 1.5);

        a.divideByReal(2.0);

        assertEquals(expected.getRe(), a.getRe(),  "Real part after DIVISION_BY_REAL is incorrect");
        assertEquals(expected.getIm(), a.getIm(),  "Imaginary part after DIVISION_BY_REAL is incorrect");
    }

    @Test
    void testDivideByReal_ZeroDivision() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> a.divideByReal(0.0),
                "Expected DIVISION_BY_REAL(0) to throw IllegalArgumentException"
        );

        assertTrue(exception.getMessage().contains("not allowed"));
    }

}