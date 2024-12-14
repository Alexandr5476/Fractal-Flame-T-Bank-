package backend.academy;

import backend.academy.primitives.functions.PointFunction;
import backend.academy.primitives.geometry.Interval;
import backend.academy.primitives.geometry.Point;
import java.awt.Color;
import java.security.SecureRandom;
import java.util.function.Function;
import java.util.function.Supplier;
import lombok.experimental.UtilityClass;

@UtilityClass
public class Values {
    static public final SecureRandom RANDOM = new SecureRandom();

    static public final int ADMISSIBLE_REGION_SIDE_SCALE = 1;
    static public final Interval BIUNIT_INTERVAL = new Interval(-1, 1);
    static public final int PRE_START_ITERATIONS_QUANTITY = 20;
    static public final int TRANSFORMATION_QUANTITY = 15;
    static public final double IMAGE_SCALE = 0.5;

    static public final int BACKGROUND_COLOR = Color.BLACK.getRGB();
    static public final Supplier<Color> RANDOM_COLOR = () -> new Color(RANDOM.nextInt(255), RANDOM.nextInt(255), RANDOM.nextInt(255));

    static public final Interval FREE_TERMS_RANGE = new Interval(-2, 2);
    static private final Function<Point, Double> R = point -> point.x() * point.x() + point.y() * point.y();
    static private final Function<Point, Double> SQRT_R = point -> Math.sqrt(R.apply(point));
    static private final Function<Point, Double> T = point -> Math.atan(point.x() / point.y());
    static public final PointFunction[] VARIATIONS = {
        point -> new Point(Math.sin(point.x()), Math.sin(point.y()), point.color()), // синусоидальное

        point -> new Point(point.x(), point.y(), point.color()).multiplication(1. / R.apply(point)), // сферическое

        point -> new Point(SQRT_R.apply(point) * Math.sin(T.apply(point) * SQRT_R.apply(point)), // сердце
            -SQRT_R.apply(point) * Math.cos(T.apply(point) * SQRT_R.apply(point)), point.color()),

        point -> new Point(((point.x() - point.y()) * (point.x() + point.y())) / SQRT_R.apply(point), // подкова
            (2 * point.x() * point.y()) / SQRT_R.apply(point), point.color()),

        point -> new Point(point.y(), point.x(), point.color()).multiplication(2. / (R.apply(point) + 1)) // Рыбий глаз

        /*point -> new Point (Math.cos(T.apply(point)), Math.sin(T.apply(point))) // Power
            .multiplication(Math.pow(R.apply(point), Math.sin(T.apply(point)))),

        point -> new Point(Math.cos(Math.PI * point.y()), Math.sin(Math.PI * point.y()))
            .multiplication(Math.exp(point.x() - 1))*/
    };
}
