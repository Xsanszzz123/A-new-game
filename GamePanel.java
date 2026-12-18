import java.awt.*;
import javax.swing.*;

class GamePanel extends JPanel {
    //add object into panel
    private final Player player = new Player();
    private final Bullet bullet = new Bullet();

    GamePanel() {
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        player.draw(g);
        bullet.draw(g);
    }
}
