import java.io.*;
import java.util.*;
import javax.sound.sampled.*;

public class Quiz {
    private List<Question> questionBank = new ArrayList<>();
    private int correctCount = 0;
    private Clip clip; // For Background music

    // Load questions from file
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
                    question = new MSQ(questionText, options, correctAnswers);
                }

                if (question != null) {
                    questionBank.add(question);
                }     
            }
        } catch (IOException e) {
            System.out.println("Error loading questions: " + e.getMessage());
        }
    }

    // Shuffle questions
    public void shuffleQuestions() {
        Collections.shuffle(questionBank);
    }   

    // Get the question bank
    public List<Question> getQuestionBank() {
        return questionBank;
    }

    // Get the user's answer
    public String getUserAnswer(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Your answer: ");
        return scanner.nextLine();
    }

    //Check the user's answer and update the correct count 
    public boolean checkAnswer(Question question, String userAnswer) {
        boolean isCorrect = question.checkAnswer(userAnswer); // polymorphic call
        if (isCorrect) {
            correctCount++;
        }
        return isCorrect;
    }
    
    // Calculate the user's score in percentage
    public double calculateScore(){
        return ((double) correctCount / questionBank.size()) * 100;
    }

    //Display motivational message based on the user's performance
    public void displayFeedbackMessage(double score){
        if (score >= 80) {
            System.out.println("Outstanding!");
        } else if (score >= 60) {
            System.out.println("That's good!");
        } else if (score >= 40) {
            System.out.println("Good try!");
        } else if (score >= 20) {
            System.out.println("You can do better!");
        } else {
            System.out.println("Don't give up!");
        }
    }

    public void startQuiz(){
        int qNum = 1;
        for (Question question : questionBank) {
            System.out.println("Question " + qNum + ": ");
            question.displayQuestion();
           
            String userAnswer = getUserAnswer();
            boolean correct = checkAnswer(question, userAnswer);

            System.out.println(correct ? "Correct!" : "Incorrect!");
            System.out.println(); // Add a line break after each question for better readability
            qNum++;
        }

        double score = calculateScore();
        System.out.println("Your score: " + score + "%");
        displayFeedbackMessage(score);
    }

    // Background music methods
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
}
