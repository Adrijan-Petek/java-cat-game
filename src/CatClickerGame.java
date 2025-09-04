import javax.swing.*;
import java.awt.*;

public class CatClickerGame {
    private int score = 0;
    private JLabel scoreLabel;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CatClickerGame::new);
    }

    public CatClickerGame() {
        JFrame frame = new JFrame("🐱 Cat Clicker Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 500);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(new Color(255, 248, 220));

        JLabel title = new JLabel("🐱 Cat Clicker Game", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        title.setForeground(new Color(180, 90, 200));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        frame.add(title, BorderLayout.NORTH);

        JButton catButton = new JButton("🐱");
        catButton.setFont(new Font("SansSerif", Font.PLAIN, 80));
        catButton.setBackground(new Color(255, 192, 203));
        catButton.setFocusPainted(false);
        catButton.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        catButton.addActionListener(e -> {
            score++;
            scoreLabel.setText("Score: " + score);
        });

        frame.add(catButton, BorderLayout.CENTER);

        scoreLabel = new JLabel("Score: 0", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        scoreLabel.setForeground(new Color(100, 50, 150));
        scoreLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        frame.add(scoreLabel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
