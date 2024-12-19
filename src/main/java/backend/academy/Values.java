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

    static public final int ADMISSIBLE_REGION_SIDE_SCALE = 2;
    static public final Interval BIUNIT_INTERVAL = new Interval(-1, 1);
    static public final int PRE_START_ITERATIONS_QUANTITY = 20;
    static public final int TRANSFORMATION_QUANTITY = 15;
    static public final int ITERATIONS_QUANTITY = 4_000_000;
    static public final int IMAGE_WIDTH = 3840;
    static public final int IMAGE_HEIGHT = 2160;


    static public final int BACKGROUND_COLOR = Color.BLACK.getRGB();
    static private final int MAX_RGB = 256;
    static public final Supplier<Color> RANDOM_COLOR =
        () -> new Color(RANDOM.nextInt(MAX_RGB), RANDOM.nextInt(MAX_RGB), RANDOM.nextInt(MAX_RGB));
    static public final double GAMMA = 1.9;
    static public final int SYMMETRY = 4;

    static public final double ACCURACY = 1e-5;

    static public final Interval FREE_TERMS_RANGE = new Interval(-2, 2);

    static private final Function<Point, Double> R2 = point -> point.x() * point.x() + point.y() * point.y();
    static private final Function<Point, Double> R = point -> Math.sqrt(R2.apply(point));
    static private final Function<Point, Double> T = point -> Math.atan(point.x() / point.y());
    // Список нелинейных отображений
    static public final PointFunction[] VARIATIONS = {
        // 0. Sinusoidal (синусоидальное), №1
        point -> new Point(Math.sin(point.x()), Math.sin(point.y())),

        // 1. Spherical (сферическое), №2
        point -> {
            double r2 = R2.apply(point);
            return new Point(point.x() / r2, point.y() / r2);
        },

        // 2. Horseshoe (подкова), №4
        point -> {
            double x2 = point.x() * point.x();
            double y2 = point.y() * point.y();
            double r = Math.sqrt(x2 + y2);
            return new Point((x2 - y2) / r, (2 * point.x() * point.y()) / r);
        },

        // 3. Heart (сердце), №7
        point -> {
            double r = R.apply(point);
            double tr = T.apply(point) * r;
            return new Point(r * Math.sin(tr), -r * Math.cos(tr));
        },

        // 4. Fisheye (рыбий глаз), №16
        point -> {
            double tmp = 2. / (R.apply(point) + 1);
            return new Point(point.y() * tmp, point.x() * tmp);
        }
    };
}
