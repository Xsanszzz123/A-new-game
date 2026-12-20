import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.io.File;
import java.util.Objects;
import javax.swing.ImageIcon;

public class Bullet {
    static final int WIDTH = 12;
    static final int HEIGHT = 16;
    static final int SPEED = 10;

    // loaded once and shared by every bullet
    private static final Image bulletImage = loadImage();

    private double bulletX;
    private double bulletY;
    private final double velocityX;
    private final double velocityY;
    private Color color;

    public Bullet(int x, int y) {
        this(x, y, 0.0, Color.RED);
    }

    public Bullet(int x, int y, double angleRadians, Color color) {
        bulletX = x;
        bulletY = y;
        velocityX = Math.sin(angleRadians) * SPEED;
        velocityY = -Math.cos(angleRadians) * SPEED;
        this.color = Objects.requireNonNull(color, "color");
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
        bulletX += velocityX;
        bulletY += velocityY;
    }

    public boolean isOffScreen(int panelWidth, int panelHeight) {
        return bulletX + WIDTH < 0 || bulletX > panelWidth
                || bulletY + HEIGHT < 0 || bulletY > panelHeight;
    }

    public Rectangle getBounds() {
        return new Rectangle(
                (int) Math.round(bulletX),
                (int) Math.round(bulletY),
                WIDTH,
                HEIGHT);
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = Objects.requireNonNull(color, "color");
    }

    public void draw(Graphics g) {
        int drawX = (int) Math.round(bulletX);
        int drawY = (int) Math.round(bulletY);
        if (bulletImage != null && Color.RED.equals(color)) {
            g.drawImage(bulletImage, drawX, drawY, WIDTH, HEIGHT, null);
        } else {
            g.setColor(color);
            g.fillOval(drawX, drawY, WIDTH, HEIGHT);
        }
    }
}

