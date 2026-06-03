public class TrueFalse extends Question {
    public TrueFalse(String questionText, String correctAnswer) {
        super(questionText, new String[]{"True", "False"}, correctAnswer);
    }

    @Override
    public boolean checkAnswer(String userAnswer) {
        return correctAnswer.equalsIgnoreCase(userAnswer.trim());
    }
}
