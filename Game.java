import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Game {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("My Game");
            GamePanel panel = new GamePanel();

            frame.add(panel);
            frame.pack();                       // size the window to fit the 800x600 panel
            frame.setResizable(false);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);

            panel.start();
        });
    }
}
