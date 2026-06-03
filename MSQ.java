import java.util.Set;

public class MSQ extends Question {
    // The final because correct answers should not change after creation
    private final Set<String> correctAnswers;

    public MSQ(String questionText, String[] options, Set<String> correctAnswers) {
        super(questionText, options,null); 
        this.correctAnswers = correctAnswers;
    }

    // Required override (abstract contract)
    @Override
    public boolean checkAnswer(String userAnswer) {
        // Not meaningful for MSQ in GUI, but must exist
        return false;
    }
    
    // Overloaded method for MSQ: takes a set of user selections instead of a single string
    // Only this will actually needed for MSQ: a method that takes a set of user selections and compares it to the correct answers
    public boolean checkAnswer(Set<String> userSelections) {
        return userSelections.equals(correctAnswers);
    }
}
