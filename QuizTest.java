public class QuizTest {
    public static void main(String[] args) {
        Quiz quiz = new Quiz();

        // Load questions from your text file
        quiz.loadQuestions("questions.txt");

        // Shuffle for random order
        quiz.shuffleQuestions();

        int qNum = 1;
        for (Question question : quiz.getQuestionBank()) {
            System.out.println("Question " + qNum + ":");
            question.displayQuestion();

            String userAnswer = quiz.getUserAnswer();
            boolean correct = quiz.checkAnswer(question, userAnswer);

            System.out.println(correct ? "Correct!" : "Wrong!");
            System.out.println(); // spacing
            qNum++;
        }

        double score = quiz.calculateScore();
        System.out.println("Your score: " + score + "%");
        quiz.displayFeedbackMessage(score);   
    }
}
