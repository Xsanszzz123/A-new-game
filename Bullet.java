import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;

public class Bullet {
    int bulletX = 0;
    int bulletY = 0;
    private final Image bulletImage = new ImageIcon("bullet.png").getImage();

    public void draw(Graphics g) {
        g.drawImage(bulletImage, bulletX, bulletY, 8, 8, null);
    }
}
