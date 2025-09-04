package demo.parallel;

import org.junit.Test;

public class ComplexTest {
    @Test
    public void testMinus() {
        Complex c1 = new Complex(5, 7);
        Complex c2 = new Complex(2, 3);

        Complex result = new Complex(c1.getRe(), c1.getIm()).minus(c2);
        System.out.printf("minus: (%f + %fi) - (%f + %fi) = (%f + %fi)%n", c1.getRe(), c1.getIm(), c2.getRe(), c2.getIm(), result.getRe(), result.getIm());

        assert Math.abs(result.getRe() - 3) < 1e-10 : "Real part incorrect";
        assert Math.abs(result.getIm() - 4) < 1e-10 : "Imaginary part incorrect";

        System.out.println("testMinus passed");
    }

    @Test
    public void testDividedBy() {
        Complex c1 = new Complex(4, 3);
        Complex c2 = new Complex(1, -2);

        Complex result = new Complex(c1.getRe(), c1.getIm()).dividedBy(c2);
        // Expected: (4 + 3i) / (1 - 2i) = (-0.4 + 2.2i)
        System.out.printf("dividedBy: (%f + %fi) / (%f + %fi) = (%f + %fi)%n", c1.getRe(), c1.getIm(), c2.getRe(), c2.getIm(), result.getRe(), result.getIm());

        assert Math.abs(result.getRe() + 0.4) < 1e-10 : "Real part incorrect";
        assert Math.abs(result.getIm() - 2.2) < 1e-10 : "Imaginary part incorrect";

        System.out.println("testDividedBy passed");
    }
}
