package demo.parallel;

public class Complex {

    private double re;   // the real part
    private double im;   // the imaginary part

    public Complex(double real, double imag) {
        re = real;
        im = imag;
    }

    // Геттеры для тестирования
    public double getRe() { return re; }
    public double getIm() { return im; }

    /**
     * Add operation.
     * @param b summand
     * @return this Complex object whose value is (this + b)
     */
    public Complex plus(Complex b) {
        re += b.re;
        im += b.im;
        return this;
    }

    /**
     * Multiply operation.
     * @param  b multiplier
     * @return this Complex object whose value is this * b
     */
    public Complex times(Complex b) {
        Complex a = this;
        double real = a.re * b.re - a.im * b.im;
        double imag = a.re * b.im + a.im * b.re;
        re = real;
        im = imag;
        return this;
    }

    /**
     * Subtract operation.
     * @param b subtrahend
     * @return this Complex object whose value is (this - b)
     */
    public Complex minus(Complex b) {
        re -= b.re;
        im -= b.im;
        return this;
    }

    /**
     * Divide operation.
     * @param b divisor
     * @return this Complex object whose value is (this / b)
     */
    public Complex divide(Complex b) {
        double denominator = b.re * b.re + b.im * b.im;
        double newRe = (re * b.re + im * b.im) / denominator;
        double newIm = (im * b.re - re * b.im) / denominator;
        re = newRe;
        im = newIm;
        return this;
    }

    /**
     * Power operation.
     * @param n exponent
     * @return new Complex object whose value is this ^ n
     */
    public Complex power(int n) {
        Complex result = new Complex(1, 0);
        Complex base = new Complex(re, im);

        for (int i = 0; i < n; i++) {
            result = result.times(base);
        }
        return result;
    }

    /**
     * Create a copy of this complex number.
     * @return new Complex object with the same values
     */
    public Complex copy() {
        return new Complex(re, im);
    }

    /**
     * Square of Complex object's length.
     * @return square of length
     */
    public double lengthSQ() {
        return re * re + im * im;
    }
}