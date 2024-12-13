package backend.academy;

import backend.academy.drawing.Render;
import lombok.experimental.UtilityClass;

/// Однопоточная версия программы (создаёт только чёрно-белое изображение).
@UtilityClass
public class Main {
    public static void main(String[] args) {
        Render r = new Render(1920, 1080);
        r.createImage().save("image");
    }
}
