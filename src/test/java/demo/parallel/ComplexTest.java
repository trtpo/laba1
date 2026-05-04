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

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ComplexTest {

    private static final double EPS = 1e-14;

    @Test
    void plusAddsRealAndImaginaryParts() {
        Complex a = new Complex(1, 2);
        a.plus(new Complex(3, 4));
        assertEquals(4, a.real(), EPS);
        assertEquals(6, a.imaginary(), EPS);
    }

    @Test
    void minusSubtractsRealAndImaginaryParts() {
        Complex a = new Complex(5, 7);
        a.minus(new Complex(2, 3));
        assertEquals(3, a.real(), EPS);
        assertEquals(4, a.imaginary(), EPS);
    }

    @Test
    void timesMultipliesTwoComplexNumbers() {
        Complex a = new Complex(1, 2);
        a.times(new Complex(3, 4));
        assertEquals(-5, a.real(), EPS);
        assertEquals(10, a.imaginary(), EPS);
    }

    @Test
    void divideDividesTwoComplexNumbers() {
        Complex a = new Complex(1, 0);
        a.divide(new Complex(0, 1));
        assertEquals(0, a.real(), EPS);
        assertEquals(-1, a.imaginary(), EPS);
    }

    @Test
    void divideByRealScalar() {
        Complex a = new Complex(6, 8);
        a.divide(new Complex(2, 0));
        assertEquals(3, a.real(), EPS);
        assertEquals(4, a.imaginary(), EPS);
    }

    @Test
    void modulusOfPythagoreanTriple() {
        Complex z = new Complex(3, 4);
        assertEquals(5, z.modulus(), EPS);
    }

    @Test
    void modulusOfZero() {
        assertEquals(0, new Complex(0, 0).modulus(), EPS);
    }

    @Test
    void modulusMatchesLengthSq() {
        Complex z = new Complex(-2.5, 6);
        double m = z.modulus();
        assertEquals(z.lengthSQ(), m * m, EPS);
    }

    @Test
    void copyConstructorCopiesComponents() {
        Complex a = new Complex(2.5, -4);
        Complex b = new Complex(a);
        assertEquals(a.real(), b.real(), EPS);
        assertEquals(a.imaginary(), b.imaginary(), EPS);
    }

    @Test
    void minusToZero() {
        Complex a = new Complex(9, -1);
        a.minus(new Complex(9, -1));
        assertEquals(0, a.real(), EPS);
        assertEquals(0, a.imaginary(), EPS);
    }

    @Test
    void divideRoundTripApproximatesOriginal() {
        Complex c = new Complex(2.2, -1.7);
        Complex d = new Complex(0.4, 1.1);
        Complex q = new Complex(c);
        q.divide(d);
        Complex check = new Complex(q);
        check.times(d);
        assertEquals(c.real(), check.real(), 1e-12);
        assertEquals(c.imaginary(), check.imaginary(), 1e-12);
    }

    @Test
    void modulusNonNegative() {
        assertTrue(new Complex(-3, -4).modulus() >= 0);
    }
}
