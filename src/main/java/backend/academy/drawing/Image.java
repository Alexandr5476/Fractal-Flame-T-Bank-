package backend.academy.drawing;

import backend.academy.primitives.screen.Coordinates;
import backend.academy.primitives.screen.PixelInfo;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import javax.imageio.ImageIO;
import lombok.Getter;
import static backend.academy.Values.BACKGROUND_COLOR;
import static backend.academy.Values.GAMMA;

public class Image {
    @Getter private final int width;
    @Getter private final int height;
    private final HashMap<Coordinates, PixelInfo> pixels = new HashMap<>();
    private long max = 1;

    public Image(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /// Смешивает два цвета
    static private Color colorMixing(Color c1, Color c2) {
        return new Color(
            (int) Math.round((c1.getRed() + c2.getRed()) / 2.),
            (int) Math.round((c1.getGreen() + c2.getGreen()) / 2.),
            (int) Math.round((c1.getBlue() + c2.getBlue()) / 2.)
        );
    }

    /// Возвращает соотношение сторон экрана
    public double aspectRatio() {
        return height / (double) width;
    }

    /**
     * <p>Добавляет пиксель на изображение</p>
     *
     * @param coords координаты пикселя
     * @param color  цвет пикселя
     */
    public void addPixel(Coordinates coords, Color color) {
        if (pixels.containsKey(coords)) {
            PixelInfo pixel = pixels.get(coords);
            pixel.color(colorMixing(color, pixel.color()));
            if (pixel.incrementCounter() > max) {
                max = pixel.counter();
            }
        } else {
            pixels.put(coords, new PixelInfo(color, 1L));
        }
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
                PixelInfo pixel = pixels.get(new Coordinates(i, j));
                im.setRGB(i, j, pixel == null ? BACKGROUND_COLOR : pixel.color().getRGB());
            }
        }

        try {
            Path path = Path.of(name + ".png").getFileName();
            if (path == null) {
                throw new AssertionError();
            }
            ImageIO.write(im, "png", path.toFile());
        } catch (IOException e) {
            throw new RuntimeException("Ошибка записи файла.", e);
        }
    }

    /**
     * <p>Сохраняет изображение в файл, применив перед этим логарифмическую гамма коррекцию.</p>
     *
     * @param name имя файла
     */
    public void saveWithAlpha(String name) {
        double logMax = Math.log10(this.max);
        for (int i = 0; i < width; ++i) {
            for (int j = 0; j < height; ++j) {
                PixelInfo pixel = pixels.get(new Coordinates(i, j));
                if (pixel != null) {
                    double cor = Math.pow(Math.log10(pixel.counter()) / logMax, 1. / GAMMA);

                    pixel.color(new Color(
                        (int) Math.round(pixel.color().getRed() * cor),
                        (int) Math.round(pixel.color().getGreen() * cor),
                        (int) Math.round(pixel.color().getBlue() * cor)
                    ));
                }
            }
        }
        save(name);
    }
}
