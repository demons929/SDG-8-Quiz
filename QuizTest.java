public class QuizTest {
    public static void main(String[] args) {
        Quiz quiz = new Quiz();
        quiz.loadQuestions("questions.txt");
        quiz.shuffleQuestions();

        quiz.playBackgroundMusic("kahoot.wav");
        quiz.startQuiz();   
        quiz.stopBackgroundMusic();
    }
}
