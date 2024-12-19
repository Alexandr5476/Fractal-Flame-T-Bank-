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

    public Point rotate(double angle) {
        double oldX = x;
        x = (x * Math.cos(angle)) - (y * Math.sin(angle));
        y = (oldX * Math.sin(angle)) + (y * Math.cos(angle));
        return this;
    }

    public Point copy() {
        return new Point(x, y);
    }

    @Override
    public String toString() {
        return ("(" + x + ", " + y + ")");
    }
}
