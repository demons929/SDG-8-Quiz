// Libraries imported for file handling and data management
import java.io.*;
import java.util.*;

// Part: Leaderboard
// Created by: JACKY BONG CHUN WUI (15-5-2026)
// Description: The main function of Leaderboard

public class LeaderboardMain implements Leaderboard {
    private int score;
    private String badge;
    private int time_spent;
    private int user_count;
    private static final String LEADERBOARD_FILE_NAME = "leaderboard.txt";

    // Constructor to initialize the user progress
    public LeaderboardMain() {
        score = 0;
        badge = "Empty";
        time_spent = 0;
        user_count = 0;
    }

    // Helper method to get file that saved all user progress while preserving the path
    private File getLeaderboardFile() {
        return new File(LEADERBOARD_FILE_NAME);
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

    @Override
    public void setTimeSpent(int time_spent) {
        this.time_spent = time_spent;
    }

    @Override
    public int getTimeSpent() {
        return time_spent;
    }

    @Override
    public int getUserCount() {
        return user_count;
    }

    // Currently unused
    @Override
    public String getBadge() {
        return badge;
    }

    @Override
    public String assignBadge() {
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
            writer.write(username + "," + score + "," + badge + "," + time_spent + "\n");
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

            user_count = records.size();

            // Sort by score first, then by time_spent, if not then same rank
            // trim() used to remove spaces to prevent NumberFormatException
            records.sort((a, b) -> {
                int scoreA = Integer.parseInt(a[1].trim());
                int scoreB = Integer.parseInt(b[1].trim());
                int timeSpentA = Integer.parseInt(a[3].trim());
                int timeSpentB = Integer.parseInt(b[3].trim());

                if (scoreB != scoreA) {
                    return scoreB - scoreA;
                } else {
                    return timeSpentA - timeSpentB;
                }
            });

            System.out.println("\n===== Leaderboard =====");
            System.out.println("Total Users: " + user_count);

            int rank = 1;
            int previousScore = -1;
            int previousTimeSpent = -1;

            for (int i = 0; i < records.size(); i++) {
                String[] data = records.get(i);
                int currentScore = Integer.parseInt(data[1].trim());
                int currentTimeSpent = Integer.parseInt(data[3].trim());

                if (i > 0 && (currentScore != previousScore || currentTimeSpent != previousTimeSpent)) {
                    rank = i + 1;
                }

                System.out.println("Rank " + rank);
                System.out.println("Username: " + data[0].trim());
                System.out.println("Score: " + data[1].trim());
                System.out.println("Badge: " + data[2].trim());
                System.out.println("Time Spent: " + data[3].trim());
                System.out.println("-----------------------");

                previousScore = currentScore;
                previousTimeSpent = currentTimeSpent;
            }

        } catch (FileNotFoundException e) {
            System.out.println("No leaderboard file found yet.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid score or time spent data in leaderboard file.");
        }
    }
}
