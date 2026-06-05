// Part: Leaderboard.java
// Created by: JACKY BONG CHUN WUI (15-5-2026)
// Description: Only accessible to classes contain these functions
import javax.swing.JPanel;

public interface Leaderboard {

    void setScore(double score);
    void setTimeSpent(int time_spent);
    void saveProgress(String username);
    void displayLeaderboardGUI();
    JPanel getLeaderboardPanel();
}
