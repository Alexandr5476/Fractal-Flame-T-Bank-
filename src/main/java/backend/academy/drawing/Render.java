package backend.academy.drawing;

import backend.academy.calculations.AffineTransformation;
import backend.academy.calculations.Transformation;
import backend.academy.primitives.geometry.Point;
import backend.academy.primitives.geometry.Rectangle;
import java.awt.Color;
import static backend.academy.Values.ADMISSIBLE_REGION_SIDE_SCALE;
import static backend.academy.Values.AFFINE_TRANSFORMATION_QUANTITY;
import static backend.academy.Values.BIUNIT_INTERVAL;
import static backend.academy.Values.IMAGE_SCALE;
import static backend.academy.Values.PRE_START_ITERATIONS_QUANTITY;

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


    /**
     * <p>Создаёт изображение пламени. То есть заполняет {@link #image} пикселями, которые должны отображать
     * сам пламя, а не фон.</p>
     *
     * @return объект класса {@link Image}
     */
    public Image createImage() {
        Transformation transform = new Transformation(AffineTransformation.generate(AFFINE_TRANSFORMATION_QUANTITY));

        Point current = randomStartPoint();

        for (int i = 0; i < PRE_START_ITERATIONS_QUANTITY; ++i) {
            current = transform.apply(current);
        }

        for (int i = 0; i < 100_000; ++i) {
            var cur = new Point(current.x() * IMAGE_SCALE, current.y() / IMAGE_SCALE);
            if (admissibleRegion.contains(cur)) {
                image.addPixel(
                    /* Перенос координаты x вычисленной точки на экран (так, чтобы соотношение расстояния от точки до
                     * левой стороны ко всей длине экрана оставалась на экране такой же как была в admissibleRegion).
                     */
                    (int) Math.round(((cur.x() - admissibleRegion.left()) / admissibleRegion.width()) * image.width()),
                    /* Перенос координаты y вычисленной точки на экран (так, чтобы соотношение расстояния от точки до
                     * нижней стороны ко всей высоте экрана оставалась на экране такой же как была в admissibleRegion).
                     */
                    (int) Math.round(
                        ((cur.y() - admissibleRegion.bottom()) / admissibleRegion.height()) * image.height()),
                    Color.WHITE
                );
            }
            current = transform.apply(current);
        }
        return image;
    }
}
