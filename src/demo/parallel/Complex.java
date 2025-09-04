package demo.parallel;

public class Complex {

    private double re;   // the real part
    private double im;   // the imaginary part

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
    public Complex minus(Complex b) {
        re -= b.re;
        im -= b.im;
        return this;
    }


    public Complex div(Complex b) {
        double denominator = b.re * b.re + b.im * b.im;
        double newRe = (re * b.re + im * b.im) / denominator;
        double newIm = (im * b.re - re * b.im) / denominator;
        re = newRe;
        im = newIm;
        return this;
    }


    public Complex sin() {
        double sinA = Math.sin(re);
        double cosA = Math.cos(re);
        double sinhB = Math.sinh(im);
        double coshB = Math.cosh(im);
        return new Complex(sinA * coshB, cosA * sinhB);
    }


    public Complex cos() {
        double cosA = Math.cos(re);
        double sinA = Math.sin(re);
        double sinhB = Math.sinh(im);
        double coshB = Math.cosh(im);
        return new Complex(cosA * coshB, -sinA * sinhB);
    }


    public Complex exp() {
        double expA = Math.exp(re);
        return new Complex(expA * Math.cos(im), expA * Math.sin(im));
    }


    public Complex ln() {
        double modulus = Math.sqrt(re * re + im * im);
        double argument = Math.atan2(im, re);
        return new Complex(Math.log(modulus), argument);
    }


    public Complex pow(double exponent) {
        double modulus = Math.sqrt(re * re + im * im);
        double argument = Math.atan2(im, re);
        double logModulus = Math.log(modulus);
        double newModulus = Math.exp(exponent * logModulus);
        double newArgument = exponent * argument;
        return new Complex(newModulus * Math.cos(newArgument), newModulus * Math.sin(newArgument));
    }
}