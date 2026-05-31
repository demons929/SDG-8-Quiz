public class MCQ extends Question {
    private String correctAnswer;

    public MCQ(String questionText, String[] options, String correctAnswer) {
        super(questionText, options);
        this.correctAnswer = correctAnswer;
    }

    @Override
    public void displayQuestion() {
        System.out.println(questionText);
        char label = 'a';
        for (String option : options) {
            System.out.println(label + ") " + option);
            label++;
        }
    }

    @Override
    public boolean checkAnswer(String userAnswer) {
        //When user input is empty or null, return false immediately to avoid errors
        if (userAnswer == null || userAnswer.trim().isEmpty()) {
            return false; 
        }
        // Convert user input (like "a", "b", "c", "d") into an index
        char choice = Character.toLowerCase(userAnswer.trim().charAt(0));
        int index = choice - 'a';

        // Convert stored correctAnswer (like "c") into an index too
        char correctChoice = Character.toLowerCase(correctAnswer.trim().charAt(0));
        int correctIndex = correctChoice - 'a';

        return index == correctIndex;
    }
}
