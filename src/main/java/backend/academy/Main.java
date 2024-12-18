package backend.academy;

import backend.academy.drawing.Image;
import backend.academy.drawing.Render;
import lombok.experimental.UtilityClass;

/// Однопоточная версия программы (цветная, с гамма коррекцией, без симметрии).
@UtilityClass
public class Main {
    public static void main(String[] args) {
        Render r = new Render(Values.IMAGE_WIDTH, Values.IMAGE_HEIGHT);
        Image im = r.createImage();
        im.saveWithAlpha("image");
    }
}
