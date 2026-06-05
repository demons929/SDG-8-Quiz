//MCQ.java class
//Author: WILLIAM TAN JUN KHAI (106704)
//Date Created : 29/5/2026
//Description: Multiple Choice Question class for the quiz.
//Tested by:

// MCQ class extends the abstract Question class.
public class MCQ extends Question {

    // Constructor
    public MCQ(String questionText, String[] options, String correctAnswer) {
        super(questionText, options, correctAnswer);
    }

    // Override the checkAnswer method to compare the user's answer with the correct answer.
    @Override
    public boolean checkAnswer(String userAnswer) {
        return correctAnswer.equalsIgnoreCase(userAnswer.trim());
    }
}
