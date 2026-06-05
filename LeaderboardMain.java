// Part: LeaderboardMain
// Created by: JACKY BONG CHUN WUI (15-5-2026)
// Description: The main function of Leaderboard
// Tested by: Darren Huang Huat Yao (102511)

// Libraries imported for file handling and data management
import java.awt.*;
import java.io.*;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;



public class LeaderboardMain implements Leaderboard {
    private double score;
    private String badge;
    private int time_spent;
    private static final String USER_FILE_NAME = "user.txt";

    // Constructor to initialize the user progress
    public LeaderboardMain() {
        score = 0;
        badge = "Empty";
        time_spent = 0;
    }

    // Helper method to get file that saved all user progress while preserving the path
    private File getUserFile() {
        return new File(USER_FILE_NAME);
    }

    private String[] createLeaderboardRecord(String line) {
        String[] data = line.split("\\|", -1);

        if (data.length < 1 || data[0].trim().isEmpty()) {
            return null;
        }

        String username = data[0].trim();
        if (data.length < 6 || data[3].trim().isEmpty() || data[4].trim().isEmpty() || data[5].trim().isEmpty()) {
            return null;
        }

        String region = data[2].trim();
        String savedScore = data[3].trim();
        String savedBadge = data[4].trim();
        String savedTimeSpent = data[5].trim();

        return new String[] {username, savedScore, savedBadge, savedTimeSpent, region};
    }

    private ArrayList<String[]> loadLeaderboardRecords() throws FileNotFoundException {
        File file = getUserFile();
        Scanner scanner = new Scanner(file);
        ArrayList<String[]> records = new ArrayList<>();

        while (scanner.hasNextLine()) {
            String[] record = createLeaderboardRecord(scanner.nextLine());

            if (record != null) {
                records.add(record);
            }
        }

        scanner.close();
        sortLeaderboardRecords(records);
        return records;
    }

    private void sortLeaderboardRecords(ArrayList<String[]> records) {
        // Sort by score first, then by time_spent, if not then same rank
        // trim() used to remove spaces to prevent NumberFormatException
        records.sort((a, b) -> {
            double scoreA = Double.parseDouble(a[1].trim());
            double scoreB = Double.parseDouble(b[1].trim());
            int timeSpentA = Integer.parseInt(a[3].trim());
            int timeSpentB = Integer.parseInt(b[3].trim());

            if (scoreB != scoreA) {
                return Double.compare(scoreB, scoreA);
            } else {
                return timeSpentA - timeSpentB;
            }
        });
    }

    private ArrayList<String[]> filterByRegion(ArrayList<String[]> records,String selectedRegion) {
        if (selectedRegion.equals("All Regions")) {
            return records;
        }

        ArrayList<String[]> filtered = new ArrayList<>();

        for (String[] record : records) {
            if (record[4].equalsIgnoreCase(selectedRegion)) {
                filtered.add(record);
            }
        }

        return filtered;
    }

    private void loadTable(DefaultTableModel model,String selectedRegion,JLabel totalUsersLabel) {
        model.setRowCount(0);

        try {
            ArrayList<String[]> records = loadLeaderboardRecords();

            records = filterByRegion(records, selectedRegion);

            totalUsersLabel.setText("Total Users: " + records.size());

            int rank = 1;
            double previousScore = -1;
            int previousTimeSpent = -1;

            for (int i = 0; i < records.size(); i++) {

                String[] data = records.get(i);

                double currentScore =
                        Double.parseDouble(data[1].trim());

                int currentTimeSpent =
                        Integer.parseInt(data[3].trim());

                if (i > 0 &&
                        (currentScore != previousScore ||
                        currentTimeSpent != previousTimeSpent)) {
                    rank = i + 1;
                }

                ImageIcon badgeIcon = null;
                String badgeName = data[2].trim();

                if (badgeName.equals("Diamond")) {
                    badgeIcon = new ImageIcon("Resources/Badge/Diamond.png");
                } else if (badgeName.equals("Gold")) {
                    badgeIcon = new ImageIcon("Resources/Badge/Gold.png");
                } else if (badgeName.equals("Silver")) {
                    badgeIcon = new ImageIcon("Resources/Badge/Silver.png");
                } else if (badgeName.equals("Bronze")) {
                    badgeIcon = new ImageIcon("Resources/Badge/Bronze.png");
                } else if (badgeName.equals("Iron")) {
                    badgeIcon = new ImageIcon("Resources/Badge/Iron.png");
                }

                Object badgeData = null;

                if (badgeIcon != null) {
                    Image scaled =
                            badgeIcon.getImage().getScaledInstance(
                                    40, 40,
                                    Image.SCALE_SMOOTH);

                    badgeData = new ImageIcon(scaled);
                }

                model.addRow(new Object[]{
                        rank,
                        data[0], // username
                        data[1], // score
                        data[3], // time
                        badgeData
                });

                previousScore = currentScore;
                previousTimeSpent = currentTimeSpent;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public JPanel getLeaderboardPanel(Runnable onBackToMenu) {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel("Leaderboard", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        String[] region = {"All Regions","Asia","Africa","Europe","North America","South America","Australia","Antarctica"};
        JComboBox<String> regional = new JComboBox<>(region);

        JLabel totalUsersLabel = new JLabel("Total Users: 0");
        totalUsersLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));

        topPanel.add(titleLabel, BorderLayout.CENTER);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        rightPanel.add(new JLabel("Region:"));
        rightPanel.add(regional);
        rightPanel.add(totalUsersLabel);

        topPanel.add(rightPanel, BorderLayout.EAST);

        panel.add(topPanel, BorderLayout.NORTH);

        String[] columns = { "Rank", "Username", "Score", "Time (sec)", "Badge" };
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 4) {
                    return javax.swing.Icon.class; // Tells JTable to draw this column as an image!
                }
                return String.class; // Default for all other columns
            }
        };

        regional.addActionListener(e -> {

            String selectedRegion =
                    (String) regional.getSelectedItem();

            loadTable(
                    model,
                    selectedRegion,
                    totalUsersLabel);
        });

        loadTable(model, "All Regions", totalUsersLabel);

        JTable leaderboardTable = new JTable(model);
        

        DefaultTableCellRenderer rankRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {
                Component component = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                if (!isSelected) {
                    Object rankValue = table.getValueAt(row, 0);

                    if ("1".equals(String.valueOf(rankValue))) {
                        component.setBackground(new Color(255, 232, 130));
                    } else if ("2".equals(String.valueOf(rankValue))) {
                        component.setBackground(new Color(220, 228, 236));
                    } else if ("3".equals(String.valueOf(rankValue))) {
                        component.setBackground(new Color(225, 184, 139));
                    } else {
                        component.setBackground(Color.WHITE);
                    }

                    component.setForeground(Color.BLACK);
                }

                return component;
            }
        };

        leaderboardTable.setFont(new Font("Arial", Font.PLAIN, 14));
        leaderboardTable.setRowHeight(50);
        leaderboardTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        leaderboardTable.setDefaultRenderer(Object.class, rankRenderer);
        leaderboardTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        leaderboardTable.getTableHeader().setReorderingAllowed(false);
        leaderboardTable.getColumnModel().getColumn(0).setPreferredWidth(70);
        leaderboardTable.getColumnModel().getColumn(1).setPreferredWidth(140);
        leaderboardTable.getColumnModel().getColumn(2).setPreferredWidth(80);
        leaderboardTable.getColumnModel().getColumn(3).setPreferredWidth(180);
        leaderboardTable.getColumnModel().getColumn(4).setPreferredWidth(100);

        leaderboardTable.getColumnModel().getColumn(4).setCellRenderer(
            
        new DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(
                JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column) {

            JLabel label = new JLabel((Icon) value);
            label.setHorizontalAlignment(SwingConstants.CENTER);

            Object rankValue = table.getValueAt(row, 0);

            if ("1".equals(rankValue.toString()))
                label.setBackground(new Color(255,232,130));
            else if ("2".equals(rankValue.toString()))
                label.setBackground(new Color(220,228,236));
            else if ("3".equals(rankValue.toString()))
                label.setBackground(new Color(225,184,139));
            else
                label.setBackground(Color.WHITE);

            label.setOpaque(true);
            return label;
        }
    }
);

        panel.add(new JScrollPane(leaderboardTable), BorderLayout.CENTER);

        return panel;
    }

    public JPanel getLeaderboardPanel() {
        return getLeaderboardPanel(null);
    }
    
    @Override
    public void setScore(double score) {
        this.score = score;
        assignBadge();
    }

    @Override
    public void setTimeSpent(int time_spent) {
        this.time_spent = time_spent;
    }

    private String assignBadge() {
        if (score >= 80) {
            badge = "Diamond";
        } else if (score >= 60) {
            badge = "Gold";
        } else if (score >= 40) {
            badge = "Silver";
        } else if (score >= 20) {
            badge = "Bronze";
        } else {
            badge = "Iron";
        }
        return badge;
    }

    @Override
    public void saveProgress(String username) {
        File file = getUserFile();
        ArrayList<String> lines = new ArrayList<>();
        boolean userFound = false;

        try {
            if (file.exists()) {
                try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                    String line;

                    while ((line = reader.readLine()) != null) {
                        String[] data = line.split("\\|", -1);

                        if (data.length >= 1 && data[0].trim().equals(username)) {
                            String password = data.length > 1 ? data[1] : "";
                            String region = data.length > 2 ? data[2] : "";
                            double oldScore = data.length > 3 ? Double.parseDouble(data[3]) : 0.0;
                            String oldBadge = data.length > 4 ? data[4] : "";
                            int oldTime     = data.length > 5 ? Integer.parseInt(data[5]) : Integer.MAX_VALUE;
                            
                            int bestTime = Math.min(oldTime, time_spent);
                            double bestScore = Math.max(oldScore, score);
                            String bestBadge = (bestScore == score) ? badge : oldBadge;
                            lines.add(username + "|" + password + "|" + region + "|" + bestScore + "|" + bestBadge + "|" + bestTime );
                            userFound = true;
                        } else {
                            lines.add(line);
                        }
                    }
                }
            }

            if (!userFound) {
                lines.add(username + "|||" + score + "|" + badge + "|" + time_spent);
            }

            try (FileWriter writer = new FileWriter(file, false)) {
                for (int i = 0; i < lines.size(); i++) {
                    writer.write(lines.get(i));

                    if (i < lines.size() - 1) {
                        writer.write(System.lineSeparator());
                    }
                }
            }

            System.out.println("Progress saved successfully.");
        } catch(IOException e) {
            System.out.println("An error occured. Progress does not saved.");
        }
    }

    @Override
    public void displayLeaderboardGUI() {
        JFrame frame = new JFrame("Shieldy Leaderboard");
        frame.setSize(620, 856);
        frame.setMinimumSize(new Dimension(560, 400));
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.add(getLeaderboardPanel(null));
        frame.setVisible(true);
    }

}
