import java.awt.*;
import java.util.*;
import javax.sound.sampled.*;
import javax.swing.*;

public class QuizGUI extends JFrame {
    private Quiz quiz;
    private int currentIndex = 0;

    private JLabel questionLabel;
    private JPanel optionsPanel;
    private JLabel feedbackLabel;

    private Clip clip; // background music

    public QuizGUI() {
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
        questionLabel = new JLabel("", SwingConstants.CENTER);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 18));
        questionLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(questionLabel, BorderLayout.NORTH);

        // Options panel
        optionsPanel = new JPanel();
        optionsPanel.setLayout(new GridLayout(0, 1, 10, 10));
        optionsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(optionsPanel, BorderLayout.CENTER);

        // Feedback label
        feedbackLabel = new JLabel("", SwingConstants.CENTER);
        feedbackLabel.setFont(new Font("Arial", Font.ITALIC, 16));
        feedbackLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));
        add(feedbackLabel, BorderLayout.SOUTH);

        // Start background music
        playBackgroundMusic("kahoot.wav");

        // Show first question
        showQuestion();
    }

    private void showQuestion() {
        optionsPanel.removeAll();

        if (currentIndex < quiz.getQuestionBank().size()) {
            Question q = quiz.getQuestionBank().get(currentIndex);
            questionLabel.setText("<html><body style='text-align:center;'>" + q.getQuestionText() + "</body></html>");

            if (q instanceof MSQ) {
                // Multiple Selection Question → JCheckBox
                JCheckBox[] checkBoxes = new JCheckBox[q.getOptions().length];
                for (int i = 0; i < q.getOptions().length; i++) {
                    checkBoxes[i] = new JCheckBox(q.getOptions()[i]);
                    checkBoxes[i].setFont(new Font("Arial", Font.PLAIN, 16));
                    optionsPanel.add(checkBoxes[i]);
                }

                JButton submitBtn = new JButton("Submit");
                submitBtn.setFont(new Font("Arial", Font.BOLD, 16));
                submitBtn.addActionListener(e -> {
                    Set<String> userSelections = new HashSet<>();
                    for (JCheckBox cb : checkBoxes) {
                        if (cb.isSelected()) {
                            userSelections.add(cb.getText());
                        }
                    }
                    boolean correct = ((MSQ) q).checkAnswer(userSelections);
                    feedbackLabel.setText(correct ? "Correct!" : "Wrong!");
                    currentIndex++;
                    SwingUtilities.invokeLater(() -> showQuestion());
                });
                optionsPanel.add(submitBtn);

            } else {
                // MCQ / TF → JButton
                for (String opt : q.getOptions()) {
                    JButton btn = new JButton(opt);
                    btn.setFont(new Font("Arial", Font.PLAIN, 16));
                    btn.addActionListener(e -> {
                        boolean correct = quiz.checkAnswer(q, btn.getText());
                        feedbackLabel.setText(correct ? "Correct!" : "Wrong!");
                        currentIndex++;
                        SwingUtilities.invokeLater(() -> showQuestion());
                    });
                    optionsPanel.add(btn);
                }
            }

        } else {
            // End of quiz
            double score = quiz.calculateScore();
            questionLabel.setText("Quiz Finished!");
            feedbackLabel.setText("Your score: " + score + "%");
            quiz.displayFeedbackMessage(score);

            stopBackgroundMusic(); // stop music when quiz ends
        }

        optionsPanel.revalidate();
        optionsPanel.repaint();
    }

    // Background music methods
    private void playBackgroundMusic(String filepath) {
        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(new java.io.File(filepath));
            clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (Exception e) {
            System.out.println("Error playing BGM: " + e.getMessage());
        }
    }

    private void stopBackgroundMusic() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
            clip.close();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new QuizGUI().setVisible(true));
    }
}
