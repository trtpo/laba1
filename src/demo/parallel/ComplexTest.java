package demo.parallel;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit-тесты для новых операций класса Complex.
 */
public class ComplexTest {

    @Test
    public void testMinus() {
        Complex a = new Complex(3, 4);
        Complex b = new Complex(1, -2);
        a.minus(b); // (3+4i) - (1-2i) = (2+6i)
        assertEquals(2.0, getRe(a), 1e-9);
        assertEquals(6.0, getIm(a), 1e-9);
    }

    @Test
    public void testDividedBy() {
        Complex a = new Complex(3, 2);
        Complex b = new Complex(1, -1);
        a.dividedBy(b); // (3+2i) / (1-1i) = 0.5 + 2.5i
        assertEquals(0.5, getRe(a), 1e-9);
        assertEquals(2.5, getIm(a), 1e-9);
    }

    @Test(expected = ArithmeticException.class)
    public void testDividedByZero() {
        new Complex(1, 1).dividedBy(new Complex(0, 0));
    }

    @Test
    public void testConjugate() {
        Complex a = new Complex(3, -2);
        a.conjugate(); // → (3+2i)
        assertEquals(3.0, getRe(a), 1e-9);
        assertEquals(2.0, getIm(a), 1e-9);
    }

    @Test
    public void testScaleAndCopy() {
        Complex a = new Complex(2, -3);
        Complex b = a.copy().scale(2.5); // b = (5, -7.5), a не изменился
        assertEquals(2.0, getRe(a), 1e-9);
        assertEquals(-3.0, getIm(a), 1e-9);
        assertEquals(5.0, getRe(b), 1e-9);
        assertEquals(-7.5, getIm(b), 1e-9);
    }

    // 🔹 Вспомогательные методы (так как поля Complex приватные)
    private static double getRe(Complex z) {
        try {
            var f = Complex.class.getDeclaredField("re");
            f.setAccessible(true);
            return f.getDouble(z);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static double getIm(Complex z) {
        try {
            var f = Complex.class.getDeclaredField("im");
            f.setAccessible(true);
            return f.getDouble(z);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}