import backend.academy.calculations.Coefficients;
import backend.academy.calculations.Transformations;
import backend.academy.primitives.functions.PointFunction;
import backend.academy.primitives.geometry.Point;
import java.awt.Color;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

public class TransformationsTest {

    @Test
    void transformationTest1() { // Одно преобразование
        Coefficients[] coeff = {new Coefficients(1, 2, 3, 4, 5, 6)};
        Color[] colors = {Color.BLACK};
        PointFunction[] var = {point -> new Point(point.x() * 2, point.y() * 2)};
        double[] weights = {2};

        Transformations transform = new Transformations(coeff, colors, var, weights);

        // Правильность инициализации (например, что никакой вес не определился как нулевой)
        assertArrayEquals(coeff, transform.coefficients());
        assertArrayEquals(colors, transform.colors());
        assertArrayEquals(weights, transform.weights());
        assertNull(transform.lastColor());
        assertEquals(1, transform.variations().length);
        // Проверка, что скорее всего там правильная функция
        Point p = transform.variations()[0].apply(new Point(3, 3));
        assertEquals(6, p.x(), 1e-9);
        assertEquals(6, p.y(), 1e-9);

        Point result;
        Point point = new Point(2, 3);

        result = transform.apply(0, point);
        // Результат
        assertEquals(44, result.x(), 1e-9);
        assertEquals(116, result.y(), 1e-9);
        // Цвет
        assertEquals(transform.lastColor(), Color.BLACK);
        // Точка не изменилась
        assertEquals(2, point.x(), 1e-9);
        assertEquals(3, point.y(), 1e-9);
        // Внутри transform ничего не изменилось
        assertArrayEquals(coeff, transform.coefficients());
        assertArrayEquals(colors, transform.colors());
        assertArrayEquals(weights, transform.weights());
        assertEquals(1, transform.variations().length);
        // Проверка, что скорее всего осталась та же функция
        p = transform.variations()[0].apply(new Point(4, 4));
        assertEquals(8, p.x(), 1e-9);
        assertEquals(8, p.y(), 1e-9);

        // Повторный вызов даёт такой же результат
        result = transform.apply(0, point);
        // Результат
        assertEquals(44, result.x(), 1e-9);
        assertEquals(116, result.y(), 1e-9);
        // Цвет
        assertEquals(transform.lastColor(), Color.BLACK);
        // Точка не изменилась
        assertEquals(2, point.x(), 1e-9);
        assertEquals(3, point.y(), 1e-9);
        // Внутри transform ничего не изменилось
        assertArrayEquals(coeff, transform.coefficients());
        assertArrayEquals(colors, transform.colors());
        assertArrayEquals(weights, transform.weights());
        assertEquals(1, transform.variations().length);
        // Проверка, что скорее всего осталась та же функция
        p = transform.variations()[0].apply(new Point(5, 5));
        assertEquals(10, p.x(), 1e-9);
        assertEquals(10, p.y(), 1e-9);
    }

    @Test
    void transformationTest2() { // Два преобразования
        Coefficients[] coeff = {new Coefficients(1, 2, 3, 4, 5, 6), new Coefficients(-1, -2, 3, -4, -5, 6)};
        Color[] colors = {Color.BLACK, Color.WHITE};
        PointFunction[] var = {point -> new Point(point.x() * 2, point.y() * 2),
            point -> new Point(point.x() + 3, point.y() + 3)};
        double[] weights = {2, 0.5};

        Transformations transform = new Transformations(coeff, colors, var, weights);

        // Правильность инициализации (например, что никакой вес не определился как нулевой)
        assertArrayEquals(coeff, transform.coefficients());
        assertArrayEquals(colors, transform.colors());
        assertArrayEquals(weights, transform.weights());
        assertNull(transform.lastColor());
        assertEquals(2, transform.variations().length);
        // Проверка, что скорее всего там правильные функции
        Point p = transform.variations()[0].apply(new Point(2, 2));
        assertEquals(4, p.x(), 1e-9);
        assertEquals(4, p.y(), 1e-9);
        p = transform.variations()[1].apply(new Point(2, 2));
        assertEquals(5, p.x(), 1e-9);
        assertEquals(5, p.y(), 1e-9);

        Point result;
        Point point = new Point(2, 3);

        // Первое преобразование
        result = transform.apply(0, point);
        // Результат
        assertEquals(51, result.x(), 1e-9);
        assertEquals(132, result.y(), 1e-9);
        // Цвет
        assertEquals(transform.lastColor(), Color.BLACK);
        // Точка не изменилась
        assertEquals(2, point.x(), 1e-9);
        assertEquals(3, point.y(), 1e-9);
        // Внутри transform ничего не изменилось
        assertArrayEquals(coeff, transform.coefficients());
        assertArrayEquals(colors, transform.colors());
        assertArrayEquals(weights, transform.weights());
        assertEquals(2, transform.variations().length);
        // Проверка, что скорее всего осталась те же функции
        p = transform.variations()[0].apply(new Point(3, 3));
        assertEquals(6, p.x(), 1e-9);
        assertEquals(6, p.y(), 1e-9);
        p = transform.variations()[1].apply(new Point(3, 3));
        assertEquals(6, p.x(), 1e-9);
        assertEquals(6, p.y(), 1e-9);

        // Повторный вызов даёт такой же результат
        result = transform.apply(0, point);
        // Результат
        assertEquals(51, result.x(), 1e-9);
        assertEquals(132, result.y(), 1e-9);
        // Цвет
        assertEquals(transform.lastColor(), Color.BLACK);
        // Точка не изменилась
        assertEquals(2, point.x(), 1e-9);
        assertEquals(3, point.y(), 1e-9);
        // Внутри transform ничего не изменилось
        assertArrayEquals(coeff, transform.coefficients());
        assertArrayEquals(colors, transform.colors());
        assertArrayEquals(weights, transform.weights());
        assertEquals(2, transform.variations().length);
        // Проверка, что скорее всего осталась те же функции
        p = transform.variations()[0].apply(new Point(4, 4));
        assertEquals(8, p.x(), 1e-9);
        assertEquals(8, p.y(), 1e-9);
        p = transform.variations()[1].apply(new Point(4, 4));
        assertEquals(7, p.x(), 1e-9);
        assertEquals(7, p.y(), 1e-9);

        point = new Point(-2, -3);

        // Второе преобразование
        result = transform.apply(1, point);
        // Результат
        assertEquals(51, result.x(), 1e-9);
        assertEquals(132, result.y(), 1e-9);
        // Цвет
        assertEquals(transform.lastColor(), Color.WHITE);
        // Точка не изменилась
        assertEquals(-2, point.x(), 1e-9);
        assertEquals(-3, point.y(), 1e-9);
        // Внутри transform ничего не изменилось
        assertArrayEquals(coeff, transform.coefficients());
        assertArrayEquals(colors, transform.colors());
        assertArrayEquals(weights, transform.weights());
        assertEquals(2, transform.variations().length);
        // Проверка, что скорее всего осталась те же функции
        p = transform.variations()[0].apply(new Point(5, 5));
        assertEquals(10, p.x(), 1e-9);
        assertEquals(10, p.y(), 1e-9);
        p = transform.variations()[1].apply(new Point(5, 5));
        assertEquals(8, p.x(), 1e-9);
        assertEquals(8, p.y(), 1e-9);

        // Повторный вызов даёт такой же результат
        result = transform.apply(1, point);
        // Результат
        assertEquals(51, result.x(), 1e-9);
        assertEquals(132, result.y(), 1e-9);
        // Цвет
        assertEquals(transform.lastColor(), Color.WHITE);
        // Точка не изменилась
        assertEquals(-2, point.x(), 1e-9);
        assertEquals(-3, point.y(), 1e-9);
        // Внутри transform ничего не изменилось
        assertArrayEquals(coeff, transform.coefficients());
        assertArrayEquals(colors, transform.colors());
        assertArrayEquals(weights, transform.weights());
        assertEquals(2, transform.variations().length);
        // Проверка, что скорее всего осталась те же функции
        p = transform.variations()[0].apply(new Point(6, 6));
        assertEquals(12, p.x(), 1e-9);
        assertEquals(12, p.y(), 1e-9);
        p = transform.variations()[1].apply(new Point(6, 6));
        assertEquals(9, p.x(), 1e-9);
        assertEquals(9, p.y(), 1e-9);
    }

    @Test
    void constructorError1Test() { // Неправильное количество цветов и коэффициентов
        Coefficients[] coeff = {new Coefficients(0, 0, 0, 0, 0, 0), new Coefficients(0, 0, 0, 0, 0, 0)};
        Color[] colors = {Color.BLACK, Color.BLACK, Color.BLACK};
        PointFunction[] var = {point -> point, point -> point};
        double[] weights = {1, 1};

        var e =
            assertThrowsExactly(IllegalArgumentException.class, () -> new Transformations(coeff, colors, var, weights));
        assertEquals("Given different number of colors and coefficients: 3, 2", e.getMessage());
    }

    @Test
    void constructorError2Test() { // Неправильное количество весов и нелинейных отображений
        Coefficients[] coeff = {new Coefficients(0, 0, 0, 0, 0, 0), new Coefficients(0, 0, 0, 0, 0, 0)};
        Color[] colors = {Color.BLACK, Color.BLACK};
        PointFunction[] var = {point -> point, point -> point};
        double[] weights = {1, 1, 1};

        var e =
            assertThrowsExactly(IllegalArgumentException.class, () -> new Transformations(coeff, colors, var, weights));
        assertEquals("Given different number of variations and weights: 2, 3", e.getMessage());
    }

    @Test
    void zeroWeightsTest() { // Есть нулевые веса
        Coefficients[] coeff = {new Coefficients(0, 0, 0, 0, 0, 0)};
        Color[] colors = {Color.BLACK};
        PointFunction[] var = {point -> new Point(point.x() * 2, point.y() * 3),
            point -> new Point(point.x() * 3, point.y() * 2),
            point -> new Point(point.x() * 4, point.y()),
            point -> new Point(point.x(), point.y() * 4),
            point -> new Point(point.x() * 2, point.y() * 4)};
        double[] weights = {0, 2, 0, 1, 0};

        Transformations transform = new Transformations(coeff, colors, var, weights);

        // Правильность инициализации (что нулевые веса, и соответствующие им элементы из var удалились)
        assertArrayEquals(coeff, transform.coefficients());
        assertArrayEquals(colors, transform.colors());
        double[] w = {2, 1};
        assertArrayEquals(w, transform.weights());
        assertNull(transform.lastColor());
        // Проверка, что функции остались скорее всего правильные
        assertEquals(2, transform.variations().length);
        Point p = transform.variations()[0].apply(new Point(5, 2));
        assertEquals(15, p.x(), 1e-9);
        assertEquals(4, p.y(), 1e-9);
        p = transform.variations()[1].apply(new Point(2, 2));
        assertEquals(2, p.x(), 1e-9);
        assertEquals(8, p.y(), 1e-9);
    }

    @Test
    void zeroWeightsErrorTest() { // Все веса нулевые
        Coefficients[] coeff = {new Coefficients(0, 0, 0, 0, 0, 0)};
        Color[] colors = {Color.BLACK};
        PointFunction[] var = {point -> new Point(point.x() * 2, point.y() * 3),
            point -> new Point(point.x() * 3, point.y() * 2),
            point -> new Point(point.x() * 4, point.y())};
        double[] weights = {0, 0, 0};

        var e =
            assertThrowsExactly(IllegalArgumentException.class, () -> new Transformations(coeff, colors, var, weights));
        assertEquals("All given weights are equals to 0", e.getMessage());
    }
}
