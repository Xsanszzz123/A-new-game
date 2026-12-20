import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.geom.Ellipse2D;
import java.io.File;
import javax.swing.ImageIcon;

public class Player {
    static final int WIDTH = 50;
    static final int HEIGHT = 50;
    static final int SPEED = 6;
    private static final int HITBOX_DIAMETER = 5;
    private static final Image PLAYER_IMAGE = loadImage();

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

    private static Image loadImage() {
        File imageFile = new File("player.png");
        if (imageFile.isFile()) {
            return new ImageIcon(imageFile.getPath()).getImage();
        }
        java.net.URL url = Player.class.getResource("player.png");
        return url != null ? new ImageIcon(url).getImage() : null;
    }

    public Ellipse2D.Double getHitbox() {
        int hitboxX = playerX + (WIDTH - HITBOX_DIAMETER) / 2;
        int hitboxY = playerY + HEIGHT / 2 - HITBOX_DIAMETER;
        return new Ellipse2D.Double(hitboxX, hitboxY, HITBOX_DIAMETER, HITBOX_DIAMETER);
    }

    public void draw(Graphics g) {
        if (PLAYER_IMAGE != null) {
            g.drawImage(PLAYER_IMAGE, playerX, playerY, WIDTH, HEIGHT, null);
        } else {
            g.setColor(Color.BLUE);
            g.fillRect(playerX, playerY + 10, WIDTH, HEIGHT - 10);
            g.setColor(Color.CYAN);
            g.fillRect(playerX + WIDTH / 2 - 4, playerY, 8, 12);
        }

        Ellipse2D.Double hitbox = getHitbox();
        g.setColor(new Color(255, 255, 255, 255));
        g.fillOval((int) hitbox.x, (int) hitbox.y+2, HITBOX_DIAMETER, HITBOX_DIAMETER);
        g.setColor(new Color(0, 0, 0, 255));
        g.drawOval((int) hitbox.x, (int) hitbox.y+2, HITBOX_DIAMETER+1, HITBOX_DIAMETER+1);
    }
}

