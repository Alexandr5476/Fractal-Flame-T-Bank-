package backend.academy.primitives.geometry;

public record Rectangle (double left, double right, double top, double bottom) {

    public boolean contains(Point point) {
        return point.x() < right && point.x() > left
            && point.y() < top && point.y() > bottom;
    }

    public Rectangle changeSize(double scale) {
        return new Rectangle(
            left - (left * scale),
            right + (right * scale),
            top + (top * scale),
            bottom - (bottom * scale)
        );
    }

    public double width() {
        return right - left;
    }

    public double height() {
        return top - bottom;
    }

}
