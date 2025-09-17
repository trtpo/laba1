package demo.parallel;

public class Complex {

    private double re;   // действительная часть
    private double im;   // мнимая часть

    public Complex(double real, double imag) {
        this.re = real;
        this.im = imag;
    }

    /** Сложение: this += b */
    public Complex plus(Complex b) {
        this.re += b.re;
        this.im += b.im;
        return this;
    }

    /** Умножение: this *= b */
    public Complex times(Complex b) {
        double real = this.re * b.re - this.im * b.im;
        double imag = this.re * b.im + this.im * b.re;
        this.re = real;
        this.im = imag;
        return this;
    }

    /** Возведение в куб: this = this^3 */
    public Complex cube() {
        double a = this.re;
        double b = this.im;
        // (a + bi)^3 = (a^3 - 3ab^2) + (3a^2b - b^3)i
        this.re = a*a*a - 3*a*b*b;
        this.im = 3*a*a*b - b*b*b;
        return this;
    }

    /** Квадрат модуля числа: |z|^2 */
    public double lengthSQ() {
        return re*re + im*im;
    }

    // Геттеры
    public double getRe() { return re; }
    public double getIm() { return im; }
}
