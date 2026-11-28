import javax.swing.*;
import java.awt.*;
import static map.MapConfig.*;
import map.*;

public class GamePanel extends JPanel {

//    private static final int TILE_SIZE = 48;
//    private static final int WALL_THICKNESS = 12;
//    private static final int WALL_HEIGHT = 80;
    private static final int PLINTUS_HEIGHT = 8;

    private static final Color BACKGROUND_COLOR = new Color(15,20,35);
    private static final Color LIGHT_TILE_COLOR = new Color(181, 172, 150);
    private static final Color DARK_TILE_COLOR = new Color(119,123,134);
    private static final Color WALL_COLOR = new Color(48,57,75);
    private static final Color FRONT_WALL_COLOR = new Color(57,70,91);
    private static final Color PLINTUS_COLOR = new Color(101, 84,67);
    private static final Color PLINTUS_MIDLE_COLOR = new Color(128, 104, 79);
    private static final Color PLINTUS_LIGHT_COLOR = new Color(160,135,107);
    private static final Color PLINTUS_DARK_COLOR = new Color(64,53,43);

    private final GameMap gameMap = new GameMap();

    public GamePanel(){
        setBackground(BACKGROUND_COLOR);
        setPreferredSize(new Dimension(900,600));
        //setFocusable(true); пригодится для КейЛисенера

    }


    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();

        double scale = Math.min((double) getWidth() / MAP_WIDTH, (double) getHeight() / MAP_HEIGHT);
        double offsetX = (getWidth() - MAP_WIDTH * scale) / 2;
        double offsetY = (getHeight() - MAP_HEIGHT * scale) / 2;

        g2.translate(offsetX, offsetY);
        g2.scale(scale, scale);

        //g2.setColor(Color.LIGHT_GRAY);
        //g2.fillRect(100,80,400,240);

        drawMap(g2);
        g2.dispose();
    }


    private void drawWall(Graphics2D g2, Wall wall){

        int x = wall.getX();
        int y = wall.getY();
        int width = wall.getWidth();
        int height = wall.getHeight();

        //верхняя стена
        if(wall.getType() == WallType.FRONT){
            g2.setColor(FRONT_WALL_COLOR);
            g2.fillRect(x,y,width,height);
            //верхний торец
            g2.setColor(new Color(32, 40, 56));
            g2.fillRect(x, y, width, 10);

            drawPlintus(g2, x,y + height,width);
        }else {
            g2.setColor(WALL_COLOR);
            g2.fillRect(x,y,width,height);
        }

    }

    private void drawPlintus(Graphics2D g2, int x, int y, int width){

        //int xPlin = x - WALL_THICKNESS;
        int yPlin = y - PLINTUS_HEIGHT;
        //int widthPlin = width + 2*WALL_THICKNESS;

        g2.setColor(PLINTUS_COLOR);
        g2.fillRect(x, yPlin,width,PLINTUS_HEIGHT);

        g2.setColor(PLINTUS_LIGHT_COLOR);
        g2.fillRect(x,yPlin,width,3);

        g2.setColor(PLINTUS_MIDLE_COLOR);
        g2.fillRect(x, yPlin+3, width,2);

        g2.setColor(PLINTUS_DARK_COLOR);
        g2.fillRect(x, y -3, width, 3);

        //для тени
        g2.setColor(new Color(0, 0, 0, 40));
        g2.fillRect(x, y, width, 4);
    }

    /*
    private void drawRoom(Graphics2D g2, Room room){
        drawFloor(g2, room.getX(),room.getY(),room.getCols(),room.getRows());
        for (Wall wall : room.getWalls() ){
            drawWall(g2, wall);
        }
    }*/

    private void drawMap(Graphics2D g2){

        drawFloor(g2);

        for(Exit exit: gameMap.getExits()){
            drawExit(g2, exit);
        }

        for (Wall wall: gameMap.getWalls()){
            if(wall.getType() == WallType.FRONT){
                drawWall(g2, wall);
            }
        }

        for (Wall wall: gameMap.getWalls()){
            if(wall.getType() == WallType.BORDER){
                drawWall(g2, wall);
            }
        }
    }

    private void drawFloor(Graphics2D g2){
        for(int row=0; row<MAP_ROWS; row++){
            for(int col=0; col<MAP_COLS; col++){

                if(!gameMap.isFloor(col,row)){
                    continue;
                }
                if((row+col)%2==0){
                    g2.setColor(LIGHT_TILE_COLOR);
                }else {
                    g2.setColor(DARK_TILE_COLOR);
                }
                g2.fillRect(col*TILE_SIZE, row*TILE_SIZE,TILE_SIZE,TILE_SIZE);
            }
        }
    }

    private void drawExit(Graphics2D g2, Exit exit){
        g2.setColor(new Color(60,130,95,130));
        g2.fillRect(exit.getX(),exit.getY(),exit.getWidth(),exit.getHeight());

        g2.setColor(new Color(180,220,190));
        g2.setFont(new Font("Arial", Font.BOLD, 24));
        String text = "EXIT" + exit.getCountNumber();
        FontMetrics fontMetrics = g2.getFontMetrics();
        int textX = exit.getX()+ (exit.getWidth()- fontMetrics.stringWidth(text))/2;
        int textY = exit.getY() +(exit.getHeight() -fontMetrics.getHeight())/ 2 + fontMetrics.getAscent();
        g2.drawString(text,textX,textY);
    }

}
