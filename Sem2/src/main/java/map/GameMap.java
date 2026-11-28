package map;

import java.util.ArrayList;
import java.util.List;
import static map.MapConfig.*;


public class GameMap {

    private final List<Room> rooms = new ArrayList<>();
    private final List<Corridor> corridors = new ArrayList<>();
    private final List<Exit> exits = new ArrayList<>();
    private final List<Wall> walls = new ArrayList<>();
    private final boolean[][] floor = new boolean[MAP_ROWS][MAP_COLS];

    public GameMap(){
        createRooms();
        createCorridors();
        createExits();

        createFloor();
        createWalls();
    }

    private void createRooms(){
        addRoom("Main Hall", 22,12,13,8);
        addRoom("Hall 2", 24,20,10,6);
        addRoom("Hall 3", 11,18,5,8);
        addRoom("Hall 4", 10,3,8,8);

    }

    private void createWalls(){
        createHoriWalls();
        createVertiWalls();
        createBetwenWalls();
    }

    private void createCorridors(){
        //верхн
        addCorridor(18, 4, 14, 2);
        //прави
        addCorridor(30, 6, 2, 6);
        //межд 3 и 4
        addCorridor(13, 11, 2, 7);
        //левки верхни
        addCorridor(3, 12, 10, 2);
        //левки вертикалити
        addCorridor(3, 14, 3, 11);
        //левки нижн
        addCorridor(6, 23, 5, 2);
        //межд 2 и3
        addCorridor(16, 22, 8, 2);
    }

    private void createExits(){
        exits.add(new Exit(1,26*TILE_SIZE,2*TILE_SIZE,4*TILE_SIZE,2*TILE_SIZE));
        exits.add(new Exit(2,TILE_SIZE,18*TILE_SIZE,2*TILE_SIZE,5*TILE_SIZE));
    }

    private void markFloor(int x, int y, int cols, int rows){

        int startCol = x/TILE_SIZE;
        int startRow = y/TILE_SIZE;

        for(int row = startRow; row<startRow+rows; row++){
            for(int col = startCol; col<startCol+cols; col++){
                floor[row][col] = true;
            }
        }
    }

    public void createFloor(){
        for(Room room : rooms){
            markFloor(room.getX(), room.getY(), room.getCols(), room.getRows());
        }
        for(Corridor corridor : corridors){
            markFloor(corridor.getX(), corridor.getY(), corridor.getCols(), corridor.getRows());
        }
        for(Exit exit: exits){
            markFloor(exit.getX(),exit.getY(), exit.getWidth()/TILE_SIZE, exit.getHeight()/TILE_SIZE);
        }
    }

    public boolean isFloor(int col, int row){
        if(col <0 || col>=MAP_COLS || row<0 || row>+MAP_ROWS){
            return false;
        }
        return floor[row][col];
    }

    private void createHoriWalls(){
        for(int row =0; row<MAP_ROWS; row++){
            int col=0;

            //верхни
            while (col<MAP_COLS){
                if(isFloor(col,row) && !isFloor(col,row-1)){
                    int startCol = col;
                    while (col<MAP_COLS && isFloor(col, row) && !isFloor(col,row-1)){
                        col++;
                    }

                    walls.add(new Wall(startCol*TILE_SIZE, row*TILE_SIZE - WALL_HEIGHT, (col-startCol)* TILE_SIZE,
                            WALL_HEIGHT, WallType.FRONT));
                }else {
                    col ++;
                }
            }
            col=0;

            //нижни
            while(col<MAP_COLS){
                if(isFloor(col,row) && !isFloor(col, row+1)){
                    int startCol = col;
                    while (col<MAP_COLS && isFloor(col,row) && !isFloor(col,row+1)){
                        col ++;
                    }

                    walls.add(new Wall(startCol*TILE_SIZE, (row+1)*TILE_SIZE, (col-startCol) *TILE_SIZE,
                            WALL_THICKNESS, WallType.BORDER));
                }else {
                    col++;
                }
            }
        }
    }

    private void createVertiWalls(){
        for (int col =0; col<MAP_COLS; col++) {
            int row =0;
            // Леви
            while (row <MAP_ROWS) {
                if (isFloor(col,row) && !isFloor(col-1, row)) {
                    int startRow =row;

                    while (row <MAP_ROWS && isFloor(col,row) && !isFloor(col-1, row)) {
                        row++;
                    }

                    walls.add(new Wall(col * TILE_SIZE-WALL_THICKNESS, startRow *TILE_SIZE,
                            WALL_THICKNESS, (row -startRow) *TILE_SIZE, WallType.BORDER));
                }else {
                    row++;
                }
            }

            row = 0;
            // Прави
            while (row <MAP_ROWS) {
                if (isFloor(col,row) && !isFloor(col +1, row)) {

                    int startRow = row;
                    while (row < MAP_ROWS && isFloor(col,row) && !isFloor(col+1,row)) {
                        row++;
                    }

                    walls.add(new Wall((col+1) *TILE_SIZE, startRow *TILE_SIZE, WALL_THICKNESS,
                            (row -startRow) *TILE_SIZE, WallType.BORDER));
                }else {
                    row++;
                }
            }
        }
    }

    private void addRoom(String name, int col, int row, int cols, int rows){
        rooms.add(new Room(name, col*TILE_SIZE, row*TILE_SIZE, cols, rows));
    }

    private void addCorridor(int col, int row, int cols, int rows){
        corridors.add(new Corridor(col*TILE_SIZE, row*TILE_SIZE, cols,rows));
    }

    private void createBetwenWalls(){
        int y= 20*TILE_SIZE -WALL_THICKNESS;

        //слеви
        walls.add(new Wall(24*TILE_SIZE,y,3*TILE_SIZE, WALL_THICKNESS,WallType.BORDER));
        //справи
        walls.add(new Wall(31*TILE_SIZE,y,3*TILE_SIZE,WALL_THICKNESS,WallType.BORDER));
    }

    public List<Room> getRooms(){
        return List.copyOf(rooms);
    }

    public List<Corridor> getCorridors(){
        return List.copyOf(corridors);
    }

    public List<Exit> getExits(){
        return List.copyOf(exits);
    }

    public List<Wall> getWalls(){
        return List.copyOf(walls);
    }

}
