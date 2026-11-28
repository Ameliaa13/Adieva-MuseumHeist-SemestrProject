package map;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.awt.*;

@Getter
@AllArgsConstructor
public class Exit {

    private final int countNumber;
    private final int x;
    private final int y;
    private final int width;
    private final int height;

    public Rectangle getBounds(){
        return new Rectangle(x,y,width,height);
    }
}
