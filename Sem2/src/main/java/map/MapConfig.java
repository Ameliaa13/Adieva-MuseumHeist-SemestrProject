package map;

import lombok.experimental.UtilityClass;

@UtilityClass
public class MapConfig {

    public static final int TILE_SIZE = 48;
    public static final int WALL_THICKNESS = 12;
    public static final int WALL_HEIGHT = 80;
    public static final int MAP_PADDING = 3;

    public static final int MAP_COLS = 32 + 2 * MAP_PADDING;
    public static final int MAP_ROWS = 23 + 2 * MAP_PADDING;
    public static final int MAP_WIDTH = MAP_COLS * TILE_SIZE;
    public static final int MAP_HEIGHT = MAP_ROWS * TILE_SIZE;

}
