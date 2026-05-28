import java.io.*;
import java.util.*;

public class QuizManager {
    private List<Question> questionBank = new ArrayList<>();
    private int correctCount = 0;

    // Load questions from a text file
    public void loadQuestions(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Example format: TYPE|Question|Option1|Option2|Option3|Option4|CorrectAnswer
                String[] parts = line.split("\\|");
                String type = parts[0];
                String questionText = parts[1];
                String[] options = Arrays.copyOfRange(parts, 2, parts.length - 1);
                String correctAnswer = parts[parts.length - 1];

                Question Question = new Question(type, questionText, options, correctAnswer);
                questionBank.add(Question);
            }
        } catch (IOException e) {
            System.out.println("Error loading questions: " + e.getMessage());
        }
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
    // Need to update (20 May Work in progress)
    public boolean checkAnswer(Question question, String userAnswer) {
        boolean isCorrect = question.getCorrectAnswer().equalsIgnoreCase(userAnswer);
        if (isCorrect){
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
}
