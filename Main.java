import java.awt.*;
import javax.swing.*;

public class Main extends JFrame {

    JLabel usernameLabel;
    JLabel levelLabel;
    JButton learnButton;
    JButton quizButton;
    JButton leaderboardButton;
    JButton quitButton;

    public Main() {
        // Frame setup
        setTitle("Shieldy");
        setSize(440,956);
        ImageIcon icon = new ImageIcon("app_logo.png");
        setIconImage(icon.getImage());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        // Top panel (App name left, user info right)
        JPanel topPanel = new JPanel(new BorderLayout());

        JLabel appName = new JLabel("Shieldy");
        appName.setFont(new Font("Arial", Font.BOLD, 24));
        appName.setHorizontalAlignment(SwingConstants.LEFT);
        appName.setIcon(icon);
        appName.setPreferredSize(new Dimension(220,75));
        topPanel.add(appName, BorderLayout.WEST);


        JPanel userInfoPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        usernameLabel = new JLabel("Username:");
        levelLabel = new JLabel("Badge:");
        userInfoPanel.add(usernameLabel);
        userInfoPanel.add(levelLabel);
        topPanel.add(userInfoPanel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Center panel (navigation buttons)
        JPanel centerPanel = new JPanel(new GridLayout(4,1,10,10));
        learnButton = new JButton("Learn");
        quizButton = new JButton("Quiz");
        leaderboardButton = new JButton("Leaderboard");
        quitButton = new JButton("Quit");

        Font buttonFont = new Font("Arial", Font.BOLD, 18);
        learnButton.setFont(buttonFont);
        quizButton.setFont(buttonFont);
        leaderboardButton.setFont(buttonFont);
        quitButton.setFont(buttonFont);

        centerPanel.add(learnButton);
        centerPanel.add(quizButton);
        centerPanel.add(leaderboardButton);
        centerPanel.add(quitButton);

        add(centerPanel, BorderLayout.CENTER);

        // Show frame centered on screen
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Main();
    }
}
