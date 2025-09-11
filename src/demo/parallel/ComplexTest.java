// Указываем, в какой папке находится наш тестовый класс
package demo.parallel;

// Импортируем инструменты для тестирования из библиотеки JUnit
import org.junit.Test;
import static org.junit.Assert.*;

public class ComplexTest {

    // Аннотация @Test говорит, что этот метод является тестовым
    @Test
    public void testCube() {
        System.out.println("Тестируем метод cube()...");

        // Этап 1: Arrange (Подготовка данных)
        // Возьмем комплексное число (2 + 1i)
        Complex z = new Complex(2, 1);

        // Вычислим вручную, что должно получиться.
        // (2 + i)^3 = 8 + 12i - 6 - i = 2 + 11i
        Complex expected = new Complex(2, 11);

        // Этап 2: Act (Действие)
        // Вызываем наш метод, который хотим протестировать
        Complex result = z.cube();

        // Этап 3: Assert (Проверка)
        // Сравниваем реальный результат (result) с ожидаемым (expected)
        // 0.001 - это допустимая погрешность для чисел с плавающей точкой
        assertEquals(expected.getRe(), result.getRe(), 0.001);
        assertEquals(expected.getIm(), result.getIm(), 0.001);

        System.out.println("Тест для cube() пройден успешно!");
    }

    @Test
    public void testSin() {
        System.out.println("Тестируем метод sin()...");

        // Этап 1: Arrange (Подготовка данных)
        // Возьмем комплексное число (0 + 1i), то есть просто i
        Complex z = new Complex(0, 1);

        // Вычислим вручную по формуле sin(a + bi) = sin(a)cosh(b) + i*cos(a)sinh(b)
        // sin(i) = sin(0)cosh(1) + i*cos(0)sinh(1) = 0 + i*sinh(1)
        Complex expected = new Complex(0, Math.sinh(1));

        // Этап 2: Act (Действие)
        Complex result = z.sin();

        // Этап 3: Assert (Проверка)
        assertEquals(expected.getRe(), result.getRe(), 0.001);
        assertEquals(expected.getIm(), result.getIm(), 0.001);

        System.out.println("Тест для sin() пройден успешно!");
    }
}