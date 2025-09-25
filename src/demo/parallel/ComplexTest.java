package demo.parallel;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Юнит-тесты для проверки операций класса Complex.
 */
public class ComplexTest {

    private static final double TOLERANCE = 1e-10; // Допуск для сравнения чисел с плавающей точкой

    /**
     * Тестирование операции деления (divide).
     */
    @Test
    public void testDivide() {
        // Тест 1: (3 + 4i) / (1 + 2i) = (1 - 2i)
        Complex a = new Complex(3, 4);
        Complex b = new Complex(1, 2);
        Complex result = a.copy().divide(b);
        assertEquals("Действительная часть (3 + 4i) / (1 + 2i)", 1.0, result.getRe(), TOLERANCE);
        assertEquals("Мнимая часть (3 + 4i) / (1 + 2i)", -2.0, result.getIm(), TOLERANCE);
        // Проверка, что исходный объект 'a' не изменился
        assertEquals("Исходная действительная часть не изменилась", 3.0, a.getRe(), TOLERANCE);
        assertEquals("Исходная мнимая часть не изменилась", 4.0, a.getIm(), TOLERANCE);

        // Тест 2: Деление на ноль возвращает (0, 0)
        a = new Complex(5, 7);
        b = new Complex(0, 0);
        result = a.copy().divide(b);
        assertEquals("Действительная часть при делении на ноль", 0.0, result.getRe(), TOLERANCE);
        assertEquals("Мнимая часть при делении на ноль", 0.0, result.getIm(), TOLERANCE);

        // Тест 3: (1 + 1i) / (1 + 1i) = (1 + 0i)
        a = new Complex(1, 1);
        b = new Complex(1, 1);
        result = a.copy().divide(b);
        assertEquals("Действительная часть (1 + 1i) / (1 + 1i)", 1.0, result.getRe(), TOLERANCE);
        assertEquals("Мнимая часть (1 + 1i) / (1 + 1i)", 0.0, result.getIm(), TOLERANCE);
    }

    /**
     * Тестирование операции возведения в степень (pow).
     */
    @Test
    public void testPow() {
        // Тест 1: (2 + 3i)^2 = (-5 + 12i)
        Complex a = new Complex(2, 3);
        Complex result = a.copy().pow(2);
        assertEquals("Действительная часть (2 + 3i)^2", -5.0, result.getRe(), TOLERANCE);
        assertEquals("Мнимая часть (2 + 3i)^2", 12.0, result.getIm(), TOLERANCE);
        // Проверка, что исходный объект 'a' не изменился
        assertEquals("Исходная действительная часть не изменилась", 2.0, a.getRe(), TOLERANCE);
        assertEquals("Исходная мнимая часть не изменилась", 3.0, a.getIm(), TOLERANCE);

        // Тест 2: (1 + 1i)^0 = (1 + 0i)
        a = new Complex(1, 1);
        result = a.copy().pow(0);
        assertEquals("Действительная часть (1 + 1i)^0", 1.0, result.getRe(), TOLERANCE);
        assertEquals("Мнимая часть (1 + 1i)^0", 0.0, result.getIm(), TOLERANCE);

        // Тест 3: (0 + 1i)^3 = (0 - i)
        a = new Complex(0, 1);
        result = a.copy().pow(3);
        assertEquals("Действительная часть (0 + 1i)^3", 0.0, result.getRe(), TOLERANCE);
        assertEquals("Мнимая часть (0 + 1i)^3", -1.0, result.getIm(), TOLERANCE);
    }

    /**
     * Тестирование операции синуса (sin).
     */
    @Test
    public void testSin() {
        // Тест 1: sin(1 + 1i) ≈ (1.298457581 + 0.634963914i)
        Complex a = new Complex(1, 1);
        Complex result = a.copy().sin();
        assertEquals("Действительная часть sin(1 + 1i)", 1.298457581, result.getRe(), TOLERANCE);
        assertEquals("Мнимая часть sin(1 + 1i)", 0.634963914, result.getIm(), TOLERANCE);
        // Проверка, что исходный объект 'a' не изменился
        assertEquals("Исходная действительная часть не изменилась", 1.0, a.getRe(), TOLERANCE);
        assertEquals("Исходная мнимая часть не изменилась", 1.0, a.getIm(), TOLERANCE);

        // Тест 2: sin(0 + 0i) = (0 + 0i)
        a = new Complex(0, 0);
        result = a.copy().sin();
        assertEquals("Действительная часть sin(0 + 0i)", 0.0, result.getRe(), TOLERANCE);
        assertEquals("Мнимая часть sin(0 + 0i)", 0.0, result.getIm(), TOLERANCE);

        // Тест 3: sin(π/2 + 0i) = (1 + 0i)
        a = new Complex(Math.PI / 2, 0);
        result = a.copy().sin();
        assertEquals("Действительная часть sin(π/2 + 0i)", 1.0, result.getRe(), TOLERANCE);
        assertEquals("Мнимая часть sin(π/2 + 0i)", 0.0, result.getIm(), TOLERANCE);
    }

    /**
     * Тестирование операции вычисления квадрата модуля (lengthSQ).
     */
    @Test
    public void testLengthSQ() {
        // Тест 1: |3 + 4i|^2 = 25
        Complex a = new Complex(3, 4);
        assertEquals("Квадрат модуля 3 + 4i", 25.0, a.lengthSQ(), TOLERANCE);

        // Тест 2: |0 + 0i|^2 = 0
        a = new Complex(0, 0);
        assertEquals("Квадрат модуля 0 + 0i", 0.0, a.lengthSQ(), TOLERANCE);

        // Тест 3: |1 + 1i|^2 = 2
        a = new Complex(1, 1);
        assertEquals("Квадрат модуля 1 + 1i", 2.0, a.lengthSQ(), TOLERANCE);
    }

    /**
     * Тестирование операции копирования (copy).
     */
    @Test
    public void testCopy() {
        // Тест 1: Копирование сохраняет значения
        Complex a = new Complex(5, -7);
        Complex copy = a.copy();
        assertEquals("Действительная часть копии", 5.0, copy.getRe(), TOLERANCE);
        assertEquals("Мнимая часть копии", -7.0, copy.getIm(), TOLERANCE);
        // Проверка, что изменение копии не влияет на оригинал
        copy.plus(new Complex(1, 1));
        assertEquals("Исходная действительная часть не изменилась", 5.0, a.getRe(), TOLERANCE);
        assertEquals("Исходная мнимая часть не изменилась", -7.0, a.getIm(), TOLERANCE);
        assertEquals("Действительная часть измененной копии", 6.0, copy.getRe(), TOLERANCE);
        assertEquals("Мнимая часть измененной копии", -6.0, copy.getIm(), TOLERANCE);

        // Тест 2: Копирование нуля
        a = new Complex(0, 0);
        copy = a.copy();
        assertEquals("Действительная часть копии нуля", 0.0, copy.getRe(), TOLERANCE);
        assertEquals("Мнимая часть копии нуля", 0.0, copy.getIm(), TOLERANCE);
    }
}