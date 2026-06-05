//Quiz.java class
//Author: WILLIAM TAN JUN KHAI (106704)
//Date Created : 27/5/2026
//Description: Quiz class responsible for managing quiz logic.
//Tested by: Jacky Bong Chun Wui (104462)

import java.io.*;
import java.util.*;
import javax.sound.sampled.*;

public class Quiz {
    private List<Question> questionBank = new ArrayList<>(); // List to store all questions loaded from file
    private int correctCount = 0; // Counter for correct answers
    private Clip clip; // For Background music

    // Load questions from file.
    public void loadQuestions(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                String type = parts[0];
                String questionText = parts[1];
                String[] options = Arrays.copyOfRange(parts, 2, parts.length - 1);
                String correctAnswer = parts[parts.length - 1];
            
                Question question = null;

                if (type.equalsIgnoreCase("MCQ")) {
                    question = new MCQ(questionText, options, correctAnswer);
                } else if (type.equalsIgnoreCase("TF")) {
                    question = new TrueFalse(questionText, correctAnswer);
                } else if (type.equalsIgnoreCase("MSQ")) {
                    String[] correctAnswers = correctAnswer.split(",");
                    Set<String> correctAnswersSet = new HashSet<>();
                    for (String ans : correctAnswers) {
                        correctAnswersSet.add(ans.trim());
                    }
                    question = new MSQ(questionText, options, correctAnswersSet);
                }

                if (question != null) {
                    questionBank.add(question);
                }     
            }
        } catch (IOException e) {
            System.out.println("Error loading questions: " + e.getMessage());
        }
    }

    // Shuffle questions.
    public void shuffleQuestions() {
        Collections.shuffle(questionBank);
    }   

    // Get the question bank.
    public List<Question> getQuestionBank() {
        return questionBank;
    }

    // Process the user's answer and update the correct count.
    public boolean processAnswer(Question question, String userAnswer) {
        boolean isCorrect = question.checkAnswer(userAnswer);
        if (isCorrect) {
            correctCount++;
        }
        return isCorrect;
    }

    // Overloaded method for MSQ answers to handle multiple selections.
    public boolean processAnswer(Question question, Set<String> userSelections) {
        if (!(question instanceof MSQ)) {
            return false;
        }

        boolean isCorrect = ((MSQ) question).checkAnswer(userSelections);
        if (isCorrect) {
            correctCount++;
        }
        return isCorrect;
    }
    
    // Calculate the user's score in percentage.
    public double calculateScore(){
        return ((double) correctCount / questionBank.size()) * 100;
    }

    //Return motivational message instead of printing.
    public String displayFeedbackMessage(double score) {
        if (score >= 80) {
            return "Outstanding!";
        } else if (score >= 60) {
            return "That's good!";
        } else if (score >= 40) {
            return "Good try!";
        } else if (score >= 20) {
            return "You can do better!";
        } else {
            return "Don't give up!";
        }
    }
    
    // Background music methods.
    public void playBackgroundMusic (String filepath){
        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(new File(filepath));
            clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println("Error playing background music: " + e.getMessage());
        }
    }

    public void stopBackgroundMusic(){
        if (clip != null && clip.isRunning()) {
            clip.stop();
            clip.close();
        }        
    }

    // Reset quiz state for replay
    public void resetQuiz() {
            // Reset counters
            correctCount = 0;
            if (questionBank != null && !questionBank.isEmpty()) {
                Collections.shuffle(questionBank);
            }
            // Stop background music if still running
            if (clip != null && clip.isRunning()) {
                clip.stop();
                clip.close();
                clip = null;
            }
        }
    }