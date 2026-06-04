import java.awt.*;
import java.util.*;
import javax.swing.*;

public class QuizGUI extends JPanel {
    private Quiz quiz;
    private int currentIndex = 0;

    private JLabel questionLabel;
    private JPanel optionsPanel;
    private JLabel feedbackLabel;
    private User currentUser;   // store the logged-in user
    private long startTime;


    public Quiz getQuiz() {
    return quiz;
}


    public QuizGUI(User user) {
        this.currentUser = user;

        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(440, 856)); // smartphone-style size

        // Initialize quiz logic
        quiz = new Quiz();
        quiz.loadQuestions("questions.txt");
        quiz.shuffleQuestions();

        // Question label
        questionLabel = new JLabel("", SwingConstants.LEFT);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 18));
        questionLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // Options panel
        optionsPanel = new JPanel();
        optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.Y_AXIS));
        optionsPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Feedback label
        feedbackLabel = new JLabel("", SwingConstants.CENTER);
        feedbackLabel.setFont(new Font("Arial", Font.BOLD, 16));
        feedbackLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));
    }

    // Called when entering the quiz panel
    public void startQuiz() {
        quiz.resetQuiz(); // ensure clean slate
        quiz.playBackgroundMusic("kahoot.wav");
        currentIndex = 0;
        startTime = System.currentTimeMillis();

        // Re-add components (important after removeAll())
        removeAll();
        add(questionLabel, BorderLayout.NORTH);
        add(optionsPanel, BorderLayout.CENTER);
        add(feedbackLabel, BorderLayout.SOUTH);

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
                Set<String> userSelections = new HashSet<>();

                for (String opt : q.getOptions()) {
                    String wrappedText = "<html><body style='width:320px; text-align:left;'>"
                            + opt + "</body></html>";

                    JButton btn = new JButton(wrappedText);
                    btn.setFont(new Font("Arial", Font.PLAIN, 16));
                    btn.setPreferredSize(new Dimension(340, 60));
                    btn.setMaximumSize(new Dimension(340, 60));
                    btn.setAlignmentX(Component.CENTER_ALIGNMENT);

                    btn.addActionListener(e -> {
                        if (userSelections.contains(opt)) {
                            userSelections.remove(opt);
                            btn.setBackground(null);
                            btn.setForeground(Color.BLACK);
                        } else {
                            userSelections.add(opt);
                            btn.setBackground(new Color(173, 216, 230));
                            btn.setForeground(Color.BLACK);
                        }
                    });

                    optionsPanel.add(btn);
                    optionsPanel.add(Box.createRigidArea(new Dimension(0, 8)));
                }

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
                        submitBtn.setForeground(Color.BLACK);
                    } else {
                        submitBtn.setBackground(Color.RED);
                        submitBtn.setForeground(Color.BLACK);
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
                for (String opt : q.getOptions()) {
                    String wrappedText = "<html><body style='width:320px; text-align:left;'>"
                            + opt + "</body></html>";

                    JButton btn = new JButton(wrappedText);
                    btn.setFont(new Font("Arial", Font.PLAIN, 16));
                    btn.setPreferredSize(new Dimension(340, 60));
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
            double score = quiz.calculateScore();
            String message = quiz.displayFeedbackMessage(score);

            long endTime = System.currentTimeMillis();
            int timeTakenSeconds = (int) ((endTime - startTime) / 1000);

            removeAll();

            JPanel resultPanel = new JPanel();
            resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));
            resultPanel.setBorder(BorderFactory.createEmptyBorder(250, 0, 0, 0));

            JLabel finishLabel = new JLabel("Quiz Finished!", SwingConstants.CENTER);
            finishLabel.setFont(new Font("Arial", Font.BOLD, 22));
            finishLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            resultPanel.add(finishLabel);
            resultPanel.add(Box.createRigidArea(new Dimension(0, 20)));

            JTextArea resultArea = new JTextArea("Your score: " + String.format("%.2f", score) + "%\n"
                    + "Time taken: " + timeTakenSeconds + " seconds\n" + message);
            resultArea.setEditable(false);
            resultArea.setLineWrap(true);
            resultArea.setWrapStyleWord(true);
            resultArea.setFont(new Font("Arial", Font.BOLD, 17));
            resultArea.setBackground(getBackground());
            resultArea.setAlignmentX(Component.CENTER_ALIGNMENT);
            resultArea.setMaximumSize(new Dimension(300, 250));
            resultPanel.add(resultArea);

            add(resultPanel, BorderLayout.CENTER);

            // Save score into user.txt
            if (currentUser != null) {
                LeaderboardMain leaderboard = new LeaderboardMain();
                leaderboard.setScore(score);
                leaderboard.setTimeSpent(timeTakenSeconds);
                leaderboard.saveProgress(currentUser.getUsername());
            }

            quiz.stopBackgroundMusic();

            JButton resetBtn = new JButton("Retry Quiz");
            resetBtn.addActionListener(e -> {
                startQuiz(); // restart quiz immediately
            });

            JPanel resetPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
            resetPanel.add(resetBtn);
            resultPanel.add(Box.createRigidArea(new Dimension(0, 20)));
            resultPanel.add(resetPanel);
        }

        revalidate();
        repaint();
    }
}
