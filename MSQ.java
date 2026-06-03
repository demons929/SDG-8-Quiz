import java.util.*;

public class MSQ extends Question {
    private Set<String> correctAnswers;

    public MSQ(String questionText, String[] options, String[] correctAnswers) {
        super(questionText, options);
        this.correctAnswers = new HashSet<>();
        for (String ans : correctAnswers) {
            this.correctAnswers.add(ans.trim());
        }
    }
    @Override
    public void displayQuestion() {
        System.out.println(getQuestionText());
        String[] options = getOptions();
        for (int i = 0; i < options.length; i++) {
            System.out.println((char)('A' + i) + ". " + options[i]);
        }
        System.out.println("Select all correct answers (multiple allowed).");
    }

    // Console version: user types "a,c" or "Paris,London"
    @Override
    public boolean checkAnswer(String userAnswer) {
        String[] parts = userAnswer.split(",");
        Set<String> userSet = new HashSet<>();
        for (String p : parts) {
            userSet.add(p.trim());
        }
        return userSet.equals(correctAnswers);
    }

    // GUI version: user selects checkboxes
    public boolean checkAnswer(Set<String> userSelections) {
        return userSelections.equals(correctAnswers);
    }

    // Optional: partial credit support
    public double checkPartial(Set<String> userSelections) {
        int correctMatches = 0;
        for (String ans : correctAnswers) {
            if (userSelections.contains(ans)) correctMatches++;
        }
        return (double) correctMatches / correctAnswers.size();
    }
}
