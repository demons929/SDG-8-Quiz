//MSQ.java class
//Author: WILLIAM TAN JUN KHAI (106704)
//Date Created : 29/5/2026
//Description: Multiple Selection Question class for the quiz.
//Tested by:

// Libraries needed for Set collection.
import java.util.Set;

public class MSQ extends Question {
    // Set is used to store multiple correct answers.
    // final is used to ensure immutability of correct answers after initialization.
    private final Set<String> correctAnswers;

    // Constructor
    public MSQ(String questionText, String[] options, Set<String> correctAnswers) {
    // super constructor is called with null for correctAnswer, MSQ uses a Set of correct answers instead.
        super(questionText, options,null); 
        this.correctAnswers = correctAnswers;
    }

    // Not used for MSQ, but must be implemented due to inheritance from Question class.
    @Override
    public boolean checkAnswer(String userAnswer) {
        return false;
    }
    
    // An overloaded method specific to MSQ for checking multiple selections.
    public boolean checkAnswer(Set<String> userSelections) {
        return userSelections.equals(correctAnswers);
    }
}
