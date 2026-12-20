import java.awt.Graphics;
import java.awt.Rectangle;

public abstract class Enemy {
    protected int enemyX;
    protected int enemyY;
    protected final int speed;

    public Enemy(int x, int y, int speed) {
        this.enemyX = x;
        this.enemyY = y;
        this.speed = speed;
    }

    public abstract void update();

    public abstract Rectangle getBounds();

    public abstract void draw(Graphics g);

    public boolean isOffScreen(int panelHeight) {
        return getBounds().y > panelHeight;
    }
}
