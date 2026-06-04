import java.awt.*;
import javax.swing.*;

public class MainTest extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JPanel loginPanel, registerPanel, menuPanel;
    private User currentUser;
    private JLabel menuUsernameLabel;
    private QuizGUI quizPanel;   // integrated quiz panel

    public MainTest() {
        // Main Frame for the app
        setTitle("Shieldy");
        setSize(440, 856);
        ImageIcon icon = new ImageIcon("app_logo.png");
        setIconImage(icon.getImage());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // CardLayout manages switching between panels
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Create and add panels
        loginPanel = createLoginPanel();
        registerPanel = createRegisterPanel();
        menuPanel = createMainMenuPanel();

        mainPanel.add(loginPanel, "LOGIN");
        mainPanel.add(registerPanel, "REGISTER");
        mainPanel.add(menuPanel, "MENU");

        add(mainPanel);
        
        // Start on login screen
        cardLayout.show(mainPanel, "LOGIN");
    }

    // Login Panel
    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Login", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Comic Sans", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        JTextField userField = new JTextField(15);
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        panel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        panel.add(userField, gbc);

        JPasswordField passField = new JPasswordField(15);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1;
        panel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        panel.add(passField, gbc);

        JButton loginBtn = new JButton("Login");
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(loginBtn, gbc);

        JButton regLink = new JButton("Don't have an account? Register");
        regLink.setBorderPainted(false);
        regLink.setContentAreaFilled(false);
        regLink.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridy = 4;
        panel.add(regLink, gbc);

        loginBtn.addActionListener(e -> {
            String user = userField.getText();
            String spass = new String(passField.getPassword());
            
            if(user.isEmpty()||spass.isEmpty()){
                JOptionPane.showMessageDialog(this,"Please fill in all fields.","Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            currentUser = UserInt.read(user);
            if (currentUser != null && currentUser.login(spass)) {
                cardLayout.show(mainPanel, "MENU");
                menuUsernameLabel.setText("Username: " + currentUser.getUsername());

                

            } else {
                JOptionPane.showMessageDialog(this, "Your Username or Password is incorrect. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        regLink.addActionListener(e -> cardLayout.show(mainPanel, "REGISTER"));

        return panel;
    }

    // Register Panel
    private JPanel createRegisterPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Register", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        JTextField regUser = new JTextField(15);
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        panel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        panel.add(regUser, gbc);

        JPasswordField regPass = new JPasswordField(15);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1;
        panel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        panel.add(regPass, gbc);

        JPasswordField regConfirm = new JPasswordField(15);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 1;
        panel.add(new JLabel("Confirm:"), gbc);
        gbc.gridx = 1;
        panel.add(regConfirm, gbc);

        String[] region = {"Asia", "Africa", "Europe", "North America", "South America", "Australia", "Antarctica"};
        JComboBox<String> comboBox = new JComboBox<>(region);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 1;
        panel.add(new JLabel("Region:"), gbc);
        gbc.gridx = 1;
        panel.add(comboBox, gbc);

        JButton regBtn = new JButton("Create Account");
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(regBtn, gbc);

        JButton backToLogin = new JButton("Already have an account? Login");
        backToLogin.setBorderPainted(false);
        backToLogin.setContentAreaFilled(false);
        backToLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridy = 5;
        panel.add(backToLogin, gbc);

        regBtn.addActionListener(e -> {
            String pass = new String(regPass.getPassword());
            String confirm = new String(regConfirm.getPassword());
            if (regUser.getText().trim().isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (!pass.equals(confirm)) {
                JOptionPane.showMessageDialog(this, "Passwords do not match.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                String user = regUser.getText();
                User reg = new User(user,pass, (String)comboBox.getSelectedItem());
                reg.register(user, pass, confirm);
                JOptionPane.showMessageDialog(this, "Account created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                cardLayout.show(mainPanel, "LOGIN");
            }
        });

        backToLogin.addActionListener(e -> cardLayout.show(mainPanel, "LOGIN"));

        return panel;
    }

    // Main Menu Panel
    private JPanel createMainMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel contentPanel = new JPanel(new CardLayout());
        JPanel userInfoPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        menuUsernameLabel = new JLabel("Username: Not Logged In");
        userInfoPanel.add(menuUsernameLabel);
        JButton logoutBtn = new JButton("Logout");
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(userInfoPanel, BorderLayout.WEST);
        topPanel.add(logoutBtn, BorderLayout.EAST);
        panel.add(topPanel,BorderLayout.NORTH);
        panel.add(contentPanel,BorderLayout.CENTER);

        JButton learnButton = new JButton("Learn");
        JButton quizButton = new JButton("Quiz");
        JButton leaderboardButton = new JButton("Leaderboard");

        JPanel btnPanel = new JPanel();
        btnPanel.add(learnButton);
        btnPanel.add(quizButton);
        btnPanel.add(leaderboardButton);
        panel.add(btnPanel,BorderLayout.SOUTH);

        logoutBtn.addActionListener(e -> {
            if (currentUser !=null) 
                currentUser.logout();
            currentUser=null;
            menuUsernameLabel.setText("Username: Not Logged In");
            cardLayout.show(mainPanel,"LOGIN");
        });

        learnButton.addActionListener(e -> {
            EduContent learningPanel = new EduContent(); 
            contentPanel.add(learningPanel);
        });

        quizButton.addActionListener(e -> {
            String username = menuUsernameLabel.getText();
            currentUser = UserInt.read(username);
            quizPanel = new QuizGUI(currentUser);
            if (quizPanel != null) {
                contentPanel.add(quizPanel);
                quizPanel.startQuiz();   // start music + reset quiz
            } else {
                JOptionPane.showMessageDialog(this, "Please login first to access the quiz.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        leaderboardButton.addActionListener(e -> {
            LeaderboardMain leaderboard = new LeaderboardMain();

            mainPanel.removeAll();
            mainPanel.add(leaderboard.getLeaderboardPanel(() -> {
                mainPanel.removeAll();
                mainPanel.add(menuPanel);
                mainPanel.revalidate();
                mainPanel.repaint();
            }));

            mainPanel.revalidate();
            mainPanel.repaint();
        });
        
        return panel;
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainTest().setVisible(true));
    }
}
