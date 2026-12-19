import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import javax.swing.*;

final class GamePanel extends JPanel {
    static final int PANEL_WIDTH = 800;
    static final int PANEL_HEIGHT = 600;
    static final int FIRE_COOLDOWN = 10;   // frames between shots

    //add object into panel
    private final Random random = new Random();
    private final Timer timer;

    Player player;
    final ArrayList<Bullet> bullets = new ArrayList<>();
    final ArrayList<Enemy> enemies = new ArrayList<>();

    int score;
    int lives;
    boolean gameOver;
    boolean firing;
    private int fireCooldown;
    private int spawnTimer;
    private long frame;

    GamePanel() {
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e)  { setKey(e.getKeyCode(), true); }
            @Override public void keyReleased(KeyEvent e) { setKey(e.getKeyCode(), false); }
        });

        resetGame();
        timer = new Timer(16, e -> { update(); repaint(); });   // ~60 FPS
    }

    void start() {
        timer.start();
        requestFocusInWindow();
    }

    final void resetGame() {
        player = new Player();
        bullets.clear();
        enemies.clear();
        score = 0;
        lives = 3;
        gameOver = false;
        firing = false;
        player.left = false;
        player.right = false;
        player.up = false;
        player.down = false;
        fireCooldown = 0;
        spawnTimer = 0;
        frame = 0;
    }

    void setKey(int code, boolean pressed) {
        switch (code) {
            case KeyEvent.VK_LEFT,  KeyEvent.VK_A -> player.left = pressed;
            case KeyEvent.VK_RIGHT, KeyEvent.VK_D -> player.right = pressed;
            case KeyEvent.VK_UP,    KeyEvent.VK_W -> player.up = pressed;
            case KeyEvent.VK_DOWN,  KeyEvent.VK_S -> player.down = pressed;
            case KeyEvent.VK_SPACE -> firing = pressed;
            case KeyEvent.VK_R -> { if (pressed && gameOver) resetGame(); }
            default -> { }
        }
    }

    /** One game tick: move everything, spawn enemies, check collisions. */
    void update() {
        if (gameOver) return;
        frame++;

        player.update(PANEL_WIDTH, PANEL_HEIGHT);

        // shooting
        if (fireCooldown > 0) fireCooldown--;
        if (firing && fireCooldown == 0) {
            bullets.add(new Bullet(player.playerX + Player.WIDTH / 2 - Bullet.WIDTH / 2,
                                   player.playerY - Bullet.HEIGHT));
            fireCooldown = FIRE_COOLDOWN;
        }

        // spawn enemies, faster as the score goes up
        int spawnInterval = Math.max(20, 60 - score / 50);
        if (++spawnTimer >= spawnInterval) {
            spawnTimer = 0;
            int x = random.nextInt(PANEL_WIDTH - Enemy.SIZE);
            int speed = 2 + random.nextInt(2) + score / 200;
            enemies.add(new Enemy(x, speed));
        }

        for (Bullet b : bullets) b.update();
        bullets.removeIf(Bullet::isOffScreen);

        Rectangle playerBox = player.getBounds();
        Iterator<Enemy> it = enemies.iterator();
        while (it.hasNext()) {
            Enemy enemy = it.next();
            enemy.update();
            Rectangle enemyBox = enemy.getBounds();

            // bullet hits enemy
            Bullet hit = null;
            for (Bullet b : bullets) {
                if (b.getBounds().intersects(enemyBox)) { hit = b; break; }
            }
            if (hit != null) {
                bullets.remove(hit);
                it.remove();
                score += 10;
                continue;
            }

            // enemy hits player, or gets past the bottom
            if (enemyBox.intersects(playerBox) || enemy.enemyY > PANEL_HEIGHT) {
                it.remove();
                lives--;
                if (lives <= 0) gameOver = true;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        drawStars(g2);
        player.draw(g2);
        for (Bullet b : bullets) b.draw(g2);
        for (Enemy e : enemies) e.draw(g2);

        // HUD
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 18));
        g2.drawString("Score: " + score, 12, 24);
        g2.drawString("Lives: " + lives, PANEL_WIDTH - 90, 24);

        if (gameOver) {
            g2.setColor(new Color(0, 0, 0, 170));
            g2.fillRect(0, 0, PANEL_WIDTH, PANEL_HEIGHT);
            g2.setColor(Color.RED);
            g2.setFont(new Font("SansSerif", Font.BOLD, 56));
            drawCentered(g2, "GAME OVER", PANEL_HEIGHT / 2 - 20);
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 22));
            drawCentered(g2, "Final score: " + score, PANEL_HEIGHT / 2 + 25);
            drawCentered(g2, "Press R to play again", PANEL_HEIGHT / 2 + 60);
        }
    }

    private void drawStars(Graphics2D g2) {
        g2.setColor(new Color(255, 255, 255, 120));
        for (int i = 0; i < 60; i++) {
            int x = (i * 137) % PANEL_WIDTH;
            int y = (int) ((i * 89 + frame * (1 + i % 3)) % PANEL_HEIGHT);
            g2.fillRect(x, y, 2, 2);
        }
    }

    private void drawCentered(Graphics2D g2, String text, int y) {
        int w = g2.getFontMetrics().stringWidth(text);
        g2.drawString(text, (PANEL_WIDTH - w) / 2, y);
    }
}