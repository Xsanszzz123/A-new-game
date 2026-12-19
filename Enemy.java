import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Enemy {
    static final int SIZE = 36;

    int enemyX;
    int enemyY;
    int speed;

    public Enemy(int x, int speed) {
        this.enemyX = x;
        this.enemyY = -SIZE;
        this.speed = speed;
    }

    public void update() {
        enemyY += speed;
    }

    public Rectangle getBounds() {
        return new Rectangle(enemyX, enemyY, SIZE, SIZE);
    }

    public void draw(Graphics g) {
        g.setColor(new Color(40, 200, 80));
        g.fillRect(enemyX, enemyY, SIZE, SIZE);
        // eyes
        g.setColor(Color.BLACK);
        g.fillRect(enemyX + 8, enemyY + 10, 6, 6);
        g.fillRect(enemyX + SIZE - 14, enemyY + 10, 6, 6);
        g.fillRect(enemyX + 8, enemyY + 24, SIZE - 16, 4);
    }
}
