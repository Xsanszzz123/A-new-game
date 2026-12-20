import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.Random;

public class DroppingEnemy extends Enemy {
    static final int SIZE = 36;
    private static final Random RANDOM = new Random();
    static final int HP = 5;

    private DroppingEnemy(int x, int speed) {
        super(x, -SIZE, speed,HP);
    }

    public static DroppingEnemy spawn(int panelWidth, int score) {
        int x = RANDOM.nextInt(panelWidth - SIZE);
        int speed = 2 + RANDOM.nextInt(2) + score / 200;
        return new DroppingEnemy(x, speed);
    }

    @Override
    public void update() {
        enemyY += speed;    //for increasing y,the enemy goes down
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(enemyX, enemyY, SIZE, SIZE);
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(new Color(40, 200, 80));
        g.fillRect(enemyX, enemyY, SIZE, SIZE);
        g.setColor(Color.BLACK);
        g.fillRect(enemyX + 8, enemyY + 10, 6, 6);
        g.fillRect(enemyX + SIZE - 14, enemyY + 10, 6, 6);
        g.fillRect(enemyX + 8, enemyY + 24, SIZE - 16, 4);
    }
}
