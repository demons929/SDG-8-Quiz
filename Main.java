import java.util.Collections;
public class Main {
    public static void main(String[] args) {
        QuizManager quiz = new QuizManager();
        quiz.loadQuestions("questions.txt");

        // Shuffle the question bank to randomize the order of questions
        Collections.shuffle(quiz.getQuestionBank());
        int questionNumber = 1;
        for(Question question : quiz.getQuestionBank()) {
            System.out.println("Question " + questionNumber++ + ":");
            question.displayQuestion();
            String userAnswer = quiz.getUserAnswer();
            boolean correct = quiz.checkAnswer(question, userAnswer);
            System.out.println(correct ? "Correct!" : "Wrong!");
        }

        double score = quiz.calculateScore();
        quiz.displayFeedbackMessage(score);
    }
}
