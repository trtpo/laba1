package demo.parallel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit тесты для класса Complex с расширенными математическими операциями
 *
 * @author Test Suite
 */
public class ComplexTest {

    private static final double EPSILON = 1e-10; // Точность для сравнения double

    private Complex z1, z2, z3, zero, one, i;

    @BeforeEach
    void setUp() {
        z1 = new Complex(3.0, 4.0);     // 3 + 4i
        z2 = new Complex(1.0, -2.0);    // 1 - 2i
        z3 = new Complex(-2.0, 1.0);    // -2 + i
        zero = new Complex(0.0, 0.0);   // 0
        one = new Complex(1.0, 0.0);    // 1
        i = new Complex(0.0, 1.0);      // i
    }

    // ===== БАЗОВЫЕ ОПЕРАЦИИ =====

    @Test
    void testConstructorAndGetters() {
        Complex z = new Complex(5.0, -3.0);
        assertEquals(5.0, z.getRe(), EPSILON);
        assertEquals(-3.0, z.getIm(), EPSILON);
    }

    @Test
    void testCopyConstructor() {
        Complex copy = new Complex(z1);
        assertEquals(z1.getRe(), copy.getRe(), EPSILON);
        assertEquals(z1.getIm(), copy.getIm(), EPSILON);
    }

    @Test
    void testPlus() {
        Complex result = z1.plus(z2); // (3+4i) + (1-2i) = (4+2i)
        assertEquals(4.0, result.getRe(), EPSILON);
        assertEquals(2.0, result.getIm(), EPSILON);

        // Проверяем immutability - исходные объекты не должны изменяться
        assertEquals(3.0, z1.getRe(), EPSILON);
        assertEquals(4.0, z1.getIm(), EPSILON);
    }

    @Test
    void testMinus() {
        Complex result = z1.minus(z2); // (3+4i) - (1-2i) = (2+6i)
        assertEquals(2.0, result.getRe(), EPSILON);
        assertEquals(6.0, result.getIm(), EPSILON);
    }

    @Test
    void testTimes() {
        Complex result = z1.times(z2); // (3+4i) * (1-2i) = 3-6i+4i-8i² = 3-2i+8 = 11-2i
        assertEquals(11.0, result.getRe(), EPSILON);
        assertEquals(-2.0, result.getIm(), EPSILON);
    }

    @Test
    void testTimesScalar() {
        Complex result = z1.times(2.0); // (3+4i) * 2 = (6+8i)
        assertEquals(6.0, result.getRe(), EPSILON);
        assertEquals(8.0, result.getIm(), EPSILON);
    }

    @Test
    void testDivide() {
        Complex result = z1.divide(z2); // (3+4i) / (1-2i)
        // (3+4i)(1+2i) / ((1-2i)(1+2i)) = (3+6i+4i+8i²) / (1+4) = (3+10i-8) / 5 = (-5+10i) / 5 = -1+2i
        assertEquals(-1.0, result.getRe(), EPSILON);
        assertEquals(2.0, result.getIm(), EPSILON);
    }

    @Test
    void testDivideByZero() {
        Complex result = z1.divide(zero);
        assertEquals(Double.MAX_VALUE, result.getRe());
        assertEquals(Double.MAX_VALUE, result.getIm());
    }

    // ===== СТЕПЕННЫЕ ФУНКЦИИ =====

    @Test
    void testPowerInteger() {
        Complex result = i.power(2); // i² = -1
        assertEquals(-1.0, result.getRe(), EPSILON);
        assertEquals(0.0, result.getIm(), EPSILON);

        Complex result2 = i.power(4); // i⁴ = 1
        assertEquals(1.0, result2.getRe(), EPSILON);
        assertEquals(0.0, result2.getIm(), EPSILON);
    }

    @Test
    void testPowerFractional() {
        Complex result = new Complex(4.0, 0.0).power(0.5); // sqrt(4) = 2
        assertEquals(2.0, result.getRe(), EPSILON);
        assertEquals(0.0, result.getIm(), EPSILON);
    }

    @Test
    void testSqrt() {
        Complex result = new Complex(4.0, 0.0).sqrt(); // sqrt(4) = 2
        assertEquals(2.0, result.getRe(), EPSILON);
        assertEquals(0.0, result.getIm(), EPSILON);

        Complex resultI = new Complex(-1.0, 0.0).sqrt(); // sqrt(-1) = i
        assertEquals(0.0, resultI.getRe(), EPSILON);
        assertEquals(1.0, resultI.getIm(), EPSILON);
    }

    // ===== ЭКСПОНЕНЦИАЛЬНЫЕ И ЛОГАРИФМИЧЕСКИЕ ФУНКЦИИ =====

    @Test
    void testExp() {
        Complex result = zero.exp(); // e^0 = 1
        assertEquals(1.0, result.getRe(), EPSILON);
        assertEquals(0.0, result.getIm(), EPSILON);

        Complex resultI = new Complex(0.0, Math.PI).exp(); // e^(iπ) = -1
        assertEquals(-1.0, resultI.getRe(), EPSILON); // <-- тут было result
        assertEquals(0.0, resultI.getIm(), EPSILON);  // <-- и тут тоже
    }


    @Test
    void testLog() {
        Complex result = one.log(); // ln(1) = 0
        assertEquals(0.0, result.getRe(), EPSILON);
        assertEquals(0.0, result.getIm(), EPSILON);

        Complex resultE = new Complex(Math.E, 0.0).log(); // ln(e) = 1
        assertEquals(1.0, resultE.getRe(), EPSILON);
        assertEquals(0.0, resultE.getIm(), EPSILON);
    }

    // ===== ТРИГОНОМЕТРИЧЕСКИЕ ФУНКЦИИ =====

    @Test
    void testSin() {
        Complex result = zero.sin(); // sin(0) = 0
        assertEquals(0.0, result.getRe(), EPSILON);
        assertEquals(0.0, result.getIm(), EPSILON);

        Complex resultPi2 = new Complex(Math.PI/2, 0.0).sin(); // sin(π/2) = 1
        assertEquals(1.0, resultPi2.getRe(), EPSILON);
        assertEquals(0.0, resultPi2.getIm(), EPSILON);
    }

    @Test
    void testCos() {
        Complex result = zero.cos(); // cos(0) = 1
        assertEquals(1.0, result.getRe(), EPSILON);
        assertEquals(0.0, result.getIm(), EPSILON);

        Complex resultPi = new Complex(Math.PI, 0.0).cos(); // cos(π) = -1
        assertEquals(-1.0, resultPi.getRe(), EPSILON);
        assertEquals(0.0, resultPi.getIm(), EPSILON);
    }

    @Test
    void testTan() {
        Complex result = zero.tan(); // tan(0) = 0
        assertEquals(0.0, result.getRe(), EPSILON);
        assertEquals(0.0, result.getIm(), EPSILON);

        Complex resultPi4 = new Complex(Math.PI/4, 0.0).tan(); // tan(π/4) = 1
        assertEquals(1.0, resultPi4.getRe(), EPSILON);
        assertEquals(0.0, resultPi4.getIm(), EPSILON);
    }

    // ===== ГИПЕРБОЛИЧЕСКИЕ ФУНКЦИИ =====

    @Test
    void testSinh() {
        Complex result = zero.sinh(); // sinh(0) = 0
        assertEquals(0.0, result.getRe(), EPSILON);
        assertEquals(0.0, result.getIm(), EPSILON);
    }

    @Test
    void testCosh() {
        Complex result = zero.cosh(); // cosh(0) = 1
        assertEquals(1.0, result.getRe(), EPSILON);
        assertEquals(0.0, result.getIm(), EPSILON);
    }

    // ===== ДРУГИЕ ОПЕРАЦИИ =====

    @Test
    void testConjugate() {
        Complex result = z1.conjugate(); // conj(3+4i) = 3-4i
        assertEquals(3.0, result.getRe(), EPSILON);
        assertEquals(-4.0, result.getIm(), EPSILON);
    }

    @Test
    void testAbs() {
        double result = z1.abs(); // |3+4i| = 5
        assertEquals(5.0, result, EPSILON);
    }

    @Test
    void testLengthSQ() {
        double result = z1.lengthSQ(); // |3+4i|² = 25
        assertEquals(25.0, result, EPSILON);
    }

    @Test
    void testArg() {
        double result = one.arg(); // arg(1) = 0
        assertEquals(0.0, result, EPSILON);

        double resultI = i.arg(); // arg(i) = π/2
        assertEquals(Math.PI/2, resultI, EPSILON);
    }

    // ===== КОМПЛЕКСНЫЕ МАТЕМАТИЧЕСКИЕ ТОЖДЕСТВА =====

    @Test
    void testEulerFormula() {
        // e^(iθ) = cos(θ) + i*sin(θ)
        double theta = Math.PI / 3; // 60 градусов
        Complex expResult = new Complex(0.0, theta).exp();
        Complex trigResult = new Complex(Math.cos(theta), Math.sin(theta));

        assertEquals(trigResult.getRe(), expResult.getRe(), EPSILON);
        assertEquals(trigResult.getIm(), expResult.getIm(), EPSILON);
    }

    @Test
    void testLogarithmProperty() {
        // ln(z1 * z2) = ln(z1) + ln(z2)
        Complex product = z1.times(z2);
        Complex logProduct = product.log();
        Complex sumLogs = z1.log().plus(z2.log());

        assertEquals(sumLogs.getRe(), logProduct.getRe(), EPSILON);
        assertEquals(sumLogs.getIm(), logProduct.getIm(), EPSILON);
    }

    @Test
    void testPowerProperty() {
        // (z^a)^b = z^(a*b)
        double a = 2.0, b = 3.0;
        Complex result1 = z1.power(a).power(b);
        Complex result2 = z1.power(a * b);

        assertEquals(result2.getRe(), result1.getRe(), EPSILON);
        assertEquals(result2.getIm(), result1.getIm(), EPSILON);
    }

    @Test
    void testTrigonometricIdentity() {
        // sin²(z) + cos²(z) = 1
        Complex sinZ = z1.sin();
        Complex cosZ = z1.cos();
        Complex identity = sinZ.times(sinZ).plus(cosZ.times(cosZ));

        assertEquals(1.0, identity.getRe(), EPSILON);
        assertEquals(0.0, identity.getIm(), EPSILON);
    }

    @Test
    void testHyperbolicIdentity() {
        // cosh²(z) - sinh²(z) = 1
        Complex coshZ = z1.cosh();
        Complex sinhZ = z1.sinh();
        Complex identity = coshZ.times(coshZ).minus(sinhZ.times(sinhZ));

        assertEquals(1.0, identity.getRe(), EPSILON);
        assertEquals(0.0, identity.getIm(), EPSILON);
    }

    // ===== ГРАНИЧНЫЕ СЛУЧАИ =====

    @Test
    void testVerySmallNumbers() {
        Complex small = new Complex(1e-15, 1e-15);
        Complex result = small.plus(small);
        assertEquals(2e-15, result.getRe(), EPSILON);
        assertEquals(2e-15, result.getIm(), EPSILON);
    }

    @Test
    void testVeryLargeNumbers() {
        Complex large = new Complex(1e10, 1e10);
        Complex result = large.times(new Complex(2.0, 0.0));
        assertEquals(2e10, result.getRe(), EPSILON);
        assertEquals(2e10, result.getIm(), EPSILON);
    }

    // ===== ТЕСТЫ ДЛЯ ФРАКТАЛЬНЫХ УРАВНЕНИЙ =====

    @Test
    void testFractalEquation_Original() {
        // Тест оригинального уравнения Мандельброта: z² + c
        Complex z = new Complex(0.5, 0.5);
        Complex c = new Complex(-0.5, 0.5);
        Complex result = z.times(z).plus(c);

        // z² = (0.5+0.5i)² = 0.25 + 0.5i + 0.25i² = 0.25 + 0.5i - 0.25 = 0.5i
        // z² + c = 0.5i + (-0.5+0.5i) = -0.5 + i
        assertEquals(-0.5, result.getRe(), EPSILON);
        assertEquals(1.0, result.getIm(), EPSILON);
    }

    @Test
    void testFractalEquation_Root() {
        // Тест корневого уравнения: sqrt(z³ + c²)
        Complex z = new Complex(1.0, 0.0);
        Complex c = new Complex(2.0, 0.0);

        Complex z_cubed = z.times(z).times(z);     // 1³ = 1
        Complex c_squared = c.times(c);             // 2² = 4
        Complex result = z_cubed.plus(c_squared).sqrt(); // sqrt(1 + 4) = sqrt(5)

        assertEquals(Math.sqrt(5), result.getRe(), EPSILON);
        assertEquals(0.0, result.getIm(), EPSILON);
    }

    @Test
    void testFractalEquation_Exponential() {
        // Тест экспоненциального уравнения: e^z + c
        Complex z = zero; // e^0 = 1
        Complex c = new Complex(2.0, 3.0);
        Complex result = z.exp().plus(c); // 1 + (2+3i) = 3+3i

        assertEquals(3.0, result.getRe(), EPSILON);
        assertEquals(3.0, result.getIm(), EPSILON);
    }

    @Test
    void testFractalEquation_Trigonometric() {
        // Тест тригонометрического уравнения: sin(z) + c
        Complex z = new Complex(Math.PI/2, 0.0); // sin(π/2) = 1
        Complex c = new Complex(1.0, 1.0);
        Complex result = z.sin().plus(c); // 1 + (1+i) = 2+i

        assertEquals(2.0, result.getRe(), EPSILON);
        assertEquals(1.0, result.getIm(), EPSILON);
    }

    // ===== PERFORMANCE TESTS =====

    @Test
    void testPerformance_ManyOperations() {
        long startTime = System.nanoTime();

        Complex z = new Complex(0.0, 0.0);
        Complex c = new Complex(0.3, 0.4);

        // Симулируем 1000 итераций фрактала
        for (int i = 0; i < 1000; i++) {
            z = z.times(z).plus(c);
        }

        long endTime = System.nanoTime();
        double duration = (endTime - startTime) / 1_000_000.0; // в миллисекундах

        // Проверяем, что операции выполняются за разумное время (< 100мс)
        assertTrue(duration < 100.0, "Operations should complete within 100ms, took: " + duration + "ms");
    }

    @Test
    void testImmutability() {
        // Проверяем, что все операции возвращают новые объекты
        Complex original = new Complex(1.0, 2.0);
        double originalRe = original.getRe();
        double originalIm = original.getIm();

        // Выполняем различные операции
        original.plus(new Complex(1.0, 1.0));
        original.times(new Complex(2.0, 0.0));
        original.exp();
        original.sin();
        original.sqrt();

        // Исходный объект должен остаться неизменным
        assertEquals(originalRe, original.getRe(), EPSILON);
        assertEquals(originalIm, original.getIm(), EPSILON);
    }
}