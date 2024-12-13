package backend.academy.primitives.functions;

import backend.academy.primitives.geometry.Point;
import java.util.function.Function;

@FunctionalInterface
public interface PointFunction extends Function<Point, Point> {
}
