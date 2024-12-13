package backend.academy.primitives.geometry;

import static backend.academy.Values.RANDOM;

public record Interval(double beg, double end) {
    public boolean contains(double point) {
        return point > beg && point < end;
    }

    public double getRandom() {
        return RANDOM.nextDouble(beg, end);
    }
}
