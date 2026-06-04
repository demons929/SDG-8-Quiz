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
    
    // An overloaded method specific to MSQ for checking multiple selections
    public boolean checkAnswer(Set<String> userSelections) {
        return userSelections.equals(correctAnswers);
    }
}
