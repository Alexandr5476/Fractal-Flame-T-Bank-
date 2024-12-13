package backend.academy.calculations;

import backend.academy.Values;
import backend.academy.primitives.geometry.Point;
import static backend.academy.Values.RANDOM;
import static backend.academy.Values.VARIATIONS;

public class Transformation {
    AffineTransformation[] affine;
    double[][] variationalCoefficients;

    public Transformation(AffineTransformation[] affine) {
        this.affine = affine;
        variationalCoefficients = new double[affine.length][VARIATIONS.length];

        for (int i = 0; i < affine.length; ++i) {
            for (int j = 0; j < VARIATIONS.length; ++j) {
                variationalCoefficients[i][j] = RANDOM.nextDouble();
            }
        }
    }


    /**
     * <p>Применяет трансформацию к точке. То есть суммирует по всем нелинейным отображениям из {@link Values#VARIATIONS}
     * значения композиции взвешенного аффинного отображения и нелинейного отображения на переданной точке, умноженные
     * на случайные коэффициенты от 0 до 1 (из {@link #variationalCoefficients}).</p>
     *
     * @param point точка, к которой нужно применить трансформацию
     * @return новую точку &mdash; вычисленное значение
     */
    public Point apply(Point point) {
        int indexAff = RANDOM.nextInt(affine.length);

        Point result = new Point(0, 0);
        for (int indexVar = 0; indexVar < VARIATIONS.length; ++indexVar) {
            result.add(((VARIATIONS[indexVar].apply(affine[indexAff].applyWeightly(point)))).multiplication(
                variationalCoefficients[indexAff][indexVar]));
        }

            /*Point tmp = affine[indexAff].applyWeightly(result);
            result = VARIATIONS[indexVar].apply(result.add(tmp));
            result = result.multiplication(variationalCoefficients[indexAff][indexVar]);*/

        return result;
    }
}
