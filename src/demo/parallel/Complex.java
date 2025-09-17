package demo.parallel;

/*
        * A complex number is a number that can be expressed in the form a + b * i.
 */
public class Complex {
    private double re;   // real part
    private double im;   // imaginary part

    public Complex(double real, double imag) {
        re = real;
        im = imag;
    }

    public Complex plus(Complex b) {
        re += b.re;
        im += b.im;
        return this;
    }

    public Complex times(Complex b) {
        Complex a = this;
        double real = a.re * b.re - a.im * b.im;
        double imag = a.re * b.im + a.im * b.re;
        re = real;
        im = imag;
        return this;
    }

    public double lengthSQ() {
        return re * re + im * im;
    }

    // 🔹 Новые методы

    /* Вычитание */
    public Complex minus(Complex b) {
        this.re -= b.re;
        this.im -= b.im;
        return this;
    }

    /* Деление */
    public Complex dividedBy(Complex b) {
        double den = b.re * b.re + b.im * b.im;
        if (den == 0.0) throw new ArithmeticException("Division by zero");
        double newRe = (this.re * b.re + this.im * b.im) / den;
        double newIm = (this.im * b.re - this.re * b.im) / den;
        this.re = newRe;
        this.im = newIm;
        return this;
    }

    /* Сопряжение */
    public Complex conjugate() {
        this.im = -this.im;
        return this;
    }

    /* Умножение на число */
    public Complex scale(double k) {
        this.re *= k;
        this.im *= k;
        return this;
    }

    /* Копия объекта (нужно, чтобы не портить исходный объект при операциях) */
    public Complex copy() {
        return new Complex(this.re, this.im);
    }
}