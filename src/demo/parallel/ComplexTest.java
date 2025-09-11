package demo.parallel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ComplexTest {

    private static final double DELTA = 1e-9; // Tolerance for double comparisons

    @Test
    void testPowerWithRealExponent() {
        // Test z^2 with z = 3 + 4i
        Complex z = new Complex(3, 4);
        Complex exponent = new Complex(2, 0);
        z.power(exponent);
        // (3 + 4i)^2 = 9 + 24i - 16 = -7 + 24i
        Assertions.assertEquals(-7, z.getRe(), DELTA);
        Assertions.assertEquals(24, z.getIm(), DELTA);
    }

    @Test
    void testPowerWithComplexExponent() {
        // Test z^i with z = i
        Complex z = new Complex(0, 1);
        Complex exponent = new Complex(0, 1);
        z.power(exponent);
        // i^i = e^(i*ln(i)) = e^(i*(ln(1) + i*pi/2)) = e^(-pi/2)
        Assertions.assertEquals(Math.exp(-Math.PI / 2), z.getRe(), DELTA);
        Assertions.assertEquals(0, z.getIm(), DELTA);
    }

    @Test
    void testPowerOfZero() {
        // Test 0^a
        Complex z = new Complex(0, 0);
        Complex exponent = new Complex(2, 3);
        z.power(exponent);
        Assertions.assertEquals(0, z.getRe(), DELTA);
        Assertions.assertEquals(0, z.getIm(), DELTA);
    }

    @Test
    void testPowerOfZeroExponent() {
        // Test z^0 = 1
        Complex z = new Complex(5, 5);
        Complex exponent = new Complex(0, 0);
        z.power(exponent);
        Assertions.assertEquals(1, z.getRe(), DELTA);
        Assertions.assertEquals(0, z.getIm(), DELTA);
    }

    @Test
    void testPowerOfOneExponent() {
        // Test z^1 = z
        Complex z = new Complex(5, 5);
        Complex exponent = new Complex(1, 0);
        z.power(exponent);
        Assertions.assertEquals(5, z.getRe(), DELTA);
        Assertions.assertEquals(5, z.getIm(), DELTA);
    }

    @Test
    void testPowerNegativeBasePositiveExponent() {
        // (-1)^2 = 1
        Complex z = new Complex(-1, 0);
        Complex exponent = new Complex(2, 0);
        z.power(exponent);
        Assertions.assertEquals(1, z.getRe(), DELTA);
        Assertions.assertEquals(0, z.getIm(), DELTA);
    }

    @Test
    void testPowerNegativeBaseNegativeExponent() {
        // (-1)^-2 = 1
        Complex z = new Complex(-1, 0);
        Complex exponent = new Complex(-2, 0);
        z.power(exponent);
        Assertions.assertEquals(1, z.getRe(), DELTA);
        Assertions.assertEquals(0, z.getIm(), DELTA);
    }
}