package backend.academy.drawing;

import backend.academy.calculations.Transformations;
import backend.academy.primitives.geometry.Point;
import backend.academy.primitives.geometry.Rectangle;
import backend.academy.primitives.screen.Coordinates;
import static backend.academy.Values.ADMISSIBLE_REGION_SIDE_SCALE;
import static backend.academy.Values.BIUNIT_INTERVAL;
import static backend.academy.Values.ITERATIONS_QUANTITY;
import static backend.academy.Values.PRE_START_ITERATIONS_QUANTITY;
import static backend.academy.Values.SYMMETRY;
import static backend.academy.Values.TRANSFORMATION_QUANTITY;

public class Render {
    private final Image image;
    private final Rectangle admissibleRegion;

    public Render(int width, int height) {
        image = new Image(width, height);

        admissibleRegion = new Rectangle(
            -ADMISSIBLE_REGION_SIDE_SCALE / image.aspectRatio(),
            ADMISSIBLE_REGION_SIDE_SCALE / image.aspectRatio(),
            ADMISSIBLE_REGION_SIDE_SCALE,
            -ADMISSIBLE_REGION_SIDE_SCALE);
    }

    /// Возвращает начальную точку для генерации пламени (то есть случайную точку из би-единичного квадрата
    private Point randomStartPoint() {
        return new Point(BIUNIT_INTERVAL.getRandom(), BIUNIT_INTERVAL.getRandom());
    }

    /// Преобразует точку из {@link #admissibleRegion} в точку на изображении ({@link #image})
    private Coordinates pointConverting(Point point) {
        return new Coordinates(
            /* Перенос координаты x на экран (так, чтобы соотношение расстояния от точки до левой стороны
             * ко всей длине экрана оставалось на экране таким же, каким было в admissibleRegion).
             */
            (int) Math.round(((point.x() - admissibleRegion.left()) / admissibleRegion.width()) * image.width()),
            /* Перенос координаты y на экран (так, чтобы соотношение расстояния от точки до нижней стороны
             * ко всей высоте экрана оставалось на экране таким же, каким было в admissibleRegion).
             */
            (int) Math.round(((point.y() - admissibleRegion.bottom()) / admissibleRegion.height()) * image.height())
        );
    }

    /**
     * <p>Создаёт изображение пламени. То есть заполняет {@link #image} пикселями, которые должны отображать
     * само пламя (а не фон).</p>
     *
     * @return объект класса {@link Image}
     */
    public Image createImage() {
        Transformations transform = Transformations.generateRandom(TRANSFORMATION_QUANTITY);

        Point current = randomStartPoint();

        for (int i = 0; i < PRE_START_ITERATIONS_QUANTITY; ++i) {
            current = transform.getRandom().apply(current);
        }

        for (int i = 0; i < ITERATIONS_QUANTITY; ++i) {
            Point symCur = current.copy();
            for (int s = 1; true; ++s) {
                if (admissibleRegion.contains(symCur)) {
                    image.addPixel(pointConverting(symCur), transform.lastColor());
                }
                if (s == SYMMETRY) {
                    break;
                }
                symCur.rotate(((Math.TAU) / SYMMETRY) * s);
            }
            current = transform.getRandom().apply(current);
        }
        return image;
    }
}
