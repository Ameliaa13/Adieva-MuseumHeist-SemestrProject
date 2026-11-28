import javax.swing.*;
import java.awt.event.KeyListener;

public class GameFrame extends JFrame{

    public GameFrame(JPanel panel){

        setTitle("MuseumHeist");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(panel);
        pack();
        setVisible(true);

    }
}
