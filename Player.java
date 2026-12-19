import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Player {
    static final int WIDTH = 50;
    static final int HEIGHT = 30;
    static final int SPEED = 6;

    int playerX = 375;
    int playerY = 480;

    // movement flags set by the keyboard
    boolean left, right, up, down;

    public void update(int panelWidth, int panelHeight) {
        if (left)  playerX -= SPEED;
        if (right) playerX += SPEED;
        if (up)    playerY -= SPEED;
        if (down)  playerY += SPEED;

        // keep the player on screen (bottom half only)
        playerX = Math.max(0, Math.min(panelWidth - WIDTH, playerX));
        playerY = Math.max(panelHeight / 2, Math.min(panelHeight - HEIGHT, playerY));
    }

    public Rectangle getBounds() {
        return new Rectangle(playerX, playerY, WIDTH, HEIGHT);
    }

    public void draw(Graphics g) {
        // body
        g.setColor(Color.BLUE);
        g.fillRect(playerX, playerY + 10, WIDTH, HEIGHT - 10);
        // cannon
        g.setColor(Color.CYAN);
        g.fillRect(playerX + WIDTH / 2 - 4, playerY, 8, 12);
    }
}

