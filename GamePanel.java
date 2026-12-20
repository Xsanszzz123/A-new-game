import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.geom.Ellipse2D;
import java.util.ArrayList;
import java.util.Iterator;
import javax.swing.JPanel;
import javax.swing.Timer;

final class GamePanel extends JPanel {
    static final int PANEL_WIDTH = 800;
    static final int PANEL_HEIGHT = 600;
    private static final int FIRE_COOLDOWN = 10;
    private static final double BULLET_SPREAD_ANGLE = Math.toRadians(5);
    private static final Color BULLET_COLOR = Color.RED;

    private final Timer timer;

    private Player player;
    private final ArrayList<Bullet> bullets = new ArrayList<>();
    private final ArrayList<Enemy> enemies = new ArrayList<>();

    private int score;
    private int lives;
    private boolean gameOver;
    private boolean firing;
    private int fireCooldown;
    private int spawnTimer;
    private int waveTimer;
    private int wavecount;
    private long frame;

    GamePanel() {
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent event) {
                setKey(event.getKeyCode(), true);
            }

            @Override
            public void keyReleased(KeyEvent event) {
                setKey(event.getKeyCode(), false);
            }
        });

        resetGame();
        timer = new Timer(16, event -> {
            updateGame();
            repaint();
        });
    }

    void start() {
        timer.start();
        requestFocusInWindow();
    }

    private void resetGame() {
        player = new Player();
        bullets.clear();
        enemies.clear();
        score = 0;
        lives = 3;
        gameOver = false;
        firing = false;
        fireCooldown = 0;
        spawnTimer = 0;
        waveTimer = 0;
        frame = 0;
    }

    private void setKey(int code, boolean pressed) {
        switch (code) {
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                player.left = pressed;
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                player.right = pressed;
                break;
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
                player.up = pressed;
                break;
            case KeyEvent.VK_DOWN:
            case KeyEvent.VK_S:
                player.down = pressed;
                break;
            case KeyEvent.VK_SPACE:
                firing = pressed;
                break;
            case KeyEvent.VK_R:
                if (pressed && gameOver) {
                    resetGame();
                }
                break;
            default:
                break;
        }
    }

    private void updateGame() {
        if (gameOver) {
            return;
        }
        frame++;
        player.update(PANEL_WIDTH, PANEL_HEIGHT);   //player position

        if (fireCooldown > 0) {     //condition for shooting bullet,have cooldown
            fireCooldown--;
        }
        if (firing && fireCooldown == 0) {
            int bulletX = player.playerX + Player.WIDTH / 2 - Bullet.WIDTH / 2;
            int bulletY = player.playerY - Bullet.HEIGHT;
            bullets.add(new Bullet(bulletX, bulletY, 0, BULLET_COLOR));
            bullets.add(new Bullet(bulletX, bulletY, -BULLET_SPREAD_ANGLE, BULLET_COLOR));
            bullets.add(new Bullet(bulletX, bulletY, BULLET_SPREAD_ANGLE, BULLET_COLOR));
            fireCooldown = FIRE_COOLDOWN;
        }

        int spawnInterval = Math.max(20, 60 - score / 50);  //Initial spawn interval is 60,it decreased until 20 as score increase
        if (++spawnTimer >= spawnInterval) {
            spawnTimer = 0;
            enemies.add(DroppingEnemy.spawn(PANEL_WIDTH, score));
        }

        for (Bullet bullet : bullets) { 
            bullet.update();
        }
        bullets.removeIf(bullet -> bullet.isOffScreen(PANEL_WIDTH, PANEL_HEIGHT));

        Ellipse2D.Double playerHitbox = player.getHitbox();
        Iterator<Enemy> enemyIterator = enemies.iterator();
        while (enemyIterator.hasNext()) {       //loop across all enemy existing,each enemy is dependently
            Enemy enemy = enemyIterator.next();
            enemy.update();
            Rectangle enemyBounds = enemy.getBounds();

            Bullet hitBullet = null;
            for (Bullet bullet : bullets) {
                if (bullet.getBounds().intersects(enemyBounds)) {   //hit detection
                    hitBullet = bullet;     //if hitted the bullet,that bullet will be removed
                    break;
                }
            }
            if (hitBullet != null) {
                bullets.remove(hitBullet);
                if (enemy.takeDamage()) {
                    enemyIterator.remove();
                    score += 10;
                }
                continue;
            }
            if (enemy.isOffScreen(PANEL_HEIGHT)) {
                enemyIterator.remove();
                continue;
            }
            if (playerHitbox.intersects(enemyBounds)) {
                enemyIterator.remove();
                lives--;
                if (lives <= 0) {
                    gameOver = true;
                }
            }
        }
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        drawStars(g);       //paintComponent()>>object.draw(g)
        player.draw(g);
        for (Bullet bullet : bullets) {
            bullet.draw(g);
        }
        for (Enemy enemy : enemies) {
            enemy.draw(g, this);
        }

        g.setColor(Color.WHITE);        //showing varibles
        g.setFont(new Font("SansSerif", Font.BOLD, 18));
        g.drawString("Score: " + score, 12, 24);
        g.drawString("Lives: " + lives, PANEL_WIDTH - 90, 24);

        if (gameOver) {
            g.setColor(new Color(0, 0, 0, 170));
            g.fillRect(0, 0, PANEL_WIDTH, PANEL_HEIGHT);
            g.setColor(Color.RED);
            g.setFont(new Font("SansSerif", Font.BOLD, 56));
            drawCentered(g, "GAME OVER", PANEL_HEIGHT / 2 - 20);
            g.setColor(Color.WHITE);
            g.setFont(new Font("SansSerif", Font.PLAIN, 22));
            drawCentered(g, "Final score: " + score, PANEL_HEIGHT / 2 + 25);
            drawCentered(g, "Press R to play again", PANEL_HEIGHT / 2 + 60);
        }
    }

    private void drawStars(Graphics2D g) {      //star background
        g.setColor(new Color(255, 255, 255, 120));
        for (int i = 0; i < 60; i++) {
            int x = (i * 137) % PANEL_WIDTH;
            int y = (int) ((i * 89 + frame * (1 + i % 3)) % PANEL_HEIGHT);
            g.fillRect(x, y, 2, 2);
        }
    }

    private void drawCentered(Graphics2D g, String text, int y) {
        int textWidth = g.getFontMetrics().stringWidth(text);
        g.drawString(text, (PANEL_WIDTH - textWidth) / 2, y);
    }
}
