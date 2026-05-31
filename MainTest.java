import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class MainTest extends JFrame {

    private AuthService authService;
    private Authenticatable currentUser; // Tracks login state
    private JPanel centerContainer;      // Swappable screen area

    // 🔹 Calling the class name creates the object & shows LOGIN by default
    public MainTest() {
        setTitle("Shieldy");
        setSize(440, 956);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);

        // Load app icon
        try {
            ImageIcon icon = new ImageIcon("app_logo.png");
            setIconImage(icon.getImage());
        } catch (Exception e) {
            System.out.println("⚠️ app_logo.png not found");
        }

        authService = new AuthService();
        currentUser = null; // Default state: NOT logged in

        // Container for switching between Login ↔ Main Menu
        centerContainer = new JPanel(new BorderLayout());
        add(centerContainer, BorderLayout.CENTER);

        // Top bar (optional but keeps UI consistent)
        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel appTitle = new JLabel("Shieldy", SwingConstants.CENTER);
        appTitle.setFont(new Font("Arial", Font.BOLD, 24));
        topPanel.add(appTitle, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);

        // 🟢 DEFAULT: Show login menu on instantiation
        showLoginMenu();
    }

    // 📱 LOGIN MENU SCREEN
    public void showLoginMenu() {
        centerContainer.removeAll();
        JPanel loginPanel = new JPanel(new GridLayout(6, 1, 10, 10));
        loginPanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));

        JLabel title = new JLabel("🔐 Login to Continue", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JTextField userField = new JTextField();
        JPasswordField passField = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");
        JButton guestBtn = new JButton("Continue as Guest");

        Font btnFont = new Font("Arial", Font.BOLD, 15);
        for (JButton b : new JButton[]{loginBtn, registerBtn, guestBtn}) b.setFont(btnFont);

        // ✅ LOGIN ACTION → Updates object state & switches to main menu
        loginBtn.addActionListener(e -> {
            String uid = userField.getText().trim();
            String pwd = new String(passField.getPassword());

            Authenticatable user = authService.login(uid, pwd);
            if (user != null) {
                currentUser = user;           // 🔄 Update object's internal state
                showMainMenu();               //  Show main menu using the same object
            } else {
                JOptionPane.showMessageDialog(this, "❌ Invalid username or password");
            }
        });

        // 📝 REGISTER ACTION
        registerBtn.addActionListener(e -> {
            String uid = JOptionPane.showInputDialog(this, "New Username:");
            String pwd = JOptionPane.showInputDialog(this, "New Password:");
            String name = JOptionPane.showInputDialog(this, "Display Name:");
            if (uid != null && pwd != null && name != null) {
                authService.register(uid, pwd, name);
                JOptionPane.showMessageDialog(this, "✅ Registered! Please login.");
            }
        });

        // 👤 GUEST ACTION
        guestBtn.addActionListener(e -> {
            currentUser = new SimpleUser("guest", "", "Guest"); // Temporary guest object
            showMainMenu();
        });

        loginPanel.add(title);
        loginPanel.add(new JLabel("Username:"));
        loginPanel.add(userField);
        loginPanel.add(new JLabel("Password:"));
        loginPanel.add(passField);
        loginPanel.add(loginBtn);
        loginPanel.add(registerBtn);
        loginPanel.add(guestBtn);

        centerContainer.add(loginPanel, BorderLayout.CENTER);
        centerContainer.revalidate();
        centerContainer.repaint();
    }

    // 🏠 MAIN MENU SCREEN (Shows after login/guest)
    public void showMainMenu() {
        centerContainer.removeAll();
        JPanel mainPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));

        // 👋 Dynamic welcome message using the logged-in object's data
        JLabel welcome = new JLabel("👋 Welcome, " + currentUser.getName() + "!", SwingConstants.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 20));

        JButton learnBtn = new JButton(" Learn");
        JButton quizBtn = new JButton("🎯 Quiz");
        JButton leaderboardBtn = new JButton("🏆 Leaderboard");
        JButton logoutBtn = new JButton("🚪 Logout");

        Font btnFont = new Font("Arial", Font.BOLD, 17);
        for (JButton b : new JButton[]{learnBtn, quizBtn, leaderboardBtn, logoutBtn}) b.setFont(btnFont);

        // 🚪 LOGOUT → Resets object state & returns to login
        logoutBtn.addActionListener(e -> {
            currentUser = null;
            showLoginMenu();
        });

        // Placeholder actions
        learnBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "📖 Learning module loading..."));
        quizBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "🎯 Quiz starting..."));
        leaderboardBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, " Leaderboard loading..."));

        mainPanel.add(welcome);
        mainPanel.add(learnBtn);
        mainPanel.add(quizBtn);
        mainPanel.add(leaderboardBtn);
        mainPanel.add(logoutBtn);

        centerContainer.add(mainPanel, BorderLayout.CENTER);
        centerContainer.revalidate();
        centerContainer.repaint();
    }

    // 🚀 ENTRY POINT
    public static void main(String[] args) {
        // 1️⃣ Calling the class name → creates object & shows LOGIN
        MainTest app = new MainTest();
        app.setVisible(true);

        // 2️ Later, you can call object methods to force screens:
        // app.showMainMenu();  // Shows main menu
        // app.showLoginMenu(); // Shows login menu
    }
}

// 🔐 Lightweight Auth Support Classes
interface Authenticatable {
    String getUserId();
    String getName();
    boolean validatePassword(String pwd);
}

class AuthService {
    private Map<String, Authenticatable> users = new HashMap<>();

    public AuthService() {
        // Demo accounts for testing
        users.put("admin", new SimpleUser("admin", "123456", "Admin"));
        users.put("user", new SimpleUser("user", "pass", "TestUser"));
    }

    public Authenticatable login(String uid, String pwd) {
        Authenticatable u = users.get(uid);
        return (u != null && u.validatePassword(pwd)) ? u : null;
    }

    public void register(String uid, String pwd, String name) {
        if (!users.containsKey(uid)) users.put(uid, new SimpleUser(uid, pwd, name));
    }
}

class SimpleUser implements Authenticatable {
    String uid, pwd, name;
    SimpleUser(String uid, String pwd, String name) { this.uid=uid; this.pwd=pwd; this.name=name; }
    public String getUserId() { return uid; }
    public String getName() { return name; }
    public boolean validatePassword(String p) { return pwd.equals(p); }
}
