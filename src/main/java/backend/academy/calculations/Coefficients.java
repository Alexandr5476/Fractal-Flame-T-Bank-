package backend.academy.calculations;

import backend.academy.primitives.functions.PointFunction;
import backend.academy.primitives.geometry.Point;
import static backend.academy.Values.BIUNIT_INTERVAL;
import static backend.academy.Values.FREE_TERMS_RANGE;
import static backend.academy.Values.RANDOM;

/**
 * Коэффициенты линейного сжимающего отображения из R&sup2; в R&sup2;.
 *
 * @param a элемент 1-го столбца, 1-й строки матрицы
 * @param b элемент 2-го столбца, 1-й строки матрицы
 * @param c сдвиг координаты x
 * @param d элемент 1-го столбца, 2-й строки матрицы
 * @param e элемент 2-го столбца, 2-й строки матрицы
 * @param f сдвиг координаты y
 */
public record Coefficients(double a, double b, double c, double d, double e, double f) {

    /**
     * <p>Создаёт случайный объект класса {@link Coefficients}. То есть генерирует
     * 6 случайных коэффициентов из таких промежутков, чтобы соответсвующее линейное
     * отображение было сжимающим</p>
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

        return new Coefficients(a, b, FREE_TERMS_RANGE.getRandom(),
            RANDOM.nextDouble((tmp4 - tmp3) / tmp1, (tmp4 + tmp3) / tmp1), e, FREE_TERMS_RANGE.getRandom());
    }

    /// Возвращает само аффинное отображение
    public PointFunction affine() {
        return point -> new Point(a * point.x() + b * point.y() + c, d * point.x() + e * point.y() + f);
    }
}
