//TrueFalse.java class
//Author: WILLIAM TAN JUN KHAI (106704)
//Date Created : 29/5/2026
//Description: TrueFalse question class for the quiz.
//Tested by:

// TrueFalse class extends the abstract Question class. (Inheritance)
// Provides implementation for a true/false type question.
public class TrueFalse extends Question {
    public TrueFalse(String questionText, String correctAnswer) {
        super(questionText, new String[]{"True", "False"}, correctAnswer);
    }

    // Override the checkAnswer method to compare the user's answer with the correct answer. 
    @Override
    public boolean checkAnswer(String userAnswer) {
        return correctAnswer.equalsIgnoreCase(userAnswer.trim());
    }
}
