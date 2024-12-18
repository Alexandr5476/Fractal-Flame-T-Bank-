import backend.academy.calculations.Coefficients;
import backend.academy.primitives.geometry.Point;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CoefficientTest {

    @Test
    void generateRandomTest() {
        for (int i = 0; i < 1_000_000; ++i) {
            Coefficients coeff = Coefficients.generateRandom();
            double a2 = coeff.a() * coeff.a(),
                b2 = coeff.b() * coeff.b(),
                d2 = coeff.d() * coeff.d(),
                e2 = coeff.e() * coeff.e();

            double ad = a2 + d2;
            assertTrue(ad < 1);

            double be = b2 + e2;
            assertTrue(be < 1);

            double tmp = (coeff.a() * coeff.e()) - (coeff.b() * coeff.d());
            assertTrue(ad + be < 1 + (tmp * tmp));
        }
    }

    @Test
    void affineTest() {
        Point result;

        result = new Coefficients(1, 2, 3, 4, 5, 6).affine().apply(new Point(2, 3));
        assertEquals(11, result.x(), 1e-9);
        assertEquals(29, result.y(), 1e-9);

        result = new Coefficients(-1, -2, -3, -4, -5, -6).affine().apply(new Point(-2, -3));
        assertEquals(5, result.x(), 1e-9);
        assertEquals(17, result.y(), 1e-9);
    }
}
