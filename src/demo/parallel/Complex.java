package demo.parallel;

public class Complex {

    private double re;   // the real part
    private double im;   // the imaginary part

    public Complex(double real, double imag) {
        re = real;
        im = imag;
    }

    // --- Существующие методы ---
    public Complex plus(Complex b) {
        re += b.re;
        im += b.im;
        return this;
    }

    public Complex times(Complex b) {
        // Чтобы избежать проблем с мутабельностью при c.times(c)
        double currentRe = this.re;
        double currentIm = this.im;
        double real = currentRe * b.re - currentIm * b.im;
        double imag = currentRe * b.im + currentIm * b.re;
        re = real;
        im = imag;
        return this;
    }

    public double lengthSQ() {
        return re * re + im * im;
    }

    // --- НОВЫЕ ОПЕРАЦИИ (ПРОВЕРЬТЕ ИХ НАЛИЧИЕ) ---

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
     * Complex conjugate.
     * @return this Complex object whose value is its conjugate
     */
    public Complex conjugate() {
        im = -im;
        return this;
    }

    /**
     * Power operation (raises this complex number to the integer power n).
     * Note: this method modifies the current object.
     * @param n the integer exponent
     * @return this Complex object whose value is this^n
     */
    public Complex pow(int n) {
        if (n < 0) {
            // Для простоты не реализуем отрицательные степени
            throw new IllegalArgumentException("Negative powers not implemented.");
        }
        if (n == 0) {
            this.re = 1.0;
            this.im = 0.0;
            return this;
        }
        if (n == 1) {
            return this; // No change
        }

        // Store original value to multiply by
        Complex originalValue = new Complex(this.re, this.im);
        // Start with 1 for successive multiplications
        this.re = 1.0;
        this.im = 0.0;

        for (int i = 0; i < n; i++) {
            this.times(originalValue); // Multiply current 'this' by originalValue
        }
        return this;
    }

    // Геттеры для доступа из тестов и других классов
    public double getRe() {
        return re;
    }

    public double getIm() {
        return im;
    }
}