package backend.academy.calculations;

import backend.academy.Values;
import backend.academy.primitives.functions.PointFunction;
import backend.academy.primitives.geometry.Point;
import java.awt.Color;
import lombok.Getter;
import static backend.academy.Values.RANDOM;
import static backend.academy.Values.RANDOM_COLOR;
import static backend.academy.Values.VARIATIONS;

public class Transformations {
    @Getter private Color lastColor;
    private final Coefficients[] coefficients;
    private final double[] weights;
    private final Color[] colors;
    private final PointFunction[] variations;

    /**
     * <p>Количество создаваемых преобразования равно количеству переданных аффинных отображений.
     * Количество цветов должно быть таким же (каждому преобразованию соответствует свой цвет).
     * Количество весов должно соответствовать количеству нелинейных отображений, которые
     * определены заранее в {@link Values#VARIATIONS}. Если какой-то вес 0 (то есть не превосходит мо модулю
     * значение {@link Values#ACCURACY}), то это нелинейное отображение не будет включено
     * при вычислении преобразований.</p>
     *
     * @param coefficients коэффициенты аффинных отображений
     * @param weights веса, с которыми нелинейные отображения будут включены в формулу при вычислении преобразований
     * @param colors цвета преобразований
     */
    public Transformations(Coefficients[] coefficients, double[] weights, Color[] colors) {
        if (coefficients.length != colors.length) {
            throw new IllegalArgumentException(
                "Given different number of colors and coefficients: " + coefficients.length + ", " + colors.length);
        }
        if (weights.length != VARIATIONS.length) {
            throw new IllegalArgumentException(
                "Not enough quantity of weights (must be " + VARIATIONS.length + ", given " + weights.length);
        }

        this.coefficients = coefficients;
        this.colors = colors;

        /* Вычисление длины новых массивов весов и трансформаций
         * (в котором не будет нулевых весов и соответствующих им трансформаций)
         */
        int len = 0;
        for (double w : weights) {
            if (Math.abs(w) > 1e-5) {
                ++len;
            }
        }

        this.variations = new PointFunction[len];
        this.weights = new double[len];
        // Заполнение этих массив
        for (int i = 0, j = 0; i < weights.length; ++i) {
            if (weights[i] > 1e-5) {
                this.weights[j] = weights[i];
                this.variations[j] = VARIATIONS[i];
                ++j;
            }
        }
    }

    /**
     * <p>Генерирует несколько случайных преобразований (со случайными коэффициентами для аффинных отображений,
     * со случайными весами, со случайными цветами, и использующий все нелинейные отображения из
     * {@link Values#VARIATIONS})</p>
     *
     * @param quantity количество преобразований, которое нужно сгенерировать
     * @return объект класса {@link Transformations} со случайными параметрами
     */
    static public Transformations generateRandom(int quantity) {
        Coefficients[] coefficients = new Coefficients[quantity];
        Color[] colors = new Color[quantity];
        double[] weights = new double[VARIATIONS.length];

        for (int i = 0; i < quantity; ++i) {
            coefficients[i] = Coefficients.generateRandom();
            colors[i] = RANDOM_COLOR.get();
        }
        for (int i = 0; i < VARIATIONS.length; ++i) {
            weights[i] = RANDOM.nextDouble();
        }

        return new Transformations(coefficients, weights, colors);
    }

    /**
     * <p>Применяет преобразование, заданное конкретным аффинным отображением, к точке. То есть суммирует по всем нелинейным
     * отображениям из {@link Values#VARIATIONS} взвешенные значения композиции аффинного отображения и нелинейного
     * отображения на переданной точке.</p>
     *
     * @param coeff коэффициенты аффинного отображения
     * @param point точка, к которой нужно применить преобразование
     * @return новую точку &mdash; вычисленное значение
     */
    public Point apply(Coefficients coeff, Point point) {
        Point result = new Point(0, 0);
        for (int i = 0; i < variations.length; ++i) {
            result.add((variations[i].apply(coeff.affine().apply(point))).multiplication(weights[i]));
        }
        return result;
    }

    /// Возвращает случайное преобразование
    public PointFunction getRandom() {
        int i = RANDOM.nextInt(coefficients.length);
        lastColor = colors[i];
        return point -> apply(coefficients[i], point);
    }
}
