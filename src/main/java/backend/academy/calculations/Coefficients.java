package backend.academy.calculations;

import backend.academy.primitives.functions.PointFunction;
import backend.academy.primitives.geometry.Point;
import java.awt.Color;
import static backend.academy.Values.BIUNIT_INTERVAL;
import static backend.academy.Values.FREE_TERMS_RANGE;
import static backend.academy.Values.RANDOM;
import static backend.academy.Values.RANDOM_COLOR;
import static backend.academy.Values.VARIATIONS;

public record Coefficients(double a, double b, double c, double d, double e, double f, Color color, double[] weights) {

    /**
     * <p>Создаёт случайный объект класса {@link Coefficients}. То есть генерирует
     * 6 случайных коэффициентов из таких промежутков, чтобы соответсвующее линейное
     * отображение было сжимающим, и веса &mdash; случайные число от 0 до 1.</p>
     *
     * @return Объект класса {@link Coefficients} со случайными параметрами
     */
    static public Coefficients generateRandom() {
        double b = BIUNIT_INTERVAL.getRandom();
        double tmp1 = 1 - (b * b);
        double tmp2 = Math.sqrt(tmp1);
        double a = RANDOM.nextDouble(-tmp2, tmp2);
        double e = RANDOM.nextDouble(-tmp2, tmp2);
        double tmp3 = Math.sqrt(((a * a) + (b * b) - 1) * ((e * e) + (b * b) - 1));
        double tmp4 = -(a * b * e);

        double[] weights = new double[VARIATIONS.length];
        for (int i = 0; i < VARIATIONS.length; ++i) {
            weights[i] = RANDOM.nextDouble();
        }

        return new Coefficients(a, b, FREE_TERMS_RANGE.getRandom(),
            RANDOM.nextDouble((tmp4 - tmp3) / tmp1, (tmp4 + tmp3) / tmp1), e, FREE_TERMS_RANGE.getRandom(),
            RANDOM_COLOR.get(), weights);
    }

    /// Возвращает аффинное отображение
    public PointFunction affine() {
        return point -> new Point(a * point.x() + b * point.y() + c, d * point.x() + e * point.y() + f,
            Point.colorMixing(point.color(), color));
    }
}
