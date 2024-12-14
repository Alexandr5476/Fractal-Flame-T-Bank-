package backend.academy.primitives.geometry;

import lombok.AllArgsConstructor;
import lombok.Getter;
import java.awt.Color;

@Getter
@AllArgsConstructor
public class Point {
    private double x;
    private double y;
    private Color color;

    static public Color colorMixing(Color c1, Color c2) {
        return new Color(
            (int) Math.round((c1.getRed() + c2.getRed()) / 2.),
            (int) Math.round((c1.getGreen() + c2.getGreen()) / 2.),
            (int) Math.round((c1.getBlue() + c2.getBlue()) / 2.)
        );
    }

    public Point add(Point other) {
        x += other.x;
        y += other.y;
        color = other.color;
        return this;
    }

    public Point multiplication(double scalar) {
        x *= scalar;
        y *= scalar;
        return this;
    }


}
