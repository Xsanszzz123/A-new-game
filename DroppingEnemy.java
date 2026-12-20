import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.image.ImageObserver;
import java.io.File;
import java.util.Random;
import javax.swing.ImageIcon;

public class DroppingEnemy extends Enemy {
    static final int WIDTH = 130;
    static final int LENGTH = 100;
    private static final Random RANDOM = new Random();
    static final int HP = 5;
    private static final Image ENEMY_IMAGE = loadImage();

    private DroppingEnemy(int x, int speed) {
        super(x, -LENGTH, speed,HP);
    }

    public static DroppingEnemy spawn(int panelWidth, int score) {
        int x = RANDOM.nextInt(panelWidth - WIDTH);
        int speed = 2 + RANDOM.nextInt(2) + score / 200;
        return new DroppingEnemy(x, speed);
    }

    @Override
    public void update() {
        enemyY += speed;    //for increasing y,the enemy goes down
    }
    private static Image loadImage() {
        File imageFile = new File("oiia-cat.gif");
        if (imageFile.isFile()) {
            return new ImageIcon(imageFile.getPath()).getImage();
        }
        java.net.URL url = DroppingEnemy.class.getResource("oiia-cat.gif");
        return url != null ? new ImageIcon(url).getImage() : null;
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(enemyX, enemyY,WIDTH,LENGTH);
    }

    @Override
    public void draw(Graphics g, ImageObserver observer) {
        if (ENEMY_IMAGE != null) {
            g.drawImage(ENEMY_IMAGE, enemyX, enemyY, 130, 100, observer);
        } else {
            g.setColor(new Color(40, 200, 80));
            g.fillRect(enemyX, enemyY, WIDTH, LENGTH);
            g.setColor(Color.BLACK);
            g.fillRect(enemyX + 8, enemyY + 10, 6, 6);
            g.fillRect(enemyX + LENGTH - 14, enemyY + 10, 6, 6);
            g.fillRect(enemyX + 8, enemyY + 24, LENGTH - 16, 4);
        }
    }
}
