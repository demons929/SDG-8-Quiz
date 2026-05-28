// Part: Leaderboard.java
// Created by: JACKY BONG CHUN WUI (15-5-2026)
// Description: Only accessible to classes contain these functions

public interface Leaderboard {

    void setScore(int score);
    int getScore();

    void addPoints(int points);
    void addPoints(int correctAnswers, int pointsPerAnswer);
    int getPoints();

    String getBadge();
    String assignBadge();
    String getMotivationalMessage();

    void saveProgress(String username);
    void displayLeaderboard();
}
