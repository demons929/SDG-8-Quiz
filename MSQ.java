import java.util.*;

public class MSQ extends Question {
    private Set<String> correctAnswers;

    public MSQ(String questionText, String[] options, String[] correctAnswers) {
        super(questionText, options);
        this.correctAnswers = new HashSet<>(Arrays.asList(correctAnswers));
    }

    @Override
    public void displayQuestion() {
        System.out.println(questionText);
        char label = 'a';
        for (String option : options) {
            System.out.println(label + ") " + option);
            label++;
        }
        System.out.println("Select all that apply (Example: a,c)");
    }

    @Override
    public boolean checkAnswer(String userAnswer) {
        //When user input is empty or null, return false immediately to avoid errors.
        if (userAnswer == null || userAnswer.trim().isEmpty()) {
            return false; 
        }
        // Split user input into set of letters.
        Set<String> userSet = new HashSet<>();
        for (String p : userAnswer.split(",")) {
            userSet.add(p.trim().toLowerCase());
        }

        // Split stored correctAnswer into set of letters.
        Set<String> correctSet = new HashSet<>();
        for (String p : correctAnswers) {
            correctSet.add(p.trim().toLowerCase());
        }

        return userSet.equals(correctSet); // exact match required.
    }

}
