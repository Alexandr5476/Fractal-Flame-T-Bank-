import backend.academy.primitives.functions.PointFunction;
import backend.academy.primitives.geometry.Point;
import org.junit.jupiter.api.Test;
import static backend.academy.Values.VARIATIONS;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DefaultVariationsTest {

    void testPoint(PointFunction testFunction, double testX, double testY, double expectedX, double expectedY) {
        Point testPoint = new Point(testX, testY);
        Point result = testFunction.apply(testPoint);
        // Результат
        assertEquals(expectedX, result.x(), 1e-9);
        assertEquals(expectedY, result.y(), 1e-9);
        // Точка не изменилась
        assertEquals(testX, testPoint.x(), 1e-9);
        assertEquals(testY, testPoint.y(), 1e-9);
    }

    @Test
    void sinusoidalTest() {
        PointFunction test = VARIATIONS[0];

        testPoint(test, 0, 0, 0, 0);
        testPoint(test, Math.PI, Math.PI, 0, 0);
        testPoint(test, Math.PI / 2, Math.PI / 2, 1, 1);
        testPoint(test, -7.3, 6.8, -0.8504366206, 0.4941133511);
    }

    @Test
    void sphericalTest() {
        PointFunction test = VARIATIONS[1];

        testPoint(test, 1, 1, 0.5, 0.5);
        testPoint(test, -1, 2, -0.2, 0.4);
        testPoint(test, -5, -4, -5. / 41, -4. / 41);
        testPoint(test, 1. / 21, 192. / 204, 6_069. / 113_185, 119_952. / 113_185);
    }

    @Test
    void horseshoeTest() {
        PointFunction test = VARIATIONS[2];

        testPoint(test, 1, 1, 0, 1.414213562);
        testPoint(test, -2, 5, -3.899602102, -3.713906764);
        testPoint(test, -3.1, -4, -1.262688046, 4.900573323);
        testPoint(test, 2.61, -9.191, -8.128440488, -5.021457581);
    }

    @Test
    void heartTest() {
        PointFunction test = VARIATIONS[3];

        testPoint(test, 1, 1, 1.267162131, -0.6279332233);
        testPoint(test, Math.PI, Math.E, -1.697073206, 3.791912846);
        testPoint(test, -5, -4, -3.322951761, -5.473389407);
        testPoint(test, 1.27, -3.791, -3.844125236, -1.098763929);
    }

    @Test
    void fisheyeTest() {
        PointFunction test = VARIATIONS[4];

        testPoint(test, 1, 1, 0.8284271247, 0.8284271247);
        testPoint(test, 2, 1, 0.6180339887, 1.236067977);
        testPoint(test, -3, 7, 1.624926728, -0.696397169);
        testPoint(test, -2.82743, -4.2222, -1.388545954, -0.9298509039);
    }

}
