public abstract class Question {
    protected String questionText;
    protected String[] options;

    public Question(String questionText, String[] options) {
        this.questionText = questionText;
        this.options = options;
    }

    public String getQuestionText() { return questionText; }
    public String[] getOptions() { return options; }

    // Abstract methods to be implemented by child classes
    public abstract void displayQuestion();
    public abstract boolean checkAnswer(String userAnswer);
}
