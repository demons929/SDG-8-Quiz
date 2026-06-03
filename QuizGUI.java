import java.awt.*;
import java.util.*;
import javax.swing.*;

public class QuizGUI extends JFrame {
    private Quiz quiz;
    private int currentIndex = 0;
    private long quizStartTime;
    private String username;

    private JLabel questionLabel;
    private JPanel optionsPanel;
    private JLabel feedbackLabel;

    public QuizGUI() {
        this(null);
    }

    public QuizGUI(String username) {
        this.username = username;

        // Smartphone-style frame size
        setTitle("Shieldy Quiz");
        setSize(440, 856);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Initialize quiz logic
        quiz = new Quiz();
        quiz.loadQuestions("questions.txt");
        quiz.shuffleQuestions();

        // Question label
        questionLabel = new JLabel("", SwingConstants.LEFT);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 18));
        questionLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(questionLabel, BorderLayout.NORTH);

        // Options panel (BoxLayout for flexible alignment)
        optionsPanel = new JPanel();
        optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.Y_AXIS));
        optionsPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        add(optionsPanel, BorderLayout.CENTER);

        // Feedback label
        feedbackLabel = new JLabel("", SwingConstants.CENTER);
        feedbackLabel.setFont(new Font("Arial", Font.BOLD, 16));
        feedbackLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));
        add(feedbackLabel, BorderLayout.SOUTH);

        // Start background music
        quiz.playBackgroundMusic("kahoot.wav");

        // Show first question
        quizStartTime = System.currentTimeMillis();
        showQuestion();
    }

    private void showQuestion() {
        optionsPanel.removeAll();

        if (currentIndex < quiz.getQuestionBank().size()) {
            Question q = quiz.getQuestionBank().get(currentIndex);
            questionLabel.setText("<html><body style='text-align:left;'>"
                    + "Question " + (currentIndex + 1) + " of " + quiz.getQuestionBank().size()
                    + "<br>" + q.getQuestionText() + "</body></html>");

            if (q instanceof MSQ) {
                // Multiple Selection Question → JButton toggle style
                Set<String> userSelections = new HashSet<>();

                for (String opt : q.getOptions()) {
                    String wrappedText = "<html><body style='width:320px; text-align:left;'>"
                            + opt + "</body></html>";

                    JButton btn = new JButton(wrappedText);
                    btn.setFont(new Font("Arial", Font.PLAIN, 16));
                    btn.setPreferredSize(new Dimension(340, 60));   // same size as MCQ/TF
                    btn.setMaximumSize(new Dimension(340, 60));
                    btn.setAlignmentX(Component.CENTER_ALIGNMENT);

                    btn.addActionListener(e -> {
                        if (userSelections.contains(opt)) {
                            // Deselect
                            userSelections.remove(opt);
                            btn.setBackground(null);
                            btn.setForeground(Color.BLACK);
                        } else {
                            // Select
                            userSelections.add(opt);
                            btn.setBackground(new Color(173, 216, 230)); // light blue
                            btn.setForeground(Color.BLACK);
                        }
                    });

                    optionsPanel.add(btn);
                    optionsPanel.add(Box.createRigidArea(new Dimension(0, 8)));
                }

                // Submit button centered
                JButton submitBtn = new JButton("Submit");
                submitBtn.setFont(new Font("Arial", Font.BOLD, 16));
                submitBtn.setPreferredSize(new Dimension(300, 50));
                submitBtn.setMaximumSize(new Dimension(300, 50));
                submitBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
                optionsPanel.add(Box.createRigidArea(new Dimension(0, 15)));
                optionsPanel.add(submitBtn);

                submitBtn.addActionListener(e -> {
                    boolean correct = quiz.checkAnswer(q, userSelections);

                    if (correct) {
                        submitBtn.setBackground(Color.GREEN);
                        submitBtn.setForeground(Color.WHITE);
                    } else {
                        submitBtn.setBackground(Color.RED);
                        submitBtn.setForeground(Color.WHITE);
                    }
                    submitBtn.setEnabled(false);

                    javax.swing.Timer timer = new javax.swing.Timer(1000, ev -> {
                        currentIndex++;
                        showQuestion();
                    });
                    timer.setRepeats(false);
                    timer.start();
                });

            } else {
                // MCQ / TF → JButton
                for (String opt : q.getOptions()) {
                    String wrappedText = "<html><body style='width:320px; text-align:left;'>"
                            + opt + "</body></html>";

                    JButton btn = new JButton(wrappedText);
                    btn.setFont(new Font("Arial", Font.PLAIN, 16));
                    btn.setPreferredSize(new Dimension(340, 60));   // consistent size
                    btn.setMaximumSize(new Dimension(340, 60));
                    btn.setAlignmentX(Component.CENTER_ALIGNMENT);

                    btn.addActionListener(e -> {
                        boolean correct = quiz.checkAnswer(q, opt);

                        if (correct) {
                            btn.setBackground(Color.GREEN);
                            btn.setForeground(Color.WHITE);
                        } else {
                            btn.setBackground(Color.RED);
                            btn.setForeground(Color.WHITE);
                        }

                        for (Component comp : optionsPanel.getComponents()) {
                            if (comp instanceof JButton) {
                                comp.setEnabled(false);
                            }
                        }

                        javax.swing.Timer timer = new javax.swing.Timer(1000, ev -> {
                            currentIndex++;
                            showQuestion();
                        });
                        timer.setRepeats(false);
                        timer.start();
                    });

                    optionsPanel.add(btn);
                    optionsPanel.add(Box.createRigidArea(new Dimension(0, 8)));
                }
            }

            } else {
            // End of quiz
            double score = quiz.calculateScore();
            String message = quiz.displayFeedbackMessage(score);
            int timeSpentSeconds = (int) ((System.currentTimeMillis() - quizStartTime) / 1000);

            if (username != null && !username.trim().isEmpty()) {
                LeaderboardMain leaderboard = new LeaderboardMain();
                leaderboard.setScore(score);
                leaderboard.setTimeSpent(timeSpentSeconds);
                leaderboard.saveProgress(username);
            }
            // Clear old components
            getContentPane().removeAll();

            // Create a panel to hold everything centered
            JPanel resultPanel = new JPanel();
            resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));
            resultPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
            resultPanel.setAlignmentY(Component.CENTER_ALIGNMENT);

            // Center everything vertically
            resultPanel.setBorder(BorderFactory.createEmptyBorder(250, 0, 0, 0)); // adjust top padding

            // "Quiz Finished!" label
            JLabel finishLabel = new JLabel("Quiz Finished!", SwingConstants.CENTER);
            finishLabel.setFont(new Font("Arial", Font.BOLD, 22));
            finishLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            resultPanel.add(finishLabel);
            resultPanel.add(Box.createRigidArea(new Dimension(0, 20)));

            // Score + message text area
            JTextArea resultArea = new JTextArea("Your score: " + score + "%\n" + message);
            resultArea.setEditable(false);
            resultArea.setLineWrap(true);
            resultArea.setWrapStyleWord(true);
            resultArea.setFont(new Font("Arial", Font.BOLD, 17));
            resultArea.setBackground(getContentPane().getBackground());
            resultArea.setAlignmentX(Component.CENTER_ALIGNMENT);
            resultArea.setMaximumSize(new Dimension(160, 250));
            resultPanel.add(resultArea);

            // Add to center of frame
            add(resultPanel, BorderLayout.CENTER);

            // Clear old components
            getContentPane().removeAll();

            // Create a panel to hold everything centered
            JPanel resultPanel = new JPanel();
            resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));
            resultPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
            resultPanel.setAlignmentY(Component.CENTER_ALIGNMENT);

            // Center everything vertically
            resultPanel.setBorder(BorderFactory.createEmptyBorder(250, 0, 0, 0)); // adjust top padding

            // "Quiz Finished!" label
            JLabel finishLabel = new JLabel("Quiz Finished!", SwingConstants.CENTER);
            finishLabel.setFont(new Font("Arial", Font.BOLD, 22));
            finishLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            resultPanel.add(finishLabel);
            resultPanel.add(Box.createRigidArea(new Dimension(0, 20)));

            // Score + time + message text area
            JTextArea resultArea = new JTextArea("Your score: " + score + "%\n"
                    + "Time spent: " + timeSpentSeconds + " seconds\n"
                    + message);
            resultArea.setEditable(false);
            resultArea.setLineWrap(true);
            resultArea.setWrapStyleWord(true);
            resultArea.setFont(new Font("Arial", Font.BOLD, 17));
            resultArea.setBackground(getContentPane().getBackground());
            resultArea.setAlignmentX(Component.CENTER_ALIGNMENT);
            resultArea.setMaximumSize(new Dimension(160, 250));
            resultPanel.add(resultArea);

            // Add to center of frame
            add(resultPanel, BorderLayout.CENTER);
            quiz.stopBackgroundMusic();

            revalidate();
            repaint();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new QuizGUI().setVisible(true));
    }
}
