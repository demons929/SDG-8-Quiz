//QuizGUI.java class
//Author: WILLIAM TAN JUN KHAI (106704)
//Date Created : 29/5/2026
//Description: QuizGUI class responsible displaying quiz questions and handling user interactions.
//Tested by: 

import java.awt.*;
import java.util.*;
import javax.swing.*;

public class QuizGUI extends JPanel {
    private Quiz quiz;
    private int currentIndex = 0;

    private JTextArea questionArea;   // replaced JLabel with JTextArea.
    private JPanel optionsPanel;      // panel to hold option buttons.
    private JLabel feedbackLabel;     // label to show feedback after answering.
    private User currentUser;         // store the logged-in user.
    private long startTime;           // to track quiz start time.

    // Getter for quiz, useful for testing and potential future features.
    public Quiz getQuiz() {
        return quiz;
    }

    // Constructor.
    public QuizGUI(User user) {
        this.currentUser = user;

        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(440, 856)); 

        // Initialize quiz logic.
        quiz = new Quiz();
        quiz.loadQuestions("questions.txt");
        quiz.shuffleQuestions();

        questionArea = new JTextArea();
        questionArea.setEditable(false);
        questionArea.setLineWrap(true);
        questionArea.setWrapStyleWord(true);
        questionArea.setFont(new Font("Arial", Font.BOLD, 18));
        questionArea.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // Options panel
        optionsPanel = new JPanel();
        optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.Y_AXIS));
        optionsPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Feedback label
        feedbackLabel = new JLabel("", SwingConstants.CENTER);
        feedbackLabel.setFont(new Font("Arial", Font.BOLD, 16));
        feedbackLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));
    }

    // Start the quiz by displaying the first question and options.
    public void startQuiz() {
        quiz.resetQuiz();
        quiz.playBackgroundMusic("kahoot.wav");
        currentIndex = 0;
        startTime = System.currentTimeMillis();

        // Re-add components (important after removeAll())
        removeAll();
        add(questionArea, BorderLayout.NORTH);
        add(optionsPanel, BorderLayout.CENTER);
        add(feedbackLabel, BorderLayout.SOUTH);

        showQuestion();
    }

    // It is private because it is only used within this class to display each question and its options
    // It is not called from outside, so it does not need to be public. Keeping it private helps to encapsulate the functionality and prevent unintended usage from other classes.
    private void showQuestion() {
        optionsPanel.removeAll();

        if (currentIndex < quiz.getQuestionBank().size()) {
            Question q = quiz.getQuestionBank().get(currentIndex);

            // Plain text instead of HTML
            questionArea.setText("Question " + (currentIndex + 1) + " of "
                    + quiz.getQuestionBank().size() + "\n" + q.getQuestionText());

            if (q instanceof MSQ) {
                Set<String> userSelections = new HashSet<>();

                for (String opt : q.getOptions()) {
                    JButton btn = new JButton(opt);
                    btn.setFont(new Font("Arial", Font.PLAIN, 16));
                    btn.setPreferredSize(new Dimension(340, 90));
                    btn.setMaximumSize(new Dimension(340, 90));
                    btn.setAlignmentX(Component.CENTER_ALIGNMENT);

                    btn.addActionListener(e -> {
                        if (userSelections.contains(opt)) {
                            userSelections.remove(opt);
                            btn.setBackground(null);
                        } else {
                            userSelections.add(opt);
                            btn.setBackground(new Color(173, 216, 230));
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
                    boolean correct = quiz.processAnswer(q, userSelections);

                    if (correct) {
                        submitBtn.setBackground(Color.GREEN);
                    } else {
                        submitBtn.setBackground(Color.RED);
                    }
                    submitBtn.setForeground(Color.BLACK);

                    javax.swing.Timer timer = new javax.swing.Timer(1000, ev -> {
                        currentIndex++;
                        showQuestion();
                    });
                    timer.setRepeats(false);
                    timer.start();
                });


            } else {
                for (String opt : q.getOptions()) {
                    JButton btn = new JButton(opt);
                    btn.setFont(new Font("Arial", Font.PLAIN, 16));
                    btn.setPreferredSize(new Dimension(340, 60));
                    btn.setMaximumSize(new Dimension(340, 60));
                    btn.setAlignmentX(Component.CENTER_ALIGNMENT);

                    btn.addActionListener(e -> {
                        boolean correct = quiz.processAnswer(q, opt);

                        if (correct) {
                            btn.setBackground(Color.GREEN);
                            btn.setForeground(Color.BLACK);
                        } else {
                            btn.setBackground(Color.RED);
                            btn.setForeground(Color.BLACK);
                        }

                        // disable all buttons after one click
                        for (Component comp : optionsPanel.getComponents()) {
                            if (comp instanceof JButton) {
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

            if (currentUser != null) {
                LeaderboardMain leaderboard = new LeaderboardMain();
                leaderboard.setScore(score);
                leaderboard.setTimeSpent(timeTakenSeconds);
                leaderboard.saveProgress(currentUser.getUsername());
            }

            quiz.stopBackgroundMusic();

            JButton resetBtn = new JButton("Retry Quiz");
            resetBtn.addActionListener(e -> startQuiz());

            JPanel resetPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
            resetPanel.add(resetBtn);
            resultPanel.add(Box.createRigidArea(new Dimension(0, 20)));
            resultPanel.add(resetPanel);
        }

        revalidate();
        repaint();
    }
}