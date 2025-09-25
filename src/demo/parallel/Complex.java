package demo.parallel;

public class Complex {

    public double re;   // the real part
    public double im;   // the imaginary part

    /**
     * Create a new object with the given real and imaginary parts
     *
     * @param real a complex number real part
     * @param imag a complex number imaginary part
     */
    public Complex(double real, double imag) {
        re = real;
        im = imag;
    }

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
     * @param b multiplier
     * @return this Complex object whose value is this * b
     */
    public Complex times(Complex b) {
        double real = re * b.re - im * b.im;
        double imag = re * b.im + im * b.re;
        re = real;
        im = imag;
        return this;
    }

    /**
     * Division operation.
     * @param b divisor
     * @return this Complex object whose value is this / b
     */
    public Complex divide(Complex b) {
        double denominator = b.re * b.re + b.im * b.im;
        if (denominator == 0) {
            re = 0;
            im = 0;
            return this;
        }
        double real = (re * b.re + im * b.im) / denominator;
        double imag = (im * b.re - re * b.im) / denominator;
        re = real;
        im = imag;
        return this;
    }

    /**
     * Exponentiation operation (integer power).
     * @param n the power to raise this complex number to
     * @return this Complex object whose value is this^n
     */
    public Complex pow(int n) {
        if (n == 0) {
            re = 1;
            im = 0;
            return this;
        }
        Complex result = copy();
        Complex base = copy();
        for (int i = 1; i < n; i++) {
            result.times(base);
        }
        re = result.re;
        im = result.im;
        return this;
    }

    /**
     * Sine operation.
     * @return this Complex object whose value is sin(this)
     */
    public Complex sin() {
        double real = Math.sin(re) * Math.cosh(im);
        double imag = Math.cos(re) * Math.sinh(im);
        re = real;
        im = imag;
        return this;
    }

    /**
     * Returns the square of the magnitude of this complex number.
     * @return |this|^2
     */
    public double lengthSQ() {
        return re * re + im * im;
    }

    /**
     * Creates a copy of this complex number.
     * @return a new Complex object with the same real and imaginary parts
     */
    public Complex copy() {
        return new Complex(re, im);
    }

    /**
     * Gets the real part of this complex number.
     * @return the real part
     */
    public double getRe() {
        return re;
    }

    /**
     * Gets the imaginary part of this complex number.
     * @return the imaginary part
     */
    public double getIm() {
        return im;
    }
}