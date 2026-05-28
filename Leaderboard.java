// Libraries imported for file handling and data management
import java.io.*;
import java.util.*;

// Part: LeaderboardInterface
// Created by: JACKY BONG CHUN WUI (15-5-2026)
// Description: Only accessible to classes contain these functions

public interface Leaderboard {

    void setScore(int score); // Unused
    int getScore(); // Unused

    void addPoints(int points); // Unused
    void addPoints(int correctAnswers, int pointsPerAnswer); // Unused
    int getPoints(); // Unused

    String getBadge(); // Unused
    String assignBadge();
    String getMotivationalMessage(); // Unused

    void saveProgress(String username); // Unused
    void displayLeaderboard(); // Main thing of this file
}

// Part: Leaderboard
// Created by: JACKY BONG CHUN WUI (15-5-2026)
// Description: The main function of Leaderboard

public class LeaderboardMain implements Leaderboard {
    private int score;
    private int points;
    private String badge;
    private static final String LEADERBOARD_FILE_NAME = "leaderboard.txt";

    // Constructor to initialize the user progress
    public LeaderboardMain() {
        score = 0;
        points = 0;
        badge = "Empty";
    }

    // Helper method to get file that saved all user progress while preserving the path
    private File getLeaderboardFile() {
        try {
            File classFolder = new File(LeaderboardMain.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            return new File(classFolder, LEADERBOARD_FILE_NAME);
        } catch (Exception e) {
            return new File(LEADERBOARD_FILE_NAME);
        }
    }

    // Currently unused
    @Override
    public int getScore() {
        return score;
    }

    // Currently unused
    @Override
    public void setScore(int score) {
        this.score = score;
        assignBadge();
    }

    // Currently unused
    @Override
    public void addPoints(int points) {
        this.points += points;
    }

    //Overloading (Currently unused)
    @Override
    public void addPoints(int correctAnswers, int pointsPerAnswer) {
        this.points += correctAnswers * pointsPerAnswer;
    }

    // Currently unused
    @Override
    public int getPoints() {
        return points;
    }

    // Currently unused
    @Override
    public String getBadge() {
        return badge;
    }

    private void assignBadge() {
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
    }

    // Unused method
    @Override
    public String getMotivationalMessage() {
        if (score >= 80) {
            return "Outstanding";
        } else if (score >= 60) {
            return "That's good";
        } else if (score >= 40) {
            return "Good try!";
        } else if (score >= 20) {
            return "You can do better";
        } else {
            return "Don't give up";
        }
    }

    // Currently unused
    @Override
    public void saveProgress(String username) {
        File file = getLeaderboardFile();

        try (FileWriter writer = new FileWriter(file, true)) {
            writer.write(username + "," + score + "," + points + "," + badge + "\n");
            System.out.println("Progress saved successfully.");
        } catch(IOException e) {
            System.out.println("An error occured. Progress does not saved.");
        }
    }

    @Override
    public void displayLeaderboard() {
        try {
            File file = getLeaderboardFile();
            Scanner scanner = new Scanner(file);

            ArrayList<String[]> records = new ArrayList<>();

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] data = line.split(",");

                if (data.length == 4) {
                    records.add(data);
                }
            }

            scanner.close();

            // Sort by score first, then by points
            // trim() used to remove spaces to prevent NumberFormatException
            records.sort((a, b) -> {
                int scoreA = Integer.parseInt(a[1].trim());
                int scoreB = Integer.parseInt(b[1].trim());
                int pointsA = Integer.parseInt(a[2].trim());
                int pointsB = Integer.parseInt(b[2].trim());

                if (scoreB != scoreA) {
                    return scoreB - scoreA;
                } else {
                    return pointsB - pointsA;
                }
            });

            System.out.println("\n===== Leaderboard =====");
            int rank = 1;
            int previousScore = -1;
            int previousPoints = -1;

            for (int i = 0; i < records.size(); i++) {
                String[] data = records.get(i);
                int currentScore = Integer.parseInt(data[1].trim());
                int currentPoints = Integer.parseInt(data[2].trim());

                if (i > 0 && (currentScore != previousScore || currentPoints != previousPoints)) {
                    rank = i + 1;
                }

                System.out.println("Rank " + rank);
                System.out.println("Username: " + data[0].trim());
                System.out.println("Score: " + data[1].trim());
                System.out.println("Points: " + data[2].trim());
                System.out.println("Badge: " + data[3].trim());
                System.out.println("-----------------------");

                previousScore = currentScore;
                previousPoints = currentPoints;
            }

        } catch (FileNotFoundException e) {
            System.out.println("No leaderboard file found yet.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid score or points data in leaderboard file.");
        }
    }

}
