package backend.academy.drawing;

import backend.academy.primitives.screen.Coordinates;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import javax.imageio.ImageIO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import static backend.academy.Values.BACKGROUND_COLOR;

@AllArgsConstructor
public class Image {
    @Getter
    private final int width;
    @Getter
    private final int height;
    private final HashMap<Coordinates, Color> pixels = new HashMap<>();

    /// Возвращает соотношение сторон экрана
    public double aspectRatio() {
        return height / (double) width;
    }

    private Color mixColors(Color c1, Color c2) {
        //System.out.println("*");
        return new Color(
            (int) Math.round((c1.getRed() + c2.getRed()) / 2.),
        (int) Math.round((c1.getGreen() + c2.getGreen()) / 2.),
        (int) Math.round((c1.getBlue() + c2.getBlue()) / 2.)
        );
    }


    /**
     * <p>Добавляет пиксель на изображение</p>
     *
     * @param coords координаты пикселя
     * @param color  цвет пикселя
     */
    public void addPixel(Coordinates coords, Color color) {
        pixels.put(coords, pixels.containsKey(coords) ? mixColors(pixels.get(coords), color) : color);
    }

    public void addPixel(int x, int y, Color color) {
        addPixel(new Coordinates(x, y), color);
    }

    public boolean containsPixel(Coordinates coords) {
        return pixels.containsKey(coords);
    }

    public void mixWith(Coordinates coords, Color colorToMix) {

    }



    /**
     * <p>Сохраняет изображение в файл</p>
     *
     * @param name название файла (без расширения)
     */
    public void save(String name) {
        BufferedImage im = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        for (int i = 0; i < width; ++i) {
            for (int j = 0; j < height; ++j) {
                Color currentColor = pixels.get(new Coordinates(i, j));
                im.setRGB(i, j, currentColor == null ? BACKGROUND_COLOR : currentColor.getRGB());
            }
        }

        try {
            ImageIO.write(im, "png", new File(name + ".png"));
        } catch (IOException e) {
            throw new RuntimeException("Ошибка записи файла.", e);
        }
    }
}
