import demo.parallel.Complex;
import org.junit.Test;
import static org.junit.Assert.*;

public class ComplexTest {

    @Test
    public void testDivisionNormalCase() {
        Complex a = new Complex(6, 3);
        Complex b = new Complex(2, 1);
        Complex result = a.div(b);
        Complex expected = new Complex(3, 0);
        assertEquals("Division result should be (3 + 0i)", result.toString(), expected.toString());
    }

    @Test
    public void testDivisionByRealNumber() {
        Complex a = new Complex(8, 4);
        Complex b = new Complex(2, 0);
        Complex result = a.div(b);

        Complex expected = new Complex(4, 2);
        assertEquals("Division result should be (4 + 2i)", result.toString(), expected.toString());
    }

    @Test(expected = ArithmeticException.class)
    public void testDivisionByZero() {
        Complex a = new Complex(1, 1);
        Complex b = new Complex(0, 0);
        a.div(b);
    }
}