package test.demo.parallel;

import demo.parallel.Complex;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ComplexTest {
    private Complex a;
    private Complex b;

    @BeforeEach
    void setUp() {
        a = new Complex(4.0, 2.0);
        b = new Complex(2.0, 1.0);
    }

    @Test
    void testMinus() {
        Complex result = a.minus(b);
        assertEquals(2.0, result.getRe(), 1e-10, "Real part should be 2.0");
        assertEquals(1.0, result.getIm(), 1e-10, "Imaginary part should be 1.0");
    }

}