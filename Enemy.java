import java.awt.Graphics;
import java.awt.Rectangle;

public abstract class Enemy {
    protected int enemyX;
    protected int enemyY;
    protected final int speed;
    protected int hp;

    public Enemy(int x, int y, int speed,int hp) {
        this.enemyX = x;
        this.enemyY = y;
        this.speed = speed;
        this.hp = hp;
    }

    public abstract void update();

    public abstract Rectangle getBounds();

    public abstract void draw(Graphics g);

    public boolean takeDamage() {
        hp--;
        return hp <= 0;
    }

    public boolean isOffScreen(int panelHeight) {
        return getBounds().y > panelHeight;
    }
}
