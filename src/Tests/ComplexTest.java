package Tests;

import org.junit.Test;
import static org.junit.Assert.*;
import demo.parallel.Complex;

public class ComplexTest {
    
    @Test
    public void testConstructor() {
        Complex a = new Complex(3, 5);
        // Для тестирования создадим временный Complex и проверим через операции
        Complex temp = new Complex(3, 5);
        temp.times(new Complex(1, 0)); // Умножение на 1 не должно изменить число
        assertEquals(3.0, temp.re, 1e-10);
        assertEquals(5.0, temp.im, 1e-10);
    }
    
    @Test
    public void testPlus() {
        Complex a = new Complex(1, 2);
        Complex b = new Complex(2, 2);
        a.plus(b);
        assertEquals(3.0, a.re, 1e-10);
        assertEquals(4.0, a.im, 1e-10);
    }
    
    @Test
    public void testMinus() {
        Complex a = new Complex(3, 9);
        Complex b = new Complex(7, 2);
        a.minus(b);
        assertEquals(-4.0, a.re, 1e-10);
        assertEquals(7.0, a.im, 1e-10);
    }
    
    @Test
    public void testTimes() {
        Complex a = new Complex(1, 2);
        Complex b = new Complex(2, 2);
        a.times(b);
        assertEquals(-2.0, a.re, 1e-10);  // (1+2i)*(2+2i) = -2 + 6i
        assertEquals(6.0, a.im, 1e-10);
    }
    
    @Test
    public void testDivide() {
        Complex a = new Complex(3, 4);
        Complex b = new Complex(3, 4);
        a.divide(b);
        assertEquals(1.0, a.re, 1e-10);  // (3+4i)/(3+4i) = 1
        assertEquals(0.0, a.im, 1e-10);
    }
    
    @Test
    public void testDivideByZero() {
        Complex a = new Complex(1, 1);
        Complex b = new Complex(0, 0);
        a.divide(b);
        // Результат деления на 0 может быть специальным значением
        // Проверяем что метод не падает
        assertNotNull(a);
    }
    
    @Test
    public void testLengthSQ() {
        Complex a = new Complex(3, 4);
        assertEquals(25.0, a.lengthSQ(), 1e-10);
    }
    
    @Test
    public void testPower() {
        Complex a = new Complex(1, 1);
        a.power(2);
        assertEquals(0.0, a.re, 1e-10);  // (1+i)^2 = 2i
        assertEquals(2.0, a.im, 1e-10);
        
        Complex b = new Complex(2, 0);
        b.power(0);
        assertEquals(1.0, b.re, 1e-10);  // любое число в степени 0 = 1
        assertEquals(0.0, b.im, 1e-10);
    }
    
    @Test
    public void testSin() {
        Complex a = new Complex(0, 0);
        Complex result = a.sin();
        assertEquals(0.0, result.re, 1e-10);  // sin(0) = 0
        assertEquals(0.0, result.im, 1e-10);
        
        Complex b = new Complex(Math.PI/2, 0);
        result = b.sin();
        assertEquals(1.0, result.re, 1e-10); // sin(π/2) = 1
        assertEquals(0.0, result.im, 1e-10);
    }
    
    @Test
    public void testCos() {
        Complex a = new Complex(0, 0);
        Complex result = a.cos();
        assertEquals(1.0, result.re, 1e-10);  // cos(0) = 1
        assertEquals(0.0, result.im, 1e-10);
        
        Complex b = new Complex(Math.PI, 0);
        result = b.cos();
        assertEquals(-1.0, result.re, 1e-10); // cos(π) = -1
        assertEquals(0.0, result.im, 1e-10);
    }
    
    @Test
    public void testComplexOperationsChain() {
        // Тестируем цепочку операций: (1+2i) + (3+4i) * (5+6i)
        Complex a = new Complex(1, 2);
        Complex b = new Complex(3, 4);
        Complex c = new Complex(5, 6);
        
        b.times(c);  // (3+4i)*(5+6i) = -9 + 38i
        a.plus(b);   // (1+2i) + (-9+38i) = -8 + 40i
        
        assertEquals(-8.0, a.re, 1e-10);
        assertEquals(40.0, a.im, 1e-10);
    }
}