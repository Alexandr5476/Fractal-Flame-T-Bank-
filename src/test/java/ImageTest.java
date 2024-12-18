import backend.academy.drawing.Image;
import backend.academy.primitives.screen.Coordinates;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.Test;
import static backend.academy.Values.BACKGROUND_COLOR;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ImageTest {

    @Test
    void test() {
        Image image = new Image(5, 5);
        image.addPixel(new Coordinates(2, 1), Color.GREEN);
        image.addPixel(new Coordinates(2, 2), Color.GREEN);
        image.addPixel(new Coordinates(2, 2), Color.RED);
        image.addPixel(new Coordinates(2, 3), Color.RED);
        image.save("test");

        try {
            BufferedImage im = ImageIO.read(new File("test.png"));
            assertEquals(5, im.getWidth());
            assertEquals(5, im.getHeight());
            for (int i = 0; i < 5; ++i) {
                for (int j = 0; j < 5; ++j) {
                    Color c = new Color(im.getRGB(i, j));
                    if (i == 2 && j == 1) {
                        assertEquals(Color.GREEN, c);
                    } else if (i == 2 && j == 2) {
                        assertEquals(new Color(128, 128, 0), c);
                    } else if (i == 2 && j == 3) {
                        assertEquals(Color.RED, c);
                    } else {
                        assertEquals(new Color(BACKGROUND_COLOR), c);
                    }
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Ошибка чтения файла", e);
        }

        try {
            Files.delete(Path.of("test.png"));
        } catch (IOException e) {
            throw new RuntimeException("Ошибка ужаления файла", e);
        }

    }
}
