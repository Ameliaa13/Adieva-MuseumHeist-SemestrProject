package map;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.awt.*;

@AllArgsConstructor
@Getter
public class Wall {

    private final int x;
    private final int y;
    private final int width;
    private final int height;
    private final WallType type;


    public Rectangle getBounds(){
        return new Rectangle(x,y,width,height);
    }
}
