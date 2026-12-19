import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import javax.swing.*;

class GamePanel extends JPanel {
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
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        player.draw(g);
        bullet.draw(g);
    }
}
