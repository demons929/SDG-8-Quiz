// Part: Main
// Created by: Chan Huan Yee (103615)
// Description: The main control of the whole apps
// Tested by: All members (102511, 103615, 106704, 104462)

import java.awt.*;
import javax.swing.*;

public class Main extends JFrame {
    private CardLayout cardLayout; // Outer layout for Login/Register/Menu
    private CardLayout innerCardLayout; // Inner layout for Learn/Quiz/Leaderboard
    private JPanel mainPanel;
    private JPanel contentPanel; // The center panel inside the menu
    private JPanel loginPanel, registerPanel, menuPanel;
    
    private User currentUser;
    private JLabel menuUsernameLabel;
    private QuizGUI quizPanel;
    private EduContent learningPanel;
    

    public Main() {
        setTitle("Shieldy");
        setSize(440, 856);
        setResizable(false);
        ImageIcon icon = new ImageIcon("Resources/app_logo.png");
        setIconImage(icon.getImage());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Outer CardLayout manages switching between Login, Register, and Menu
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        loginPanel = loginMenu();
        registerPanel = registerMenu();
        menuPanel = mainMenu();

        mainPanel.add(loginPanel, "LOGIN");
        mainPanel.add(registerPanel, "REGISTER");
        mainPanel.add(menuPanel, "MENU");

        add(mainPanel);
        
        // Start on login screen
        cardLayout.show(mainPanel, "LOGIN");
    }

    // Login Panel
    private JPanel loginMenu() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Login", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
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
            String user = userField.getText().trim();
            String spass = new String(passField.getPassword());
            
            if(user.isEmpty() || spass.isEmpty()){
                JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            currentUser = UserInt.read(user);
            if (currentUser != null && currentUser.login(spass)) {
                menuUsernameLabel.setText("Username: " + currentUser.getUsername());
                
                // Initialize panels once logged in
                learningPanel = new EduContent();
                quizPanel = new QuizGUI(currentUser);
                
                // Add them to the inner content panel
                contentPanel.add(learningPanel, "LEARNING");
                contentPanel.add(quizPanel, "QUIZ");
                
                cardLayout.show(mainPanel, "MENU");
            } else {
                JOptionPane.showMessageDialog(this, "Your Username or Password is incorrect. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        regLink.addActionListener(e -> cardLayout.show(mainPanel, "REGISTER"));

        return panel;
    }

    // Register Panel
    private JPanel registerMenu() {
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
        gbc.gridy = 6;
        panel.add(backToLogin, gbc);

        regBtn.addActionListener(e -> {
            String pass = new String(regPass.getPassword());
            String confirm = new String(regConfirm.getPassword());
            if (regUser.getText().trim().isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (!pass.equals(confirm)) {
                JOptionPane.showMessageDialog(this, "Passwords do not match.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                String user = regUser.getText().trim();
                User reg = new User(user, pass, (String) comboBox.getSelectedItem());
                reg.register(user, pass, confirm);
                JOptionPane.showMessageDialog(this, "Account created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                cardLayout.show(mainPanel, "LOGIN");
            }
        });

        backToLogin.addActionListener(e -> cardLayout.show(mainPanel, "LOGIN"));

        return panel;
    }

    // Main Menu Panel
    private JPanel mainMenu() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // 1. Initialize Inner CardLayout for the center content
        innerCardLayout = new CardLayout();
        contentPanel = new JPanel(innerCardLayout);
        
        // Add a default welcome screen to the center
        JPanel welcomePanel = new JPanel();
        welcomePanel.add(new JLabel("Welcome! Please select an option below.", SwingConstants.CENTER));
        contentPanel.add(welcomePanel, "WELCOME");
        innerCardLayout.show(contentPanel, "WELCOME");

        // 2. Top Panel (User info + Logout)
        JPanel userInfoPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        menuUsernameLabel = new JLabel("Username: Not Logged In");
        userInfoPanel.add(menuUsernameLabel);
        
        JButton logoutBtn = new JButton("Logout");
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(userInfoPanel, BorderLayout.WEST);
        topPanel.add(logoutBtn, BorderLayout.EAST);
        panel.add(topPanel, BorderLayout.NORTH);

        // 3. Add Center Panel
        panel.add(contentPanel, BorderLayout.CENTER);

        // 4. Bottom Panel (Navigation Buttons)
        JButton learnButton = new JButton("Learn");
        JButton quizButton = new JButton("Quiz");
        JButton leaderboardButton = new JButton("Leaderboard");

        JPanel btnPanel = new JPanel();
        btnPanel.add(learnButton);
        btnPanel.add(quizButton);
        btnPanel.add(leaderboardButton);
        panel.add(btnPanel, BorderLayout.SOUTH);

        
        // Action Listeners
        logoutBtn.addActionListener(e -> {
            if (quizPanel != null) {
            quizPanel.getQuiz().stopBackgroundMusic();
            }
            if (currentUser != null) {
                currentUser.logout();
            }
            currentUser = null;
            menuUsernameLabel.setText("Username: Not Logged In");
            
            // Reset inner panels so they can be re-initialized on next login
            contentPanel.removeAll();
            contentPanel.add(welcomePanel, "WELCOME");
            innerCardLayout.show(contentPanel, "WELCOME");
            
            cardLayout.show(mainPanel, "LOGIN");
        });

        learnButton.addActionListener(e -> {
            if (quizPanel != null) {
            quizPanel.getQuiz().stopBackgroundMusic();
            }
            if (currentUser != null && learningPanel != null) {
                innerCardLayout.show(contentPanel, "LEARNING");
            } else {
                JOptionPane.showMessageDialog(this, "Please login first.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        quizButton.addActionListener(e -> {
            if (currentUser != null && quizPanel != null) {
                innerCardLayout.show(contentPanel, "QUIZ");
                quizPanel.startQuiz();
            } else {
                JOptionPane.showMessageDialog(this, "Please login first to access the quiz.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        leaderboardButton.addActionListener(e -> {
            if (quizPanel != null) {
            quizPanel.getQuiz().stopBackgroundMusic();
            }
            // Add leaderboard navigation here
            LeaderboardMain leaderboard = new LeaderboardMain();

            // 1. Add the leaderboard to the CENTER contentPanel, not the outer mainPanel
            contentPanel.add(leaderboard.getLeaderboardPanel(() -> {
                // 2. When back is clicked, switch back to the Menu inside the inner layout
                innerCardLayout.show(contentPanel, "MENU");
            }), "LEADERBOARD");

            // 3. Show the Leaderboard screen
            innerCardLayout.show(contentPanel, "LEADERBOARD");
        });

        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}