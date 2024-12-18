package backend.academy.primitives.geometry;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Point {
    private double x;
    private double y;

    public Point add(Point other) {
        x += other.x;
        y += other.y;
        return this;
    }

    public Point multiplication(double scalar) {
        x *= scalar;
        y *= scalar;
        return this;
    }

    @Override
    public String toString() {
        return ("(" + x + ", " + y + ")");
    }
}
