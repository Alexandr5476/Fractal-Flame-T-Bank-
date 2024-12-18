package backend.academy.primitives.screen;

import java.awt.Color;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class PixelInfo {
    private Color color;
    private long counter;

    public long incrementCounter() {
        return ++counter;
    }
}
