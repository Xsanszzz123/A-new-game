import java.awt.Color;
import java.awt.Graphics;

public class Player {
    int playerX = 100;
    int playerY = 150;

    public void draw(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(playerX, playerY, 300, 300);
    }
}
