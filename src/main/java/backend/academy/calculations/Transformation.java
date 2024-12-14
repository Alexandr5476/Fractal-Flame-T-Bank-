package backend.academy.calculations;

import backend.academy.Values;
import backend.academy.primitives.functions.PointFunction;
import backend.academy.primitives.geometry.Point;
import lombok.Getter;
import java.awt.Color;
import static backend.academy.Values.RANDOM;
import static backend.academy.Values.VARIATIONS;

public class Transformation {
    private final Coefficients[] coefficients;

    public Transformation(int quantity) {
        coefficients = new Coefficients[quantity];
        for (int i = 0; i < quantity; ++i) {
            coefficients[i] = Coefficients.generateRandom();
        }
    }


    /**
     * <p>Применяет трансформацию, заданную аффинным отображением, к точке. То есть суммирует по всем нелинейным
     * отображениям из {@link Values#VARIATIONS} взвешенные значения композиции аффинного отображения и нелинейного
     * отображения на переданной точке.</p>
     *
     * @param coeff аффинное отображение и веса
     * @param point точка, к которой нужно применить трансформацию
     * @return новую точку &mdash; вычисленное значение
     */
    public Point apply(Coefficients coeff, Point point) {
        Point result = new Point(0, 0, null);
        for (int i = 0; i < VARIATIONS.length; ++i) {
            result.add(VARIATIONS[i].apply(coeff.affine().apply(point)).multiplication(coeff.weights()[i]));
        }

        return result;
    }

    /// Возвращает случайное преобразование (из определённого в конструкторе количества)
    public PointFunction getRandom() {
        return point -> apply(coefficients[RANDOM.nextInt(coefficients.length)], point);
    }
}
