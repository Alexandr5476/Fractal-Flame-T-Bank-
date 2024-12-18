package backend.academy.calculations;

import backend.academy.Values;
import backend.academy.primitives.functions.PointFunction;
import backend.academy.primitives.geometry.Point;
import java.awt.Color;
import lombok.Getter;
import static backend.academy.Values.ACCURACY;
import static backend.academy.Values.RANDOM;
import static backend.academy.Values.RANDOM_COLOR;
import static backend.academy.Values.VARIATIONS;

@Getter
public class Transformations {
    private Color lastColor;
    private final Coefficients[] coefficients;
    private final double[] weights;
    private final Color[] colors;
    private final PointFunction[] variations;

    /**
     * <p>Количество создаваемых преобразования равно количеству переданных аффинных отображений.
     * Количество цветов должно быть таким же (каждому преобразованию соответствует свой цвет).
     * Количество нелинейных отображений может быть любым.
     * Количество весов должно быть таким же как количество нелинейных отображений.
     * Если какой-то вес 0 (то есть не превосходит по модулю
     * значение {@link Values#ACCURACY}), то это нелинейное отображение не будет включено в формулу
     * при вычислении преобразований.</p>
     *
     * @param coefficients коэффициенты аффинных отображений
     * @param weights      веса, с которыми нелинейные отображения будут включены в формулу при вычислении
     *                     преобразований
     * @param variations   нелинейные отображения (должны создавать новую точку и не изменять текущую)
     * @param colors       цвета преобразований
     * @throws IllegalArgumentException если переданы массивы неправильной длины, или среди аргументов есть пустой
     * массив, или все переданные веса равны нулю.
     */
    public Transformations(Coefficients[] coefficients, Color[] colors, PointFunction[] variations, double[] weights) {
        if (coefficients.length != colors.length) {
            throw new IllegalArgumentException(
                "Given different number of colors and coefficients: " + colors.length + ", " + coefficients.length);
        }
        if (weights.length != variations.length) {
            throw new IllegalArgumentException(
                "Given different number of variations and weights: " + variations.length + ", " + weights.length);
        }
        if (coefficients.length == 0) {
            throw new IllegalArgumentException("Given 0 coefficients and colors");
        }
        if (weights.length == 0) {
            throw new IllegalArgumentException("Given 0 variations and weights");
        }

        this.coefficients = coefficients;
        this.colors = colors;

        /* Вычисление длины новых массивов весов и трансформаций
         * (в котором не будет нулевых весов и соответствующих им трансформаций)
         */
        int len = 0;
        for (double w : weights) {
            if (Math.abs(w) > ACCURACY) {
                ++len;
            }
        }
        if (len == 0) {
            throw new IllegalArgumentException("All given weights are equals to 0");
        }

        this.variations = new PointFunction[len];
        this.weights = new double[len];
        // Заполнение этих массив
        for (int i = 0, j = 0; i < weights.length; ++i) {
            if (weights[i] > ACCURACY) {
                this.weights[j] = weights[i];
                this.variations[j] = variations[i];
                ++j;
            }
        }
    }

    /**
     * <p>Генерирует несколько случайных преобразований (со случайными коэффициентами для аффинных отображений,
     * со случайными весами, со случайными цветами, и использующие нелинейные отображения из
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

        double sum = 0;
        for (int i = 0; i < VARIATIONS.length; ++i) {
            weights[i] = RANDOM.nextDouble();
            sum += weights[i];
        }

        /*for (int i = 0; i < weights.length; ++i) {
            weights[i] /= sum;
        }*/

        return new Transformations(coefficients, colors, VARIATIONS, weights);
    }

    /**
     * <p>Применяет преобразование, заданное конкретным аффинным отображением, к точке. То есть суммирует по всем
     * нелинейным отображениям из {@link Values#VARIATIONS} взвешенные значения композиции аффинного отображения и
     * нелинейного отображения на переданной точке.</p>
     *
     * @param index индекс преобразования (будет применено преобразование, соответствующее аффинному
     *              отображению с этим индексом)
     * @param point точка, к которой нужно применить преобразование
     * @return новую точку &mdash; вычисленное значение
     */
    public Point apply(int index, Point point) {
        Point result = new Point(0, 0);
        Point tmp = coefficients[index].affine().apply(point);
        for (int i = 0; i < variations.length; ++i) {
            result.add((variations[i].apply(tmp)).multiplication(weights[i]));
        }
        lastColor = colors[index];
        return result;
    }

    /// Возвращает случайное преобразование
    public PointFunction getRandom() {
        int index = RANDOM.nextInt(coefficients.length);
        return point -> apply(index, point);
    }
}
