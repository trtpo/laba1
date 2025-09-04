/*
 * Copyright (c) 2013, 2014, Oracle and/or its affiliates. All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * are met:
 *
 *   - Redistributions of source code must retain the above copyright
 *     notice, this list of conditions and the following disclaimer.
 *
 *   - Redistributions in binary form must reproduce the above copyright
 *     notice, this list of conditions and the following disclaimer in the
 *     documentation and/or other materials provided with the distribution.
 *
 *   - Neither the name of Oracle nor the names of its
 *     contributors may be used to endorse or promote products derived
 *     from this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS
 * IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO,
 * THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR
 * PURPOSE ARE DISCLAIMED.  IN NO EVENT SHALL THE COPYRIGHT OWNER OR
 * CONTRIBUTORS BE LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL,
 * EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO,
 * PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR
 * PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF
 * LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING
 * NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 * SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package demo.parallel;


/**
 * A complex number is a number that can be expressed in the form a + b * i, where
 * a and b are real numbers and i is the imaginary unit, which satisfies the
 * equation i ^ 2 = -1. a is the real part and b is the imaginary part of the
 * complex number.
 * <p><i>
 * This source code is provided to illustrate the usage of a given feature
 * or technique and has been deliberately simplified. Additional steps
 * required for a production-quality application, such as security checks,
 * input validation and proper error handling, might not be present in
 * this sample code.</i>
 * @author Alexander Kouznetsov, Tristan Yan
 */
public class Complex {
    
    private double re;   // the real part
    private double im;   // the imaginary part

    /** 
     * create a new object with the given real and imaginary parts
     * 
     * @param real a complex number real part
     * @param imag a complex number imaginary part 
     */
    public Complex(double real, double imag) {
        re = real;
        im = imag;
    }

    /**
     * Конструктор копирования
     */
    public Complex(Complex other) {
        this.re = other.re;
        this.im = other.im;
    }

    public double getRe() { return re; }
    public double getIm() { return im; }

    /**
     * Add operation.
     * @param b summand
     * @return this Complex object whose value is (this + b)
     */
    public Complex plus(Complex b) {
        return new Complex(this.re + b.re, this.im + b.im);
    }

    public Complex minus(Complex b) {
        return new Complex(this.re - b.re, this.im - b.im);
    }

    public Complex times(Complex b) {
        double real = this.re * b.re - this.im * b.im;
        double imag = this.re * b.im + this.im * b.re;
        return new Complex(real, imag);
    }

    public Complex times(double scalar) {
        return new Complex(this.re * scalar, this.im * scalar);
    }

    public Complex divide(Complex b) {
        double denominator = b.re * b.re + b.im * b.im;
        if (denominator == 0) {
            // Обработка деления на ноль - возвращаем большое число
            return new Complex(Double.MAX_VALUE, Double.MAX_VALUE);
        }
        double real = (this.re * b.re + this.im * b.im) / denominator;
        double imag = (this.im * b.re - this.re * b.im) / denominator;
        return new Complex(real, imag);
    }

    public Complex power(double n) {
        double r = Math.sqrt(this.re * this.re + this.im * this.im);
        double theta = Math.atan2(this.im, this.re);

        double newR = Math.pow(r, n);
        double newTheta = n * theta;

        return new Complex(newR * Math.cos(newTheta), newR * Math.sin(newTheta));
    }

    public Complex sin() {
        double real = Math.sin(this.re) * Math.cosh(this.im);
        double imag = Math.cos(this.re) * Math.sinh(this.im);
        return new Complex(real, imag);
    }

    public Complex cos() {
        double real = Math.cos(this.re) * Math.cosh(this.im);
        double imag = -Math.sin(this.re) * Math.sinh(this.im);
        return new Complex(real, imag);
    }

    /**
     * Тангенс: tan(this) (возвращает новый объект)
     */
    public Complex tan() {
        Complex numerator = this.sin();
        Complex denominator = this.cos();
        return numerator.divide(denominator);
    }

    /**
     * Гиперболический синус: sinh(this) (возвращает новый объект)
     */
    public Complex sinh() {
        double real = Math.sinh(this.re) * Math.cos(this.im);
        double imag = Math.cosh(this.re) * Math.sin(this.im);
        return new Complex(real, imag);
    }

    public Complex cosh() {
        double real = Math.cosh(this.re) * Math.cos(this.im);
        double imag = Math.sinh(this.re) * Math.sin(this.im);
        return new Complex(real, imag);
    }


    public Complex exp() {
        double expRe = Math.exp(this.re);
        return new Complex(expRe * Math.cos(this.im), expRe * Math.sin(this.im));
    }

    public Complex log() {
        double r = Math.sqrt(this.re * this.re + this.im * this.im);
        double theta = Math.atan2(this.im, this.re);
        return new Complex(Math.log(r), theta);
    }

    public Complex conjugate() {
        return new Complex(this.re, -this.im);
    }

    public Complex sqrt() {
        double r = Math.sqrt(this.re * this.re + this.im * this.im);
        double theta = Math.atan2(this.im, this.re);

        double newR = Math.sqrt(r);
        double newTheta = theta / 2;

        return new Complex(newR * Math.cos(newTheta), newR * Math.sin(newTheta));
    }

    public double abs() {
        return Math.sqrt(re * re + im * im);
    }

    /**
     * Square of Complex object's length, we're using square of length to 
     * eliminate the computation of square root
     * @return square of length
    */
    public double lengthSQ() {
        return re * re + im * im;
    }

    public double arg() {
        return Math.atan2(im, re);
    }

    @Override
    public String toString() {
        return String.format("%.3f + %.3fi", re, im);
    }
}