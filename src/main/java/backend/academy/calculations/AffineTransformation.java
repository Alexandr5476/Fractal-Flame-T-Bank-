package backend.academy.calculations;

import backend.academy.primitives.geometry.Point;
import lombok.AllArgsConstructor;
import static backend.academy.Values.BIUNIT_INTERVAL;
import static backend.academy.Values.FREE_TERMS_RANGE;
import static backend.academy.Values.RANDOM;

/// Представляет аффинное сжимающие отображение из R&sup2; в R&sup2; и вес (от 0 до 1)
@AllArgsConstructor
public class AffineTransformation {
    public record Coefficients(double a, double b, double c,
                               double d, double e, double f) {
    }

    private Coefficients coefficients;
    private double weight;

    /**
     * <p>Генерирует случайный объект класса {@link AffineTransformation}. То есть генерирует
     * 6 случайных коэффициентов из таких промежутков, чтобы аффинное отображение было сжимающим,
     * и вес &mdash; случайное число от 0 до 1.</p>
     *
     * @return Объект класса {@link AffineTransformation} со случайными параметрами
     */
    static public AffineTransformation generate() {
        double a = BIUNIT_INTERVAL.getRandom();
        double tmp1 = 1 - (a * a);
        double tmp2 = Math.sqrt(tmp1);
        double b = RANDOM.nextDouble(-tmp2, tmp2);
        double e = RANDOM.nextDouble(-tmp2, tmp2);
        double tmp3 = Math.sqrt(((a * a) + (b * b) - 1) * ((e * e) + (a * a) - 1));
        double tmp4 = -(a * b * e);

        return new AffineTransformation(
            new Coefficients(a, b, FREE_TERMS_RANGE.getRandom(),
                RANDOM.nextDouble((tmp4 - tmp3) / tmp1, (tmp4 + tmp3) / tmp1), e, FREE_TERMS_RANGE.getRandom()),
            RANDOM.nextDouble());
    }


    /**
     * <p>Генерирует несколько объектов класса {@link AffineTransformation} методом {@link #generate}</p>
     *
     * @param quantity количество объектов, которые нужно сгенерировать
     * @return массив объектов {@link AffineTransformation} со случайными параметрами
     */
    static public AffineTransformation[] generate(int quantity) {
        var result = new AffineTransformation[quantity];
        for (int i = 0; i < quantity; ++i) {
            result[i] = generate();
        }
        return result;
    }


    /**
     * <p>Применяет аффинное отображение к точке и умножает полученное значение на вес.</p>
     *
     * @param point точка, к которой нужно применить отображение
     * @return новую точку &mdash; взвешенное значение отображения в переданной точке
     */
    public Point applyWeightly(Point point) {
        return new Point(
            coefficients.a * point.x() + coefficients.b * point.y() + coefficients.c,
            coefficients.d * point.x() + coefficients.e * point.y() + coefficients.f
        ).multiplication(weight);
    }
}
