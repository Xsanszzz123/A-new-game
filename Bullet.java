import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.io.File;
import javax.swing.ImageIcon;

public class Bullet {
    static final int WIDTH = 12;
    static final int HEIGHT = 16;
    static final int SPEED = 10;

    // loaded once and shared by every bullet
    private static final Image bulletImage = loadImage();

    int bulletX;
    int bulletY;

    public Bullet(int x, int y) {
        bulletX = x;
        bulletY = y;
    }

    private static Image loadImage() {
        // works when run from the project folder, or with the png next to the classes
        if (new File("bullet.png").exists()) {
            return new ImageIcon("bullet.png").getImage();
        }
        java.net.URL url = Bullet.class.getResource("bullet.png");
        return url != null ? new ImageIcon(url).getImage() : null;
    }

    public void update() {
        bulletY -= SPEED;
    }

    public boolean isOffScreen() {
        return bulletY + HEIGHT < 0;
    }

    public Rectangle getBounds() {
        return new Rectangle(bulletX, bulletY, WIDTH, HEIGHT);
    }

    public void draw(Graphics g) {
        if (bulletImage != null) {
            g.drawImage(bulletImage, bulletX, bulletY, WIDTH, HEIGHT, null);
        } else {
            g.setColor(java.awt.Color.RED);
            g.fillOval(bulletX, bulletY, WIDTH, HEIGHT);
        }
    }
}

