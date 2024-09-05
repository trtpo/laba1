package demo.parallel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ComplexTest {

    @Test
    public void testMinus() {
        Complex c1 = new Complex(3, 4);
        Complex c2 = new Complex(1, 2);

        Complex result = c1.minus(c2);

        assertEquals(2.0, result.getReal(), 1e-10);
        assertEquals(2.0, result.getImaginary(), 1e-10);
    }
}