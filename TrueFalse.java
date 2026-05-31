public class TrueFalse extends Question {
    private String correctAnswer;

    public TrueFalse(String questionText, String correctAnswer) {
        super(questionText, new String[]{"True", "False"});
        this.correctAnswer = correctAnswer;
    }

    @Override
    public void displayQuestion() {
        System.out.println(questionText);
        System.out.println("True / False");
    }

    @Override
    public boolean checkAnswer(String userAnswer) {
        return correctAnswer.equalsIgnoreCase(userAnswer.trim());
    }
}
